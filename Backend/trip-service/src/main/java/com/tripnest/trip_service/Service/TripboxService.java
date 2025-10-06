package com.tripnest.trip_service.Service;

import com.tripnest.trip_service.Model.Tripbox;
import com.tripnest.trip_service.Repository.TripboxRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TripboxService {

    @Autowired
    TripboxRepository tripboxRepository;
    public void save(Tripbox tripbox) {
        tripboxRepository.save(tripbox);
    }

    public List<Tripbox> findAll() {
        return tripboxRepository.findAll();
    }

    public void deleteById(int tripId) {
        tripboxRepository.deleteById(tripId);
    }
}
