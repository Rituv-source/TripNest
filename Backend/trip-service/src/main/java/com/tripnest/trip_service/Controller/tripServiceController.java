package com.tripnest.trip_service.Controller;

import com.tripnest.trip_service.Model.Tripbox;
import com.tripnest.trip_service.Service.TripboxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/trips")
public class tripServiceController {
    @Autowired
    TripboxService tripboxService;
    @PostMapping
    public void tripServiceController(@RequestBody Tripbox tripbox) {
        tripboxService.save(tripbox);
    }
    @GetMapping
    public List<Tripbox> findAll() {
        return tripboxService.findAll();
    }
    @DeleteMapping("/delete/{Trip_id}")
    public void deleteTrip(@PathVariable("Trip_id") int trip_id) {
        tripboxService.deleteById(trip_id);
    }

}
