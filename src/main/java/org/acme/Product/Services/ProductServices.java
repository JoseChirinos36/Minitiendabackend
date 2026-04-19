package org.acme.Product.Services;

import java.util.List;
import java.util.UUID;

import org.acme.Commons.MessageStatic;
import org.acme.Commons.PageDto;
import org.acme.Exceptions.DuplicateException;
import org.acme.Exceptions.InsuficientStockException;
import org.acme.Exceptions.NotFoundException;
import org.acme.Product.Dto.CreateProductDto;
import org.acme.Product.Dto.ProductDto;
import org.acme.Product.Entity.Product;
import org.acme.Product.Mapper.ProductMapper;
import org.acme.Product.Repository.ProductRepository;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.LockModeType;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ProductServices {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductServices(ProductRepository productRepository,
        ProductMapper productMapper
    )
    {
        this.repository = productRepository;
        this.mapper = productMapper;
    }

    @Transactional
    public ProductDto createProduct(CreateProductDto product){

        if(repository.existsByCode(product.codeProduct()))
            throw new DuplicateException(MessageStatic.ERROR_PRODUCT_EXISTS);
        
        Product nProduct = mapper.toEntity(product);

        repository.persist(nProduct);

        return mapper.toDto(nProduct);
    }
    
    public PageDto<ProductDto> listProduct(int pageIndex, int pageSize){
        PanacheQuery<Product> products = repository.findAll();

        products.page(pageIndex, pageSize);
        List<ProductDto> content = products.list().stream()
                .map(mapper::toDto)
                .toList();

        return new PageDto<>(content, pageSize, pageSize, pageIndex, pageSize);
    }

        
    @Transactional
    public void blockStock(UUID productId, Integer quantity) {

        Product product = repository.findByIdOptional(productId, LockModeType.PESSIMISTIC_WRITE)
            .orElseThrow(() -> new NotFoundException(MessageStatic.ERROR_PRODUCT_NOT_FOUND)); 

        int stockDisponible = product.stockTotal - product.stockReserve;

        if (stockDisponible < quantity) {
            throw new InsuficientStockException(MessageStatic.ERROR_INSUFFICIENT_STOCK);
        }

        product.stockReserve += quantity;
        repository.persist(product);
    }

    @Transactional
    public void releaseStock(UUID productId, Integer quantity){
        Product product = repository.findByIdOptional(productId, LockModeType.PESSIMISTIC_WRITE)
            .orElseThrow(() -> new NotFoundException(MessageStatic.ERROR_PRODUCT_NOT_FOUND)); 

            product.stockReserve -= quantity;

            if (product.stockReserve < 0)
                product.stockReserve = 0;
            
            repository.persist(product);
    }

}
