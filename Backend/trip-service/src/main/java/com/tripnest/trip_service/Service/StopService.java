package com.tripnest.trip_service.Service;

import com.tripnest.trip_service.Model.Stop;
import com.tripnest.trip_service.Model.Tripbox;
import com.tripnest.trip_service.Repository.StopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StopService {
    @Autowired
    StopRepository stopRepository;
    public void saveStop(int Trip_id, Stop stop) {
        Tripbox trip = new Tripbox();
        trip.setTrip_id(Trip_id);
        stop.setTripbox(trip);
        stopRepository.save(stop);
    }

    public List<Stop> findStopById(int tripId) {
        return stopRepository.findByTripbox_TripIdOrderByDayIndexAscOrderIndexAsc(tripId);
    }

}
