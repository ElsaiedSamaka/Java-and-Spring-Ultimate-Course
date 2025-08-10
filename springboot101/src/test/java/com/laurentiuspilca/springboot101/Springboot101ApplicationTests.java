package com.laurentiuspilca.springboot101;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

// @RunWith tells JUnit to use SpringRunner to run the tests
// SpringRunner integrates Spring TestContext Framework with JUnit 4
@RunWith(SpringRunner.class)
// @SpringBootTest creates an ApplicationContext for testing
// It loads the full application context, making it an integration test
// By default, it doesn't start the embedded server (webEnvironment = MOCK)
@SpringBootTest
public class Springboot101ApplicationTests {

	// This is a basic smoke test that ensures the application context loads
	// successfully
	// If there are any configuration issues, this test will fail during context
	// loading
	@Test
	public void contextLoads() {
		// Empty test method - the real test is that the Spring context loads without
		// errors
		// If @SpringBootTest can create the application context, the test passes
	}

}
