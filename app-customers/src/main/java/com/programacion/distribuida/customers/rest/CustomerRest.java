package com.programacion.distribuida.customers.rest;

import com.programacion.distribuida.customers.dtos.BookDto;
import com.programacion.distribuida.customers.dtos.CustomerDto;
import com.programacion.distribuida.customers.services.interfaces.CustomerService;
import io.smallrye.stork.Stork;
import io.smallrye.stork.api.Service;
import io.smallrye.stork.api.ServiceInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.List;
import java.util.Map;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerRest {

    final CustomerService customerService;

    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8090")
    Integer servicePort;

    @Inject
    public CustomerRest(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GET
    public List<CustomerDto> getAll() {
        return customerService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Integer id) {
        return customerService.findByIdOptional(id)
                .map(Response::ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();
    }

    @POST
    public Response create(CustomerDto customerDto) {
        CustomerDto created = customerService.create(customerDto);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Integer id, CustomerDto customerDto) {
        return customerService.update(id, customerDto)
                .map(Response::ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Integer id) {
        boolean deleted = customerService.delete(id);
        if (deleted) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @GET
    @Path("/books")
    public List<BookDto> getAvailableBooks() {
        return customerService.findAvailableBooks();
    }

    @GET
    @Path("/books/{isbn}")
    public Response getBookByIsbn(@PathParam("isbn") String isbn) {
        try {
            BookDto book = customerService.findBookByIsbn(isbn);
            if (book != null) {
                return Response.ok(book).build();
            }
            return Response.status(Response.Status.NOT_FOUND).build();
        } catch (Exception e) {
            return Response.status(Response.Status.SERVICE_UNAVAILABLE)
                    .entity(Map.of("error", e.getMessage()))
                    .build();
        }
    }

    @GET
    @Path("/test-stork")
    public String testStork() {
        Stork stork = Stork.getInstance();
        Map<String, Service> services = stork.getServices();

        StringBuilder sb = new StringBuilder();
        sb.append("Stork Services:\n");

        services.forEach((serviceName, service) -> {
            sb.append("-----------------------\n");
            sb.append("Service Name: ").append(serviceName).append("\n");

            try {
                List<ServiceInstance> instances = service.getInstances()
                        .await()
                        .indefinitely();

                for (var instance : instances) {
                    sb.append("Instance: ").append(instance.getHost()).append(":").append(instance.getPort()).append("\n");
                }

                if (!instances.isEmpty()) {
                    ServiceInstance selected = service.getLoadBalancer().selectServiceInstance(instances);
                    sb.append("Selected Instance (Load Balancer): ")
                            .append(selected.getHost()).append(":").append(selected.getPort()).append("\n");
                }
            } catch (Exception e) {
                sb.append("Could not fetch instances: ").append(e.getMessage()).append("\n");
            }
        });

        return sb.toString();
    }
}
