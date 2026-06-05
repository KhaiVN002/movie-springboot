package com.movieapp.backend_springboot.mappers.reservation;

import com.movieapp.backend_springboot.dtos.responses.reservation.ReservationDetailResponse;
import com.movieapp.backend_springboot.entities.reservation.Reservation;
import com.movieapp.backend_springboot.mappers.showtime.ShowtimeMapper;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = {
                ShowtimeMapper.class,
                ReservationStatusMapper.class
        }
)
public interface ReservationMapper {

    ReservationDetailResponse toReservationDetailResponse(Reservation reservation);

}
