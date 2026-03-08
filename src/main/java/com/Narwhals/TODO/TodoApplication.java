package com.Narwhals.TODO;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class TodoApplication {


	/**
	 * A simple endpoint to test if the application is running.
	 * @return
	 */
	@GetMapping("/")
	public static String HelloWorld() {
		return "Hello World";
		
	}
	

	/**
	 * The main method to run the Spring Boot application.
	 * @param args
	 */
	public static void main(String[] args) {
		SpringApplication.run(TodoApplication.class, args);
	}

}
