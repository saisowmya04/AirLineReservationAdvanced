
package com.airline.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class FlightJdbcDao {

    private final JdbcTemplate jdbcTemplate;

    public FlightJdbcDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Integer getAvailableSeats(Long flightId) {

        String sql =
            "SELECT available_seats FROM flights WHERE id = ?";

        return jdbcTemplate.queryForObject(
            sql,
            Integer.class,
            flightId
        );
    }

    public boolean reserveSeats(Long flightId, int seats) {

        String sql =
            "UPDATE flights " +
            "SET available_seats = available_seats - ? " +
            "WHERE id = ? AND available_seats >= ?";

        int rows = jdbcTemplate.update(
            sql,
            seats,
            flightId,
            seats
        );

        return rows == 1;
    }

    public void restoreSeats(Long flightId, int seats) {

        String sql =
            "UPDATE flights " +
            "SET available_seats = available_seats + ? " +
            "WHERE id = ? " +
            "AND available_seats + ? <= total_seats";

        int rows = jdbcTemplate.update(
            sql,
            seats,
            flightId,
            seats
        );

        if (rows != 1) {
            throw new IllegalStateException(
                "Unable to restore flight seats."
            );
        }
    }

    public void updateAvailableSeats(Long flightId, int seats) {

        String sql =
            "UPDATE flights SET available_seats = ? WHERE id = ?";

        jdbcTemplate.update(sql, seats, flightId);
    }
}
