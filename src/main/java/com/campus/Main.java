package com.campus;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import java.net.URI;

public class Main {

    public static final String BASE_URI = "http://localhost:8081/";

    public static void main(String[] args) throws Exception {

        ResourceConfig config = new ResourceConfig()
                .packages("com.campus.resource",
                          "com.campus.mapper",
                          "com.campus.filter");

        HttpServer server = GrizzlyHttpServerFactory
                .createHttpServer(URI.create(BASE_URI), config);

        System.out.println("====================================");
        System.out.println(" Smart Campus API - Server Started!");
        System.out.println(" URL: " + BASE_URI + "api/v1");
        System.out.println("====================================");
        System.out.println("Press ENTER to stop server...");
        System.in.read();
        server.stop();
    }
}