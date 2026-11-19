package com.programacion.distribuida.web02;

import jakarta.ws.rs.SeBootstrap;

import java.net.URI;

public class Web02Main {
    static void main() throws InterruptedException {
        SeBootstrap.Configuration config = SeBootstrap.Configuration.builder()
                .host("0.0.0.0")
                .port(8080)
                .protocol("http")
                .build();

        SeBootstrap.start(MiAplicacionRest.class, config)
                .thenAccept(instance -> {
                    URI uri = instance.configuration().baseUri();

                    System.out.println("Servidor Iniciado " + uri);
                })
                .exceptionally(e -> {
                    e.printStackTrace();
                    return null;
                });

        Thread.currentThread().join();
    }
}
