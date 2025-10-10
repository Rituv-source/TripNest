package com.tripnest.trip_service.Repository;

import com.tripnest.trip_service.Model.Stop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StopRepository extends JpaRepository<Stop,Integer> {
    List<Stop> findByTripbox_TripIdOrderByDayIndexAscOrderIndexAsc(int tripId);
}
