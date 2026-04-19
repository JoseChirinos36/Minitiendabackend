package org.acme.Product.Mapper;

import org.acme.Commons.ProductStatus;
import org.acme.Product.Dto.CreateProductDto;
import org.acme.Product.Dto.ProductDto;
import org.acme.Product.Entity.Product;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductMapper {

    public Product toEntity(CreateProductDto dto) {

        Product nuevoProducto = new Product();
        nuevoProducto.name = dto.nameProduct();
        nuevoProducto.stockTotal = dto.stockTotal();
        nuevoProducto.codeProduct = dto.codeProduct();
        nuevoProducto.status = ProductStatus.ACTIVE;
        nuevoProducto.stockReserve = 0;
        return nuevoProducto;
    }

    public ProductDto toDto(Product product) {
        return new ProductDto(product.id,
                product.codeProduct,
                product.name,
                product.stockTotal - product.stockReserve,
                product.stockReserve,
                product.status);
    }
}
