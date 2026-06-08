package org.raf.service.impl;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.raf.dto.TimeSlotsResponseDTO;
import org.raf.mappers.Factory;
import org.raf.model.TimeSlots;
import org.raf.repository.TimeSlotsRepository;
import org.raf.service.TimeSlotsService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TimeSlotsServiceImpl implements TimeSlotsService {

    private final TimeSlotsRepository timeSlotsRepository;
    private final Factory mapperFactory;

    public TimeSlotsServiceImpl(TimeSlotsRepository timeSlotsRepository, Factory mapperFactory) {
        this.timeSlotsRepository = timeSlotsRepository;
        this.mapperFactory = mapperFactory;
    }

    @Override
    public List<TimeSlotsResponseDTO> getById(Long id) {
        return timeSlotsRepository.findByAdventure_Id(id).stream().map(
                slot ->(TimeSlotsResponseDTO) mapperFactory.getMapper(TimeSlots.class).toDto(slot)).toList();
    }

    @Override
    public List<TimeSlotsResponseDTO> getAllAvailableSlots() {
        return timeSlotsRepository.findAvailableTimeSlots().stream()
                .map(slot -> (TimeSlotsResponseDTO) mapperFactory.getMapper(TimeSlots.class).toDto(slot))
                .collect(Collectors.toList());
    }

    public void validateTimeSlot(Long slotId) {
        TimeSlots slot = timeSlotsRepository.findById(slotId)
                .orElseThrow(() -> new EntityNotFoundException("Termin sa ID " + slotId + " ne postoji."));

        if (slot.getStartDate().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("Ne možete rezervisati termin koji je prošao.");
        }
        if (slot.getCurrentOccupancy() >= slot.getMaxParticipants()) {
            throw new IllegalStateException("Termin je popunjen.");
        }
    }

    @Transactional
    public String bookSlot(Long slotId) {
        validateTimeSlot(slotId);
        TimeSlots slot = timeSlotsRepository.findById(slotId).orElseThrow();

        slot.setCurrentOccupancy(slot.getCurrentOccupancy() + 1);
        timeSlotsRepository.save(slot);
        return "Uspešno rezervisano!";
    }
}
