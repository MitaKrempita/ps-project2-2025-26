package org.raf.service;

import org.raf.dto.AdventureDetailResponseDTO;
import org.raf.dto.CreateAdventureRequestDTO;
import org.raf.dto.ShowGuideProfileResponseDTO;
import org.raf.dto.ShowGuideStatsResponseDTO;
import org.raf.model.Adventures;

import java.util.List;

public interface AdventuresService {

    AdventureDetailResponseDTO saveAdventure(CreateAdventureRequestDTO dto);

    void deleteAdventure(Long id);

    List<AdventureDetailResponseDTO> findByMaxPrice(double maxPrice);

    AdventureDetailResponseDTO updateAdventure(Long id, CreateAdventureRequestDTO dto);

    AdventureDetailResponseDTO getFullAdventureDetails(Long id);

    List<AdventureDetailResponseDTO> filterByDifficulty(String difficulty);

    ShowGuideProfileResponseDTO getSafeProfile(Long id);

    List<AdventureDetailResponseDTO> getAll();

    ShowGuideStatsResponseDTO getSafeGuideStats(Long id);

    List<AdventureDetailResponseDTO> findAllByGuideId(Long guideId);
}
