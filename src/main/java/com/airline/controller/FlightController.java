
package com.airline.controller;

import com.airline.entity.Flight;
import com.airline.entity.User;
import com.airline.service.FlightService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping("/dashboard")
    public String dashboard(
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        return "dashboard";
    }

    @GetMapping("/search-flights")
    public String searchPage(HttpSession session) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        return "search-flights";
    }

    @PostMapping("/flights/search")
    public String searchFlights(
            @RequestParam String source,
            @RequestParam String destination,
            @RequestParam String departureTime,
            HttpSession session,
            Model model) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        try {
            LocalDateTime dateTime = LocalDateTime.parse(
                departureTime,
                DateTimeFormatter.ISO_LOCAL_DATE_TIME
            );

            List<Flight> flights = flightService.searchFlights(
                source,
                destination,
                dateTime
            );

            model.addAttribute("flights", flights);
            model.addAttribute("source", source);
            model.addAttribute("destination", destination);

            return "flight-results";

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "search-flights";
        }
    }
}
