package org.acme.Product.Entity;

import java.util.UUID;

import org.acme.Commons.ProductStatus;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "product")
public class Product extends PanacheEntityBase{

    @Id
    @GeneratedValue
    public UUID id;
    
    @Column(name = "code_product", nullable = false, unique = true)
    public String codeProduct;
    
    @Column(name = "name", nullable = false)
    public String name;
    
    @Column(name = "stock_total", nullable = false)
    public Integer stockTotal;

    @Column(name = "stock_reserve", nullable = false)
    public Integer stockReserve;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public ProductStatus status;

    @Version
    public Long version;

// Método helper: Un producto solo es reservable si está ACTIVO y tiene stock
    public boolean isReservable(int cantidadSolicitada) {
        return this.status == ProductStatus.ACTIVE && 
               this.stockTotal != null && 
               this.stockTotal >= cantidadSolicitada;
    }

}
