package org.raf.service;

import org.raf.dto.TimeSlotsResponseDTO;

import java.util.List;

public interface TimeSlotsService {

    List<TimeSlotsResponseDTO> getAllAvailableSlots();
    List<TimeSlotsResponseDTO> getById(Long id);
    String bookSlot(Long slotId);
}
