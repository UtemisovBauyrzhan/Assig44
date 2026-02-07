package kz.aitu.HotelBookingsystem.controllers;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Room room;

    @ManyToOne
    private Guest guest;

    private LocalDate checkIn;
    private LocalDate checkOut;

    // getters & setters
}