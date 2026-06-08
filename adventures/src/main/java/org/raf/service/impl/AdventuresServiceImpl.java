package org.raf.service.impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.raf.dto.AdventureDetailResponseDTO;
import org.raf.dto.CreateAdventureRequestDTO;
import org.raf.dto.ShowGuideProfileResponseDTO;
import org.raf.dto.ShowGuideStatsResponseDTO;
import org.raf.feign.GuideFeignClient;
import org.raf.mappers.Factory;
import org.raf.model.AdventureCategories;
import org.raf.model.Adventures;
import org.raf.repository.AdventureCategoriesRepository;
import org.raf.repository.AdventuresRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdventuresServiceImpl implements org.raf.service.AdventuresService {

    private final AdventureCategoriesRepository adventureCategoriesRepository;
    private final AdventuresRepository adventuresRepository;
    private final GuideFeignClient guideFeignClient;
    private final Factory mapperFactory;
    private final AdventureProducer adventureProducer;

    public AdventuresServiceImpl(AdventureCategoriesRepository adventureCategoriesRepository, AdventuresRepository adventuresRepository, GuideFeignClient guideFeignClient, Factory mapperFactory, AdventureProducer adventureProducer) {
        this.adventureCategoriesRepository = adventureCategoriesRepository;
        this.adventuresRepository = adventuresRepository;
        this.guideFeignClient = guideFeignClient;
        this.mapperFactory = mapperFactory;
        this.adventureProducer = adventureProducer;
    }

    public List<AdventureDetailResponseDTO> getAll() {
        return adventuresRepository.findAll().stream()
                .map(adv -> (AdventureDetailResponseDTO) mapperFactory.getMapper(Adventures.class).toDto(adv))
                .toList();
    }

    @Retry(name = "guideRetry")
    @CircuitBreaker(name = "guideService", fallbackMethod = "fallbackProfile")
    public ShowGuideProfileResponseDTO getSafeProfile(Long id) {
        return guideFeignClient.getGuideProfile(id);
    }

    public ShowGuideProfileResponseDTO fallbackProfile(Long id, Throwable t) {
        if (t instanceof io.github.resilience4j.circuitbreaker.CallNotPermittedException) {
            System.out.println("Osigurač je aktivan");
            return new ShowGuideProfileResponseDTO("/", "Sistem je privremeno blokirao pozive ka vodičima.", "", 0.0);
        }
        return new ShowGuideProfileResponseDTO("/", "Vodič nedostupan (Greška: " + t.getMessage() + ")", "", 0.0);
    }

    @Retry(name = "guideRetry")
    @CircuitBreaker(name = "guideService", fallbackMethod = "fallbackStats")
    public ShowGuideStatsResponseDTO getSafeGuideStats(Long id) {
        return guideFeignClient.getGuideStats(id);
    }

    public ShowGuideStatsResponseDTO fallbackStats(Long id, Throwable t) {
        return new ShowGuideStatsResponseDTO("Mirko", 1, 1, 0.0);
    }

    @Override
    public List<AdventureDetailResponseDTO> findAllByGuideId(Long guideId) {
        return adventuresRepository.findByGuideId(guideId).stream()
                .map(adv -> (AdventureDetailResponseDTO) mapperFactory.getMapper(Adventures.class).toDto(adv))
                .toList();
    }

    @Override
    public AdventureDetailResponseDTO saveAdventure(CreateAdventureRequestDTO dto) {

        if (dto.getTitle().length() < 5 || dto.getDescription().length() < 10) {
            throw new IllegalArgumentException("Naslov mora imati bar 5, a opis bar 10 karaktera.");
        }
        if (dto.getBasePrice() <= 0) {
            throw new IllegalArgumentException("Cena avanture mora biti pozitivna vrednost.");
        }
        if ("HARD".equalsIgnoreCase(dto.getDifficultyLevel()) && dto.getBasePrice() < 50) {
            throw new IllegalArgumentException("Teske avanture ne mogu kostati manje od 50 franaka zbog osiguranja.");
        }

        Adventures adventure = new Adventures();
        adventure.setBasePrice(dto.getBasePrice());
        adventure.setDifficultyLevel(dto.getDifficultyLevel());
        adventure.setDescription(dto.getDescription());
        adventure.setTitle(dto.getTitle());

        AdventureCategories category = adventureCategoriesRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Kategorija sa ID-jem " + dto.getCategoryId() + " nije pronadjena!"));
        adventure.setCategory(category);

        Adventures savedAdventure = adventuresRepository.save(adventure);

        try {
            adventureProducer.sendAdventureEvent(savedAdventure.getId(), null, "CREATED");
        } catch (Exception e) {
            System.out.println("Upozorenje: Poruka nije poslata na Rabbit, ali je avantura sacuvana: " + e.getMessage());
        }

        return (AdventureDetailResponseDTO) mapperFactory.getMapper(Adventures.class).toDto(savedAdventure);
    }

    @Override
    public void deleteAdventure(Long id) {
        Adventures adventure = adventuresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avantura nije pronadjena"));

        Long guideId = adventure.getGuideId();
        adventuresRepository.deleteById(id);

        try {
            if (guideId != null) {
                adventureProducer.sendAdventureEvent(id, guideId, "DELETED");
            }
        }catch (Exception e) {
            System.out.println("Upozorenje: Poruka o brisanju nije otisla na Rabbit: " + e.getMessage());
        }
    }

    @Override
    public List<AdventureDetailResponseDTO> findByMaxPrice(double maxPrice) {
        return adventuresRepository.findByBasePriceLessThan(maxPrice).stream()
                .map(adv -> (AdventureDetailResponseDTO) mapperFactory.getMapper(Adventures.class).toDto(adv))
                .toList();
    }

    @Override
    public AdventureDetailResponseDTO updateAdventure(Long id, CreateAdventureRequestDTO dto) {
        Adventures existing = adventuresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nije pronadjena avantura za navedeni id"));

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setBasePrice(dto.getBasePrice());
        existing.setDifficultyLevel(dto.getDifficultyLevel());

        AdventureCategories cat = adventureCategoriesRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Kategorija " + dto.getCategoryId() + " ne postoji"));
        existing.setCategory(cat);

        if (dto.getBasePrice() > 1000 && "EASY".equals(dto.getDifficultyLevel())) {
            throw new IllegalArgumentException("Cena ne može biti tolika za laganu avanturu!");
        }
        Adventures savedAdventure = adventuresRepository.save(existing);

        return (AdventureDetailResponseDTO) mapperFactory.getMapper(Adventures.class).toDto(savedAdventure);
    }

    public AdventureDetailResponseDTO getFullAdventureDetails(Long id) {
        Adventures adv = adventuresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avantura sa ID-jem " + id + " nije pronađena."));

        return (AdventureDetailResponseDTO) mapperFactory.getMapper(Adventures.class).toDto(adv);
    }

    public List<AdventureDetailResponseDTO> filterByDifficulty(String difficultyLevel){
        List<Adventures> adventures = adventuresRepository.findByDifficultyLevel(difficultyLevel);

        return adventures.stream()
                .map(adv -> (AdventureDetailResponseDTO) mapperFactory.getMapper(Adventures.class).toDto(adv))
                .toList();
    }
}
