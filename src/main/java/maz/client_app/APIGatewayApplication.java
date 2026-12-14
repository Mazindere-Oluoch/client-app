package maz.client_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class APIGatewayApplication {
	/*
	* is the API gateway
	* Acts as the central entry point for incoming client requests.
    * Routes requests to the appropriate microservice.*/

	public static void main(String[] args) {
		SpringApplication.run(APIGatewayApplication.class, args);
	}

}
