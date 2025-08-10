package com.laurentiuspilca.springboot101.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

// @RestController combines @Controller and @ResponseBody
// It tells Spring that this class handles HTTP requests and returns data directly (not view names)
// @RestController = @Controller + @ResponseBody on every method
@RestController
public class HelloController {

    // @RequestMapping maps HTTP requests to handler methods
    // By default, it accepts all HTTP methods (GET, POST, PUT, DELETE, etc.)
    // The "/hello" path means this method responds to http://localhost:9090/hello
    @RequestMapping("/hello") // GET, POST, PUT, DELETE, etc.
    public String hello() {
        // This method returns a plain string response
        // Since we're using @RestController, Spring automatically converts this to HTTP
        // response body
        // Content-Type will be "text/plain" by default
        return "Hello";
    }
}
