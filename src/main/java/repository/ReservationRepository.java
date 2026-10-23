package repository;

import entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import entity.Foyer;
import org.springframework.stereotype.Repository;

@Repository
interface ReservationRepository extends JpaRepository<Reservation, Long> { }