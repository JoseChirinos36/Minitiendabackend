package org.acme.Product.Repository;

import java.util.Optional;
import java.util.UUID;

import org.acme.Product.Entity.Product;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.LockModeType;

@ApplicationScoped
public class ProductRepository implements PanacheRepository<Product> {

    public Optional<Product> findByCode(String code) {
        return find("codeProduct", code)
                .firstResultOptional();
    }

    public boolean existsByCode(String code) {
        return count("codeProduct", code) > 0;
    }
    public Optional<Product> findByIdOptional(UUID idProduct, LockModeType lockMode){
        return find("id", idProduct)
        .withLock(lockMode)
        .firstResultOptional();
    }
}
