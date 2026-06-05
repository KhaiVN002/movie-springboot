package com.movieapp.backend_springboot.dtos.responses.theater;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SeatDetailResponse {

    Long id;
    String name;
    Byte positionX;
    Byte positionY;
    SeatTypeResponse type;
    boolean isLocked;
    SeatStatusResponse status;

}
