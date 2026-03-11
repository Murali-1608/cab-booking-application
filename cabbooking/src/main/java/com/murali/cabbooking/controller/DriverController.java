package com.murali.cabbooking.controller;

import com.murali.cabbooking.entity.Cab;
import com.murali.cabbooking.entity.Ride;
import com.murali.cabbooking.entity.Role;
import com.murali.cabbooking.entity.RideStatus;
import com.murali.cabbooking.entity.User;
import com.murali.cabbooking.repository.CabRepository;
import com.murali.cabbooking.repository.RideRepository;
import com.murali.cabbooking.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/driver")
@RequiredArgsConstructor
public class DriverController {

    private final CabRepository cabRepository;
    private final RideRepository rideRepository;
    private final UserRepository userRepository;

    // 🚗 Driver Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        return "Welcome Driver 🚗 " + authentication.getName();
    }

    // 🚗 Add Cab
    @PostMapping("/add-cab")
    public Cab addCab(@RequestBody Cab cab, Authentication authentication) {

        String email = authentication.getName();

        User driver = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        if (driver.getRole() != Role.DRIVER) {
            throw new RuntimeException("Only DRIVER can add cab");
        }

        cab.setDriver(driver);
        cab.setAvailable(true);
        cab.setOnline(false);

        return cabRepository.save(cab);
    }

    // 📋 View Driver Rides
    @GetMapping("/my-rides")
    public List<Ride> myRides(Authentication authentication) {

        String email = authentication.getName();

        return rideRepository.findAll()
                .stream()
                .filter(ride ->
                        ride.getCab() != null &&
                                ride.getCab().getDriver() != null &&
                                ride.getCab().getDriver().getEmail().equals(email))
                .toList();
    }

    // ✅ Accept Ride
    @PostMapping("/accept-ride/{rideId}")
    public Ride acceptRide(@PathVariable Long rideId,
                           Authentication authentication) {

        String email = authentication.getName();

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        if (ride.getStatus() != RideStatus.REQUESTED) {
            throw new RuntimeException("Ride already processed");
        }

        if (!ride.getCab().getDriver().getEmail().equals(email)) {
            throw new RuntimeException("You are not assigned to this ride");
        }

        ride.setStatus(RideStatus.ACCEPTED);

        return rideRepository.save(ride);
    }

    // 🏁 Complete Ride
    @PostMapping("/complete-ride/{rideId}")
    public Ride completeRide(@PathVariable Long rideId,
                             Authentication authentication) {

        String email = authentication.getName();

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        if (ride.getStatus() != RideStatus.ACCEPTED) {
            throw new RuntimeException("Ride not accepted yet");
        }

        if (!ride.getCab().getDriver().getEmail().equals(email)) {
            throw new RuntimeException("You are not assigned to this ride");
        }

        ride.setStatus(RideStatus.COMPLETED);

        Cab cab = ride.getCab();
        cab.setAvailable(true);

        cabRepository.save(cab);

        return rideRepository.save(ride);
    }

    // ❌ Cancel Ride
    @PostMapping("/cancel-ride/{rideId}")
    public Ride cancelRideByDriver(@PathVariable Long rideId,
                                   Authentication authentication) {

        String email = authentication.getName();

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        if (!ride.getCab().getDriver().getEmail().equals(email)) {
            throw new RuntimeException("You are not assigned to this ride");
        }

        if (ride.getStatus() == RideStatus.COMPLETED) {
            throw new RuntimeException("Cannot cancel completed ride");
        }

        ride.setStatus(RideStatus.CANCELLED);

        Cab cab = ride.getCab();
        cab.setAvailable(true);

        cabRepository.save(cab);

        return rideRepository.save(ride);
    }

    // 📍 Update Driver Location
    @PutMapping("/update-location")
    public Cab updateLocation(@RequestParam Double latitude,
                              @RequestParam Double longitude,
                              Authentication authentication) {

        String email = authentication.getName();

        User driver = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        List<Cab> cabs = cabRepository.findByDriver(driver);

        if (cabs.isEmpty()) {
            throw new RuntimeException("Cab not found");
        }

        Cab cab = cabs.get(0);

        cab.setLatitude(latitude);
        cab.setLongitude(longitude);

        return cabRepository.save(cab);
    }

    // 🟢 Driver Go Online
    @PutMapping("/go-online")
    public Cab goOnline(Authentication authentication) {

        String email = authentication.getName();

        User driver = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        List<Cab> cabs = cabRepository.findByDriver(driver);

        if (cabs.isEmpty()) {
            throw new RuntimeException("Cab not found");
        }

        Cab cab = cabs.get(0);

        cab.setOnline(true);

        return cabRepository.save(cab);
    }

    // 🔴 Driver Go Offline
    @PutMapping("/go-offline")
    public Cab goOffline(Authentication authentication) {

        String email = authentication.getName();

        User driver = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        List<Cab> cabs = cabRepository.findByDriver(driver);

        if (cabs.isEmpty()) {
            throw new RuntimeException("Cab not found");
        }

        Cab cab = cabs.get(0);

        cab.setOnline(false);

        return cabRepository.save(cab);
    }

    // 🚕 Get Available Driver for Ride (NEW API)
    @GetMapping("/available")
    public Cab getAvailableDriver() {

        List<Cab> cabs = cabRepository.findAll()
                .stream()
                .filter(cab -> cab.isAvailable() && cab.isOnline())
                .toList();

        if (cabs.isEmpty()) {
            throw new RuntimeException("No drivers avaiwlable");
        }

        return cabs.get(0);
    }
}