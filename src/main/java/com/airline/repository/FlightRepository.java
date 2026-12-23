
package com.airline.repository;

import com.airline.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    List<Flight>
    findBySourceIgnoreCaseAndDestinationIgnoreCaseAndDepartureTimeGreaterThanEqual(
        String source,
        String destination,
        LocalDateTime departureTime
    );

    boolean existsByFlightNumber(String flightNumber);
}
