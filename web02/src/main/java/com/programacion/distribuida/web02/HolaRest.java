package com.programacion.distribuida.web02;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;

import java.time.LocalDate;

@Path("/hola")
public class HolaRest {

    @GET
    @Path("/{name}")
    @Produces("text/plain")
    public String hola(@PathParam("name") String name) {
        return "Hola %s - %s".formatted(name, LocalDate.now());
    }

}
