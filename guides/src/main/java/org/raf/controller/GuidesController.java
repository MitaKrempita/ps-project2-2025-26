package org.raf.controller;

import org.raf.dto.AdventureDetailResponseDTO;
import org.raf.dto.CreateGuideRequestDTO;
import org.raf.dto.ShowGuideProfileResponseDTO;
import org.raf.dto.ShowGuideStatsResponseDTO;
import org.raf.model.Guides;
import org.raf.service.GuidesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guides")
public class GuidesController {

    private final GuidesService guidesService;

    public GuidesController(GuidesService guidesService) {
        this.guidesService = guidesService;
    }

    @GetMapping
    public List<ShowGuideProfileResponseDTO> findAll(){
        return guidesService.getAllProfiles();
    }

    @GetMapping("/{id}")
    public ShowGuideProfileResponseDTO findGuideById(@PathVariable Long id){
        return guidesService.getGuideProfile(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGuideById(@PathVariable Long id) {
        guidesService.deleteGuide(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<ShowGuideStatsResponseDTO> createGuide(@RequestBody CreateGuideRequestDTO dto) {
        ShowGuideStatsResponseDTO savedGuide = guidesService.saveGuide(dto);
        return new ResponseEntity<>(savedGuide, HttpStatus.CREATED);
    }

    @GetMapping("/search/language")
    public List<ShowGuideProfileResponseDTO> getByLanguage(@RequestParam String langCode) {
        return guidesService.getByLanguage(langCode);
    }

    @GetMapping("/search/rating")
    public List<ShowGuideProfileResponseDTO> getByRating(@RequestParam Double minRating) {
        return guidesService.getTopRated(minRating);
    }

    @GetMapping("/{id}/stats")
    public ShowGuideStatsResponseDTO getStats(@PathVariable Long id) {
        return guidesService.getGuideStats(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShowGuideProfileResponseDTO> updateGuide(@PathVariable Long id, @RequestBody CreateGuideRequestDTO dto) {
        ShowGuideProfileResponseDTO updatedGuide = guidesService.updateGuide(id, dto);
        return ResponseEntity.ok(updatedGuide);
    }

    @GetMapping("/{guideId}/adventures")
    public ResponseEntity<List<AdventureDetailResponseDTO>> getAdventuresByGuide(@PathVariable Long guideId) {
        return ResponseEntity.ok(guidesService.getAdventuresForGuideSafe(guideId));
    }

    @GetMapping("/adventures/cheapest")
    public ResponseEntity<AdventureDetailResponseDTO> getCheapest() {
        return ResponseEntity.ok(guidesService.getSafeCheapestAdventure());
    }
}
