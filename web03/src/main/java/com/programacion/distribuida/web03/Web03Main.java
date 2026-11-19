package com.programacion.distribuida.web03;

import io.helidon.config.Config;
import io.helidon.dbclient.DbClient;
import io.helidon.http.media.jsonb.JsonbSupport;
import io.helidon.webserver.WebServer;
import io.helidon.webserver.http.ServerRequest;
import io.helidon.webserver.http.ServerResponse;
import jakarta.json.Json;
import jakarta.json.JsonBuilderFactory;
import jakarta.json.JsonObject;

import java.util.Map;

public class Web03Main {

    private static DbClient dbClient;
    public static void handleBooks(ServerRequest req, ServerResponse res) {
        dbClient.execute()
                .createQuery("select * from books")
                .execute()
                //.map(row -> row.column("title").getString())
                .map(row -> Book.builder()
                        .title(row.column("title").getString())
                        .isbn(row.column("isbn").getString())
                )
                .forEach(System.out::println);

        //JSONB
        JsonBuilderFactory factory = Json.createBuilderFactory(Map.of());
        JsonObject book = factory.createObjectBuilder()
                .add("title", "El Quijote")
                .add("isbn", "178")
                .build();

        //JSONP
        var book1 = Book.builder()
                .title("Principito")
                .isbn("678")
                .build();

        //res.send("OK");
        res.send(book1);
    }

    static void main() {
        Config config = Config.create();

        var configttp = config.get("server");
        var configdb = config.get("db");

        var dbClient = DbClient.builder()
                .config(configdb)
                .build();

        WebServer.builder()
                //.port(8080)
                .config(configttp)
                .mediaContext(ctx -> ctx.addMediaSupport(JsonbSupport.create()))
                .routing(it -> it.get("/books", Web03Main::handleBooks))
                .build()
                .start();
    }
}
