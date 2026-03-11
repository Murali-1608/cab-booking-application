package com.murali.cabbooking.repository;

import com.murali.cabbooking.entity.Cab;
import com.murali.cabbooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CabRepository extends JpaRepository<Cab, Long> {

    // find cab by driver
    List<Cab> findByDriver(User driver);

    // find all available cabs
    List<Cab> findByAvailableTrue();

    // 🔥 ADD THIS METHOD
    List<Cab> findByAvailableTrueAndOnlineTrue();
}