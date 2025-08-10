package com.laurentiuspilca.springboot101;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication is a convenience annotation that combines:
// - @Configuration: Tags the class as a source of bean definitions
// - @EnableAutoConfiguration: Tells Spring Boot to start adding beans based on classpath settings
// - @ComponentScan: Tells Spring to look for other components, configurations, and services
@SpringBootApplication
public class Springboot101Application {

	// Main method - entry point of the Spring Boot application
	// SpringApplication.run() bootstraps the application, starting the Spring
	// context
	public static void main(String[] args) {
		// This method starts the embedded server (Tomcat by default) and initializes
		// the Spring context
		SpringApplication.run(Springboot101Application.class, args);
	}

}
