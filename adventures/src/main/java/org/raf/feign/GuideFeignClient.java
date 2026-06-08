package org.raf.feign;

import org.raf.dto.ShowGuideProfileResponseDTO;
import org.raf.dto.ShowGuideStatsResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "guide-client", url = "http://guides-service:8085/api/guides")
public interface GuideFeignClient {

    @GetMapping("/{id}")
    ShowGuideProfileResponseDTO getGuideProfile(@PathVariable("id") Long id);

    @GetMapping("/{id}/stats")
    ShowGuideStatsResponseDTO getGuideStats(@PathVariable("id") Long id);
}
