
package com.airline.repository;

import com.airline.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUser_IdOrderByBookingDateDesc(Long userId);

    boolean existsByFlight_IdAndStatus(Long flightId, String status);
}
