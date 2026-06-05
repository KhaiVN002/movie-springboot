package com.movieapp.backend_springboot.dtos.responses.showtime;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ShowtimeStatusResponse {

    Byte id;
    String name;

}
