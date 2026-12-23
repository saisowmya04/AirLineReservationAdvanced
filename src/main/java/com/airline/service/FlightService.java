
package com.airline.service;

import com.airline.entity.Flight;
import com.airline.exception.ResourceNotFoundException;
import com.airline.repository.FlightRepository;
import com.airline.repository.BookingRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;
    private final BookingRepository bookingRepository;

    public FlightService(
            FlightRepository flightRepository,
            BookingRepository bookingRepository) {

        this.flightRepository = flightRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Flight addFlight(Flight flight) {

        validateFlight(flight);

        if (flightRepository.existsByFlightNumber(
                flight.getFlightNumber())) {
            throw new IllegalArgumentException(
                "Flight number already exists."
            );
        }

        flight.setAvailableSeats(flight.getTotalSeats());

        return flightRepository.save(flight);
    }

    @Transactional(readOnly = true)
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Flight> searchFlights(
            String source,
            String destination,
            LocalDateTime departureTime) {

        if (source == null || source.isBlank() ||
            destination == null || destination.isBlank()) {

            throw new IllegalArgumentException(
                "Source and destination are required."
            );
        }

        LocalDateTime searchTime =
            departureTime == null ? LocalDateTime.now() : departureTime;

        return flightRepository
            .findBySourceIgnoreCaseAndDestinationIgnoreCaseAndDepartureTimeGreaterThanEqual(
                source.trim(),
                destination.trim(),
                searchTime
            );
    }

    @Transactional(readOnly = true)
    public Flight getFlightById(Long id) {

        return flightRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Flight not found.")
            );
    }

    @Transactional
    public Flight updateFlight(Long id, Flight updatedFlight) {

        Flight flight = getFlightById(id);

        validateFlight(updatedFlight);

        int bookedSeats =
            flight.getTotalSeats() - flight.getAvailableSeats();

        if (updatedFlight.getTotalSeats() < bookedSeats) {
            throw new IllegalArgumentException(
                "Total seats cannot be less than booked seats."
            );
        }

        flight.setFlightNumber(updatedFlight.getFlightNumber());
        flight.setAirlineName(updatedFlight.getAirlineName());
        flight.setSource(updatedFlight.getSource());
        flight.setDestination(updatedFlight.getDestination());
        flight.setDepartureTime(updatedFlight.getDepartureTime());
        flight.setArrivalTime(updatedFlight.getArrivalTime());
        flight.setPrice(updatedFlight.getPrice());
        flight.setTotalSeats(updatedFlight.getTotalSeats());

        flight.setAvailableSeats(
            updatedFlight.getTotalSeats() - bookedSeats
        );

        return flightRepository.save(flight);
    }
    
    
    @Transactional
    public void deleteFlight(Long id) {

        Flight flight = getFlightById(id);

        if (bookingRepository.existsByFlight_IdAndStatus(
                id, "CONFIRMED")) {
            throw new IllegalArgumentException(
                "Cannot delete a flight with confirmed bookings."
            );
        }

        flightRepository.delete(flight);
    }

    private void validateFlight(Flight flight) {

        if (flight.getFlightNumber() == null ||
            flight.getFlightNumber().isBlank() ||
            flight.getAirlineName() == null ||
            flight.getAirlineName().isBlank() ||
            flight.getSource() == null ||
            flight.getSource().isBlank() ||
            flight.getDestination() == null ||
            flight.getDestination().isBlank()) {

            throw new IllegalArgumentException(
                "Flight details are required."
            );
        }

        if (flight.getDepartureTime() == null ||
            flight.getArrivalTime() == null ||
            !flight.getArrivalTime().isAfter(
                flight.getDepartureTime())) {

            throw new IllegalArgumentException(
                "Invalid departure or arrival time."
            );
        }

        if (flight.getTotalSeats() <= 0 ||
            flight.getPrice() <= 0) {

            throw new IllegalArgumentException(
                "Seats and price must be greater than zero."
            );
        }
    }
}
