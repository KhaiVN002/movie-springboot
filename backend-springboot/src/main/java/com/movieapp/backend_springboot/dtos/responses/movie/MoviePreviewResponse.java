package com.movieapp.backend_springboot.dtos.responses.movie;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MoviePreviewResponse {

    Long id;
    String title;
    String posterURL;
    AgeRatingLabelResponse ageRating;

}
