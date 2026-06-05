package com.movieapp.backend_springboot.controllers.showtime;

import com.movieapp.backend_springboot.dtos.requests.showtime.ShowtimeCreationRequest;
import com.movieapp.backend_springboot.dtos.requests.showtime.ShowtimeUpdateRequest;
import com.movieapp.backend_springboot.dtos.responses.ApiResponse;
import com.movieapp.backend_springboot.dtos.responses.showtime.ShowtimeDetailResponse;
import com.movieapp.backend_springboot.dtos.responses.showtime.ShowtimeOptionResponse;
import com.movieapp.backend_springboot.services.showtime.ShowtimeService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/showtimes")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ShowtimeController {

    ShowtimeService showtimeService;

    @GetMapping("/movie/{movieId}")
    ResponseEntity<ApiResponse<List<ShowtimeOptionResponse>>> getShowtimeOptionsByMovieId(
            @PathVariable Long movieId
    ) {
        ApiResponse<List<ShowtimeOptionResponse>> response = ApiResponse.success(
            showtimeService.getShowtimeOptionsByMovieId(movieId)
        );
        return ResponseEntity.ok().body(response);
    }

    @PostMapping
    ResponseEntity<ApiResponse<Void>> createShowtime(
            @RequestBody ShowtimeCreationRequest request
    ) {
        showtimeService.createShowtime(request);
        ApiResponse<Void> response = ApiResponse.success(null);
        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{showtimeId}")
    ResponseEntity<ApiResponse<Void>> updateShowtime(
            @PathVariable Long showtimeId,
            @RequestBody ShowtimeUpdateRequest request
    ) {
        showtimeService.updateShowtime(showtimeId, request);
        ApiResponse<Void> response = ApiResponse.success(null);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/detail/{showtimeId}")
    ResponseEntity<ApiResponse<ShowtimeDetailResponse>> getShowtimeDetail(
            @PathVariable Long showtimeId
    ) {
        ApiResponse<ShowtimeDetailResponse> response = ApiResponse.success(
                showtimeService.getShowtimeDetail(showtimeId)
        );
        return ResponseEntity.ok().body(response);
    }

}
