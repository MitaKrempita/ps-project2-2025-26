package org.raf.repository;

import org.raf.model.TimeSlots;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimeSlotsRepository extends JpaRepository<TimeSlots, Long> {

    List<TimeSlots> findByAdventure_Id(Long adventureId);

    @Query("select t from TimeSlots t where t.currentOccupancy < t.maxParticipants")
    List<TimeSlots> findAvailableTimeSlots();
}
