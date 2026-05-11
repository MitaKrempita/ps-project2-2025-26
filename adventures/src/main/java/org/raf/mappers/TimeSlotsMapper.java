package org.raf.mappers;

import org.raf.dto.TimeSlotsResponseDTO;
import org.raf.model.TimeSlots;
import org.springframework.stereotype.Component;

@Component
public class TimeSlotsMapper implements MapperFactory<TimeSlots, TimeSlotsResponseDTO>{

    @Override
    public Class<TimeSlots> getEntityType() {
        return TimeSlots.class;
    }

    @Override
    public TimeSlots toEntity(TimeSlotsResponseDTO dto) {
        TimeSlots entity = new TimeSlots();
        entity.setStartDate(dto.getStartTime());
        entity.setMaxParticipants(dto.getMaxParticipants());
        entity.setCurrentOccupancy(dto.getCurrentOccupancy());
        return entity;
    }

    @Override
    public TimeSlotsResponseDTO toDto(TimeSlots entity) {
        TimeSlotsResponseDTO dto = new TimeSlotsResponseDTO();

        dto.setId(entity.getId());
        dto.setStartTime(entity.getStartDate());
        dto.setMaxParticipants(entity.getMaxParticipants());
        dto.setCurrentOccupancy(entity.getCurrentOccupancy());

        double percentage = (double) entity.getCurrentOccupancy() / entity.getMaxParticipants() * 100;
        dto.setOccupancyPercentage(Math.round(percentage * 100.0) / 100.0);
        dto.setFreeSpots(entity.getMaxParticipants() - entity.getCurrentOccupancy());

        if (entity.getAdventure() != null) {
            dto.setAdventureTitle(entity.getAdventure().getTitle());
        } else {
            dto.setAdventureTitle("N/A");
        }

        return dto;
    }
}
