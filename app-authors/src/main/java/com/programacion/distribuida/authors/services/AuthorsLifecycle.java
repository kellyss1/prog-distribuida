package com.programacion.distribuida.authors.services;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

public class AuthorsLifecycle {

    @Inject
    @ConfigProperty(name="consul.host", defaultValue = "127.0.0.1")
    String consultHost;

    @Inject
    @ConfigProperty(name = "consult.port", defaultValue = "8500")
    Integer consultPort;

    @Inject
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8070")
    Integer appPort;

    @Inject
    @ConfigProperty(name = "app.name")
    String appName;

    @PostConstruct()
    public void construct(){
        String ipAddress = "127.0.0.1";
        String serviceId  = "%s-%s:%d".formatted(appName, ipAddress,appPort);
    }

    public void init(@Observes StartupEvent event, Vertx vertx) {
        //System.out.println("AuthorsLifecycle.init() called");

        try {
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consultHost)
                    .setPort(consultPort);
            ConsulClient client = ConsulClient.create(vertx, options);

            String ipAddress = "127.0.0.1";
            String serviceId  = "%s-%s:%d".formatted(appName, ipAddress,appPort);

            ServiceOptions serviceOptions = new ServiceOptions()
                    .setName("app-authors")
                    .setId(ipAddress)
                    .setAddress("127.0.0.1")
                    .setPort(appPort);

            client.registerService(serviceOptions)
                    .onSuccess(it -> System.out.println("Service registered with consul: "+ serviceId))
                    .onFailure(it -> System.out.println("Service registration failed: "+ it.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void destroyed(@Observes ShutdownEvent event,Vertx vertx) {
        //System.out.println("AuthorsLifecycle.destroy() called");
        try {
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consultHost)
                    .setPort(consultPort);
            ConsulClient client = ConsulClient.create(vertx, options);

            String ipAddress = "127.0.0.1";
            String serviceId = "%s-%s:%d".formatted(appName, ipAddress, appPort);

            client.deregisterService(serviceId)
                    .onSuccess(it -> System.out.println("Service desregistered from "))
                    .onFailure(it -> System.out.println("Service desregistration fail"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
