package com.murali.cabbooking.service;

import com.murali.cabbooking.entity.*;
import com.murali.cabbooking.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RideService {

    private final RideRepository rideRepository;
    private final CabRepository cabRepository;
    private final UserRepository userRepository;

    /* ==========================
       DISTANCE CALCULATION
    ========================== */

    public double calculateDistance(double lat1, double lon1,
                                    double lat2, double lon2) {

        final int R = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2)
                * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }

    /* ==========================
       BOOK RIDE
    ========================== */

    public Ride bookRide(Double pickupLat,
                         Double pickupLng,
                         Double dropLat,
                         Double dropLng,
                         String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        /* FIX: find ANY available cab */

        List<Cab> availableCabs = cabRepository.findByAvailableTrue();

        if (availableCabs.isEmpty()) {
            throw new RuntimeException("No drivers available");
        }

        /* FIND NEAREST DRIVER */

        Cab nearestCab = availableCabs.stream()
                .min(Comparator.comparing(cab ->
                        calculateDistance(
                                pickupLat,
                                pickupLng,
                                cab.getLatitude(),
                                cab.getLongitude()
                        )
                ))
                .orElseThrow(() -> new RuntimeException("No nearby driver"));

        /* CALCULATE DISTANCE */

        double distance = calculateDistance(
                pickupLat,
                pickupLng,
                dropLat,
                dropLng
        );

        /* FARE CALCULATION */

        double fare = Math.round(distance * 20);

        /* DRIVER BUSY */

        nearestCab.setAvailable(false);
        cabRepository.save(nearestCab);

        Ride ride = Ride.builder()
                .pickupLat(pickupLat)
                .pickupLng(pickupLng)
                .dropLat(dropLat)
                .dropLng(dropLng)
                .fare(fare)
                .status(RideStatus.REQUESTED)
                .user(user)
                .cab(nearestCab)
                .build();

        return rideRepository.save(ride);
    }

}