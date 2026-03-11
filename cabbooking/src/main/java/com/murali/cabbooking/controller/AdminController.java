package com.murali.cabbooking.controller;

import com.murali.cabbooking.entity.*;
import com.murali.cabbooking.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserRepository userRepository;
    private final CabRepository cabRepository;
    private final RideRepository rideRepository;

    // 👑 Admin Dashboard
    @GetMapping("/dashboard")
    public String dashboard() {
        return "Admin Dashboard 👑";
    }

    // 👤 Get all users
    @GetMapping("/all-users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 🚗 Get all cabs
    @GetMapping("/all-cabs")
    public List<Cab> getAllCabs() {
        return cabRepository.findAll();
    }

    // 🚖 Get all rides
    @GetMapping("/all-rides")
    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }
}