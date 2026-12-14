package com.programacion.distribuida.customers.clients;

import com.programacion.distribuida.customers.dtos.AuthorDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/authors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(configKey = "author-client")
public interface AuthorRestClient {

    @GET
    List<AuthorDto> getAll();

    @GET
    @Path("/{id}")
    AuthorDto getById(@PathParam("id") Integer id);

    @GET
    @Path("/find/{isbn}")
    List<AuthorDto> findByBook(@PathParam("isbn") String isbn);
}
