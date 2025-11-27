package com.example.apigateway2;


import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayConfig {

    @Bean
    public RouteLocator gatewayRouter(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("home", r -> r.path("/home")
                        .filters(f -> f.rewritePath("/home", "/api/kursevi")
                                .addRequestHeader("x-api-key", "validKey123"))
                        .uri("lb://KursServis"))
                .route("reservations", r -> r.path("/reservations")
                        .filters(f -> f.rewritePath("/reservations", "/apiRez/getRezervacije")
                                .addRequestHeader("x-api-key", "validKey123"))
                        .uri("lb://reservation-service"))
                .route("comments", r -> r.path("/comments")
                        .filters(f -> f.rewritePath("/comments", "/apiKom/getComments")
                                .addRequestHeader("x-api-key", "validKey123"))
                        .uri("lb://komentar-service"))

                .build();
    }
}
