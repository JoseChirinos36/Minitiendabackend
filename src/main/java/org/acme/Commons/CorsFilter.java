package org.acme.Commons;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;

@Provider
public class CorsFilter implements ContainerResponseFilter {

    @Override
    public void filter(ContainerRequestContext requestContext,
                       ContainerResponseContext responseContext)throws IOException {

        // 1. Permitimos el origen del Frontend
        responseContext.getHeaders().add("Access-Control-Allow-Origin", "http://localhost:3000");
        // 2. Permitimos las credenciales (cookies, auth)
        responseContext.getHeaders().add("Access-Control-Allow-Credentials", "true");
        // 3. Permitimos los encabezados comunes
        responseContext.getHeaders().add("Access-Control-Allow-Headers", "origin, content-type, accept, authorization");
        // 4. Permitimos los verbos HTTP que usará el Front
        responseContext.getHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS, HEAD");
    }
}
