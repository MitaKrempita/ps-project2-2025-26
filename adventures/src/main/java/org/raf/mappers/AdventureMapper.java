package org.raf.mappers;

import org.raf.dto.AdventureDetailResponseDTO;
import org.raf.dto.TimeSlotsResponseDTO;
import org.raf.model.Adventures;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AdventureMapper implements MapperFactory<Adventures, AdventureDetailResponseDTO>{

    @Override
    public Class<Adventures> getEntityType() {
        return Adventures.class;
    }

    @Override
    public Adventures toEntity(AdventureDetailResponseDTO dto) {
        Adventures entity = new Adventures();
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setBasePrice(dto.getPrice());

        return entity;
    }

    @Override
    public AdventureDetailResponseDTO toDto(Adventures entity) {
        AdventureDetailResponseDTO dto = new AdventureDetailResponseDTO();
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        dto.setPrice(entity.getBasePrice());

        if (entity.getTimeSlots() != null) {
            List<TimeSlotsResponseDTO> slots = entity.getTimeSlots().stream()
                    .map(s -> new TimeSlotsResponseDTO(
                            s.getId(), s.getStartDate(), s.getMaxParticipants(), s.getCurrentOccupancy(),
                            (double) s.getCurrentOccupancy() / s.getMaxParticipants() * 100,
                            s.getMaxParticipants() - s.getCurrentOccupancy())).toList();
            dto.setAvailableSlots(slots);
        }
        return dto;
    }
}
