package kz.aitu.HotelBookingsystem.controllers;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BookingService {

    private final JdbcTemplate jdbc;

    public BookingService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // READ ALL (join booking + room)
    public List<Map<String, Object>> listBookings() {
        String sql = """
            SELECT
              b.id              AS "bookingId",
              r.number          AS "roomNumber",
              r.type            AS "roomType",
              r.floor           AS "floor",
              r.price           AS "price",
              b.guest_name      AS "guestName",
              b.passport        AS "passport"
            FROM booking b
            JOIN room r ON r.number = b.room_number
            ORDER BY b.id
            """;
        return jdbc.queryForList(sql);
    }

    // READ ONE
    public Map<String, Object> getBookingById(int bookingId) {
        String sql = """
            SELECT
              b.id              AS "bookingId",
              r.number          AS "roomNumber",
              r.type            AS "roomType",
              r.floor           AS "floor",
              r.price           AS "price",
              b.guest_name      AS "guestName",
              b.passport        AS "passport"
            FROM booking b
            JOIN room r ON r.number = b.room_number
            WHERE b.id = ?
            """;
        try {
            return jdbc.queryForMap(sql, bookingId);
        } catch (EmptyResultDataAccessException e) {
            throw new RuntimeException("Booking not found: " + bookingId);
        }
    }

    // CREATE
    public int createBooking(int roomNumber, String guestName, String passport) {
        String sql = """
            INSERT INTO booking(room_number, guest_name, passport)
            VALUES (?, ?, ?)
            RETURNING id
            """;
        Integer id = jdbc.queryForObject(sql, Integer.class, roomNumber, guestName, passport);
        return id == null ? -1 : id;
    }

    // UPDATE
    public int updateBooking(int bookingId, int roomNumber, String guestName, String passport) {
        String sql = """
            UPDATE booking
            SET room_number = ?, guest_name = ?, passport = ?
            WHERE id = ?
            """;
        return jdbc.update(sql, roomNumber, guestName, passport, bookingId);
    }

    // DELETE
    public int deleteBooking(int bookingId) {
        String sql = "DELETE FROM booking WHERE id = ?";
        return jdbc.update(sql, bookingId);
    }
}
