package com.movieapp.backend_springboot.repositories.ticket;

import com.movieapp.backend_springboot.entities.ticket.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByReservationShowtimeMovieId(Long movieId);

    List<Ticket> findByReservationShowtimeMovieIdAndReservationStartTimeGreaterThanEqualAndReservationStartTimeLessThan(
            Long movieId,
            LocalDateTime from,
            LocalDateTime to
    );

}
