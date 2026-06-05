package com.movieapp.backend_springboot.mappers.product;

import com.movieapp.backend_springboot.dtos.requests.product.ProductCreationRequest;
import com.movieapp.backend_springboot.dtos.requests.product.ProductUpdateRequest;
import com.movieapp.backend_springboot.dtos.responses.product.ProductCheckoutResponse;
import com.movieapp.backend_springboot.dtos.responses.product.ProductDetailResponse;
import com.movieapp.backend_springboot.dtos.responses.product.ProductReservationItemResponse;
import com.movieapp.backend_springboot.dtos.responses.product.ProductSimpleResponse;
import com.movieapp.backend_springboot.entities.product.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ProductMapper {

    ProductDetailResponse toProductDetailResponse(Product product);

    List<ProductDetailResponse> toListProductDetailResponse(List<Product> products);

    ProductCheckoutResponse toProductCheckoutResponse(Product product);

    ProductSimpleResponse toProductSimpleResponse(Product product);

    Product toProduct(ProductCreationRequest request);

    void update(@MappingTarget Product product, ProductUpdateRequest request);

}
