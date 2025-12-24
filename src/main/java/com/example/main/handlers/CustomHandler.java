package com.example.main.handlers;


import java.time.Duration;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class CustomHandler {

	public Mono<ServerResponse> setUserById(ServerRequest request) {
		
		String id = request.pathVariable("id"); // extract the "id" from the request path
		
		return ServerResponse.ok().bodyValue("Set Manash with id : " + id);
		
	}
	
	public Mono<ServerResponse> getUserById(ServerRequest request) {
		
		String id = request.pathVariable("id"); // extract the "id" from the request path
		
		return ServerResponse.ok().bodyValue("Get Manash with id : " + id);
		
	}
	
	public Mono<ServerResponse> getAllUsers(ServerRequest request) {
		
		Flux<String> flux = Flux.just("A", "B", "C")
				.delayElements(Duration.ofMillis(1000));
				
		return ServerResponse.ok()
				.contentType(MediaType.TEXT_EVENT_STREAM)
				.body(flux, String.class);
		
	}
}
