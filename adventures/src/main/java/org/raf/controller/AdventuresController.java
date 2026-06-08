package org.raf.controller;

import org.raf.dto.AdventureDetailResponseDTO;
import org.raf.dto.CreateAdventureRequestDTO;
import org.raf.dto.ShowGuideProfileResponseDTO;
import org.raf.dto.ShowGuideStatsResponseDTO;
import org.raf.service.AdventuresService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adventures")
public class AdventuresController {

    private final AdventuresService adventuresService;

    public AdventuresController(AdventuresService adventuresService) {
        this.adventuresService = adventuresService;
    }

    @GetMapping
    public ResponseEntity<List<AdventureDetailResponseDTO>> getAdventures(){
        return ResponseEntity.ok(adventuresService.getAll());
    }

    @PostMapping
    public AdventureDetailResponseDTO createAdventure(@RequestBody CreateAdventureRequestDTO dto){
        return adventuresService.saveAdventure(dto);
    }

    @GetMapping("/by-guide/{guideId}")
    public List<AdventureDetailResponseDTO> getAdventuresForGuide(@PathVariable Long guideId) {
        return adventuresService.findAllByGuideId(guideId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdventure(@PathVariable Long id){
        adventuresService.deleteAdventure(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public AdventureDetailResponseDTO updateAdventure(@PathVariable Long id, @RequestBody CreateAdventureRequestDTO dto){
        return adventuresService.updateAdventure(id, dto);
    }

    @GetMapping("/filter/price")
    public List<AdventureDetailResponseDTO> findByPriceLessThan(Double price){
        return adventuresService.findByMaxPrice(price);
    }

    @GetMapping("/filter/difficulty")
    public List<AdventureDetailResponseDTO> filterByDifficulty(@RequestParam String difficulty) {
        return adventuresService.filterByDifficulty(difficulty);
    }

    @GetMapping("/{id}/details")
    public AdventureDetailResponseDTO getDetails(@PathVariable Long id) {
        return adventuresService.getFullAdventureDetails(id);
    }

    @GetMapping("/guide/{id}/profile")
    public ResponseEntity<ShowGuideProfileResponseDTO> getGuideProfile(@PathVariable Long id) {
        return ResponseEntity.ok(adventuresService.getSafeProfile(id));
    }

    @GetMapping("/guide/{id}/stats")
    public ResponseEntity<ShowGuideStatsResponseDTO> getGuideStats(@PathVariable Long id) {
        return ResponseEntity.ok(adventuresService.getSafeGuideStats(id));
    }
}
