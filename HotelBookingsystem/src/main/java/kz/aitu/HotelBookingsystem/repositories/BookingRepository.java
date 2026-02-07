package kz.aitu.HotelBookingsystem.repositories;

import kz.aitu.HotelBookingsystem.controllers.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
