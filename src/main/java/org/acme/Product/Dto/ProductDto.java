package org.acme.Product.Dto;

import java.util.UUID;

import org.acme.Commons.ProductStatus;

public record ProductDto(
    UUID id,
    String codeProduct,
    String nameProduct,
    Integer stockAviable,
    Integer stockReserve,
    ProductStatus status
) {

}
