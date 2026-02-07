package kz.aitu.HotelBookingsystem.repositories;

import kz.aitu.HotelBookingsystem.controllers.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
