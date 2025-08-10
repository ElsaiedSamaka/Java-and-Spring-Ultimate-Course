package com.laurentiuspilca.springframeworke16.actuator.endpoints;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.stereotype.Component;

/**
 * Custom Spring Boot Actuator endpoint that provides application-specific
 * monitoring information.
 * This endpoint will be available at /actuator/myendpoint when the application
 * is running.
 */
@Component // Registers this class as a Spring-managed bean
@Endpoint(id = "myendpoint") // Defines a custom actuator endpoint with ID "myendpoint"
public class MyCustomEndpoint {

    /**
     * Read operation that returns a simple status message.
     * This method is called when a GET request is made to /actuator/myendpoint.
     * 
     * @return A simple smiley face string indicating the endpoint is working
     */
    @ReadOperation // Marks this method as a read-only operation (HTTP GET)
    public String test() {
        // Return a simple positive response to indicate the endpoint is functioning
        return ":)";
    }
}
