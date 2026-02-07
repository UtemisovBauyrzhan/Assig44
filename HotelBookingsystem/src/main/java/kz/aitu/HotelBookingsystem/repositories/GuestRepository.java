package kz.aitu.HotelBookingsystem.repositories;

import kz.aitu.HotelBookingsystem.controllers.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}
