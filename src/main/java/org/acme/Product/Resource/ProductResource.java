package org.acme.Product.Resource;

import org.acme.Product.Dto.CreateProductDto;
import org.acme.Product.Services.ProductServices;

import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/product")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    ProductServices productServices;

    public ProductResource(ProductServices services)
    {
        this.productServices = services;
    }

    @POST
    public Response createProduct(@Valid CreateProductDto dto)
    {
        return Response
        .status(Response.Status.CREATED)
        .entity(productServices.createProduct(dto))
        .build();
    }

    @GET
    public Response listAllProducts(
        @DefaultValue("0") @QueryParam("page") int page,
            @DefaultValue("10") @QueryParam("size") int size
    ){
        return Response
        .status(Response.Status.OK)
        .entity(productServices.listProduct(page,size))
        .build();
    }
}
