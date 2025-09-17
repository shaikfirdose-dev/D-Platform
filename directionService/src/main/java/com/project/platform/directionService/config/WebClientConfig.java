package com.project.platform.directionService.config;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.util.concurrent.TimeUnit;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient googleMapsWebClient() {
        // Configure Netty HTTP client with timeouts
        HttpClient httpClient = HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000) // connection timeout
                .doOnConnected(conn -> conn
                        .addHandlerLast(new ReadTimeoutHandler(5000, TimeUnit.MILLISECONDS)) // read timeout
                        .addHandlerLast(new WriteTimeoutHandler(5000, TimeUnit.MILLISECONDS)) // write timeout
                );

        return WebClient.builder()
                .baseUrl("https://maps.googleapis.com/maps/api/directions/json")
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .filter(logRequest())   // log outgoing requests
                .filter(logResponse())  // log incoming responses
                .build();
    }

    // Log request details
    private ExchangeFilterFunction logRequest() {
        return ExchangeFilterFunction.ofRequestProcessor(request -> {
            System.out.println("➡️ Request: " + request.method() + " " + request.url());
            request.headers().forEach((name, values) ->
                    values.forEach(value -> System.out.println("   " + name + ": " + value))
            );
            return reactor.core.publisher.Mono.just(request);
        });
    }

    // Log response details
    private ExchangeFilterFunction logResponse() {
        return ExchangeFilterFunction.ofResponseProcessor(response -> {
            System.out.println("⬅️ Response status: " + response.statusCode());
            return reactor.core.publisher.Mono.just(response);
        });
    }
}