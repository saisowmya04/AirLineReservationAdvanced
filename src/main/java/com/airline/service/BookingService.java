
package com.airline.service;

import com.airline.dao.FlightJdbcDao;
import com.airline.entity.Booking;
import com.airline.entity.Flight;
import com.airline.entity.User;
import com.airline.exception.ResourceNotFoundException;
import com.airline.repository.BookingRepository;
import com.airline.repository.FlightRepository;
import com.airline.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;
    private final FlightJdbcDao flightJdbcDao;

    public BookingService(
            BookingRepository bookingRepository,
            FlightRepository flightRepository,
            UserRepository userRepository,
            FlightJdbcDao flightJdbcDao) {

        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
        this.flightJdbcDao = flightJdbcDao;
    }

    @Transactional
    public Booking bookFlight(
            Long userId,
            Long flightId,
            String passengerName,
            int passengerAge,
            String passengerGender,
            int numberOfSeats) {

        User user = userRepository.findById(userId)
            .orElseThrow(() ->
                new ResourceNotFoundException("User not found.")
            );

        Flight flight = flightRepository.findById(flightId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Flight not found.")
            );

        if (passengerName == null || passengerName.isBlank() ||
            passengerAge <= 0 ||
            passengerGender == null || passengerGender.isBlank() ||
            numberOfSeats <= 0 || numberOfSeats > 6) {

            throw new IllegalArgumentException(
                "Invalid passenger or seat details."
            );
        }

        if (!flight.getDepartureTime().isAfter(
                LocalDateTime.now())) {

            throw new IllegalArgumentException(
                "Cannot book a flight that has already departed."
            );
        }

        boolean reserved = flightJdbcDao.reserveSeats(
            flightId, numberOfSeats
        );

        if (!reserved) {
            throw new IllegalArgumentException(
                "Not enough seats available."
            );
        }

        Booking booking = new Booking();

        booking.setBookingReference(
            "AIR" + UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase()
        );

        booking.setUser(user);
        booking.setFlight(flight);
        booking.setPassengerName(passengerName.trim());
        booking.setPassengerAge(passengerAge);
        booking.setPassengerGender(passengerGender);
        booking.setBookingDate(LocalDateTime.now());
        booking.setNumberOfSeats(numberOfSeats);
        booking.setTotalAmount(
            flight.getPrice() * numberOfSeats
        );
        booking.setStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }

    @Transactional(readOnly = true)
    public List<Booking> getUserBookings(Long userId) {

        return bookingRepository
            .findByUser_IdOrderByBookingDateDesc(userId);
    }

    @Transactional(readOnly = true)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Transactional
    public void cancelBooking(Long bookingId, Long userId) {

        Booking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Booking not found.")
            );

        if (!booking.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException(
                "You cannot cancel another user's booking."
            );
        }

        if (!"CONFIRMED".equals(booking.getStatus())) {
            throw new IllegalArgumentException(
                "This booking cannot be cancelled."
            );
        }

        Flight flight = flightRepository.findById(
            booking.getFlight().getId()
        ).orElseThrow(() ->
            new ResourceNotFoundException("Flight not found.")
        );

        if (!flight.getDepartureTime().isAfter(
                LocalDateTime.now())) {

            throw new IllegalArgumentException(
                "Cannot cancel after flight departure."
            );
        }

        flightJdbcDao.restoreSeats(
            flight.getId(),
            booking.getNumberOfSeats()
        );

        booking.setStatus("CANCELLED");

        bookingRepository.save(booking);
    }
}
