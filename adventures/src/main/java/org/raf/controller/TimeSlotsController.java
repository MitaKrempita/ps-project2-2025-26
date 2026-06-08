package org.raf.controller;

import lombok.RequiredArgsConstructor;
import org.raf.dto.TimeSlotsResponseDTO;
import org.raf.service.TimeSlotsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/timeslots")
public class TimeSlotsController {

    private final TimeSlotsService timeSlotsService;

    @GetMapping
    public List<TimeSlotsResponseDTO> getAll(){
        return timeSlotsService.getAllAvailableSlots();
    }

    @GetMapping("/{id}")
    public List<TimeSlotsResponseDTO> getOne(@PathVariable Long id){
        return timeSlotsService.getById(id);
    }

    @PostMapping("/{id}/book")
    public ResponseEntity<String> book(@PathVariable Long id) {
        return ResponseEntity.ok(timeSlotsService.bookSlot(id));
    }
}
