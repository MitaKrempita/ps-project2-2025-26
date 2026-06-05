package org.raf.feign;

import org.raf.dto.AdventureDetailResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "adventure-client", url = "http://adventures-service:8084/api/adventures")
public interface AdventureFeignClient {

    @GetMapping("/by-guide/{guideId}")
    List<AdventureDetailResponseDTO> getAdventuresForGuide(@PathVariable("guideId") Long guideId);

    @GetMapping("/cheapest")
    AdventureDetailResponseDTO getCheapestAdventure();
}
