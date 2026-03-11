package com.murali.cabbooking.controller;

import com.murali.cabbooking.entity.Ride;
import com.murali.cabbooking.repository.RideRepository;
import com.murali.cabbooking.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class UserRideController {

    private final RideService rideService;
    private final RideRepository rideRepository;

    // 🚕 Book Ride
    @PostMapping("/book-ride")
    public Ride bookRide(
            @RequestParam Double pickupLat,
            @RequestParam Double pickupLng,
            @RequestParam Double dropLat,
            @RequestParam Double dropLng,
            Authentication authentication
    ) {

        String email = authentication.getName();

        return rideService.bookRide(
                pickupLat,
                pickupLng,
                dropLat,
                dropLng,
                email
        );
    }

    // 📜 User Ride History
    @GetMapping("/my-rides")
    public List<Ride> getMyRides(Authentication authentication){

        String email = authentication.getName();

        return rideRepository.findAll()
                .stream()
                .filter(ride -> ride.getUser().getEmail().equals(email))
                .toList();
    }
}