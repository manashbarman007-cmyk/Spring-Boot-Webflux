package com.example.main.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;
import com.example.main.handlers.CustomHandler;

@Configuration
public class Router {

	@Bean
	public RouterFunction<ServerResponse> setRouters(CustomHandler handler) {
		
		RouterFunction<ServerResponse> routerFunction = RouterFunctions.route()
		.POST("/user/{id}", RequestPredicates.contentType(MediaType.ALL), handler :: setUserById)
		.GET("/get-user/{id}", handler :: getUserById)
		.GET("/users", handler :: getAllUsers)
		.build();
		
		return routerFunction;
	}
	
}
