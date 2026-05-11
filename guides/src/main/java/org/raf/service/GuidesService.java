package org.raf.service;

import org.raf.dto.AdventureDetailResponseDTO;
import org.raf.dto.CreateGuideRequestDTO;
import org.raf.dto.ShowGuideProfileResponseDTO;
import org.raf.dto.ShowGuideStatsResponseDTO;

import java.util.List;

public interface GuidesService {

    ShowGuideProfileResponseDTO getGuideProfile(Long id);

    List<ShowGuideProfileResponseDTO> getAllProfiles();

    void deleteGuide(Long id);

    ShowGuideStatsResponseDTO saveGuide(CreateGuideRequestDTO dto);

    List<ShowGuideProfileResponseDTO> getByLanguage(String langCode);

    List<ShowGuideProfileResponseDTO> getTopRated(Double minRating);

    ShowGuideStatsResponseDTO getGuideStats(Long id);

    ShowGuideProfileResponseDTO updateGuide(Long id, CreateGuideRequestDTO dto);

    List<AdventureDetailResponseDTO> fallbackAdventures(Long guideId, Throwable t);

    List<AdventureDetailResponseDTO> getAdventuresForGuideSafe(Long guideId);

    AdventureDetailResponseDTO getSafeCheapestAdventure();
}
