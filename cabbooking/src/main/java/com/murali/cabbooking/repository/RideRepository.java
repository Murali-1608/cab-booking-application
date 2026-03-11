package com.murali.cabbooking.repository;

import com.murali.cabbooking.entity.Ride;
import com.murali.cabbooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByUser(User user);
}