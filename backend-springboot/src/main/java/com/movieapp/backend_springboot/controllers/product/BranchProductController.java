package com.movieapp.backend_springboot.controllers.product;

import com.movieapp.backend_springboot.dtos.requests.product.BranchProductCreationRequest;
import com.movieapp.backend_springboot.dtos.requests.product.BranchProductUpdateRequest;
import com.movieapp.backend_springboot.dtos.responses.ApiResponse;
import com.movieapp.backend_springboot.services.product.BranchProductService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/branch-product")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BranchProductController {

    BranchProductService branchProductService;

    @PostMapping
    ResponseEntity<ApiResponse<Void>> createBranchProduct(
            @RequestBody BranchProductCreationRequest request
    ) {
        branchProductService.createBranchProduct(request);
        ApiResponse<Void> response = ApiResponse.success(null);
        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{branchProductId}")
    ResponseEntity<ApiResponse<Void>> updateBranchProduct(
            @PathVariable Short branchProductId,
            @RequestBody BranchProductUpdateRequest request
    ) {
        branchProductService.updateBranchProduct(branchProductId, request);
        ApiResponse<Void> response = ApiResponse.success(null);
        return ResponseEntity.ok().body(response);
    }

}
