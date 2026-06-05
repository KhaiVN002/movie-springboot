package com.movieapp.backend_springboot.dtos.requests.movie;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MovieCastCreationRequest {

    Long personId;
    String character;
    Short order;

}
