package com.progamacion.distribuida.books.config;

import com.progamacion.distribuida.books.clients.AuthorRestClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import org.eclipse.microprofile.rest.client.RestClientBuilder;

@ApplicationScoped
public class RestClientConfig {

    @Produces
    @ApplicationScoped
    public AuthorRestClient authorRestClient (){
        return RestClientBuilder.newBuilder()
                .baseUri("http://localhost:8070")
                .build(AuthorRestClient.class);
    }

}
