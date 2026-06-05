package com.movieapp.backend_springboot.dtos.responses.movie;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MovieCastResponse {

    Long id;
    PersonPreviewResponse person;
    String character;
    Short order;

}
