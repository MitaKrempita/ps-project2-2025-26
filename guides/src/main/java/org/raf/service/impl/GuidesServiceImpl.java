package org.raf.service.impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.transaction.Transactional;
import org.raf.dto.AdventureDetailResponseDTO;
import org.raf.dto.CreateGuideRequestDTO;
import org.raf.dto.ShowGuideProfileResponseDTO;
import org.raf.dto.ShowGuideStatsResponseDTO;
import org.raf.feign.AdventureFeignClient;
import org.raf.model.Guides;
import org.raf.repository.GuidesRepository;
import org.raf.service.GuidesService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuidesServiceImpl implements GuidesService {

    private final GuidesRepository guidesRepository;
    private final AdventureFeignClient adventureFeignClient;

    public GuidesServiceImpl(GuidesRepository guidesRepository, AdventureFeignClient adventureFeignClient) {
        this.guidesRepository = guidesRepository;
        this.adventureFeignClient = adventureFeignClient;
    }

    @Override
    @Retry(name = "adventureRetry")
    @CircuitBreaker(name = "adventureService", fallbackMethod = "fallbackAdventures")
    public List<AdventureDetailResponseDTO> getAdventuresForGuideSafe(Long guideId) {
        return adventureFeignClient.getAdventuresForGuide(guideId);
    }
    @Override
    public List<AdventureDetailResponseDTO> fallbackAdventures(Long guideId, Throwable t) {
        if (t instanceof io.github.resilience4j.circuitbreaker.CallNotPermittedException) {
            System.out.println("osigurac!!!: Blokiran pristup avanturama za vodica " + guideId);
        } else {
            System.out.println("adventure servis je pao: " + t.getMessage());
        }
        return Collections.emptyList();
    }

    @Override
    @Retry(name = "adventureRetry")
    @CircuitBreaker(name = "adventureService", fallbackMethod = "fallbackCheapest")
    public AdventureDetailResponseDTO getSafeCheapestAdventure() {
        return adventureFeignClient.getCheapestAdventure();
    }

    public AdventureDetailResponseDTO fallbackCheapest(Throwable t) {
        System.out.println("Greška pri dobavljanju najjeftinije avanture: " + t.getMessage());
        return null;
    }

    private ShowGuideProfileResponseDTO convertToProfileDTO(Guides guide) {
        if (guide == null)
            return null;

        return new ShowGuideProfileResponseDTO(guide.getFirstName(), guide.getLastName(),
                guide.getBio(), guide.getRating());
    }
    @Override
    public ShowGuideProfileResponseDTO getGuideProfile(Long id){
        Guides guide = guidesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nema vodica za navedeni id"));

        return convertToProfileDTO(guide);
    }
    @Override
    public List<ShowGuideProfileResponseDTO> getAllProfiles(){
        return guidesRepository.findAll().stream()
                .map(this::convertToProfileDTO)
                .toList();
    }

    @Override
    public void deleteGuide(Long id) {
        if(!guidesRepository.existsById(id)){
            throw new RuntimeException("Guide ne postoji, ne može se obrisati.");
        }
        guidesRepository.deleteById(id);
    }

    @Override
    public ShowGuideStatsResponseDTO saveGuide(CreateGuideRequestDTO dto) {
        Guides guide = new Guides();
        guide.setFirstName(dto.getFirstName());
        guide.setLastName(dto.getLastName());
        guide.setBio(dto.getBio());
        guide.setRating(dto.getRating() != null ? dto.getRating() : 0.0);

        Guides savedGuide = guidesRepository.save(guide);

        return new ShowGuideStatsResponseDTO(
                savedGuide.getFirstName() + " " + savedGuide.getLastName(),
                0,
                0,
                savedGuide.getRating()
        );
    }
    @Override
    public List<ShowGuideProfileResponseDTO> getByLanguage(String langCode){
        List<Guides> guides = guidesRepository.findByLanguages_LanguageCode(langCode);

        return guides.stream()
                .map(this::convertToProfileDTO)
                .collect(Collectors.toList());
    }
    @Override
    public List<ShowGuideProfileResponseDTO> getTopRated(Double minRating){
        List<Guides> guides = guidesRepository.findByRatingGreaterThanEqual(minRating);

        return guides.stream()
                .map(this::convertToProfileDTO)
                .collect(Collectors.toList());
    }
    @Override
    public ShowGuideStatsResponseDTO getGuideStats(Long id){
        Guides g = guidesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guide not found"));

        int activeCerts = (int) g.getCertifications().stream()
                .filter(c -> c.getExpiringDate().after(new Date()))
                .count();

        return new ShowGuideStatsResponseDTO(
                g.getFirstName() + " " + g.getLastName(),
                activeCerts,
                g.getLanguages().size(),
                g.getRating()
        );
    }

    @Transactional
    public ShowGuideProfileResponseDTO updateGuide(Long id, CreateGuideRequestDTO dto){
        Guides guide = guidesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vodič sa ID " + id + " nije pronađen."));

        guide.setFirstName(dto.getFirstName());
        guide.setLastName(dto.getLastName());
        guide.setBio(dto.getBio());

        if (dto.getRating() != null) {
            guide.setRating(dto.getRating());
        }
        Guides updatedGuide = guidesRepository.save(guide);

        return convertToProfileDTO(updatedGuide);
    }
}
