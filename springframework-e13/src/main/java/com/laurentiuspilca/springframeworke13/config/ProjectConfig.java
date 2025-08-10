package com.laurentiuspilca.springframeworke13.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

// Spring Security configuration class that extends WebSecurityConfigurerAdapter
// This class configures authentication and authorization for the application
@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    /*
     * Core Spring Security Components:
     * - UserDetails: Represents user information (username, password, authorities)
     * - UserDetailsService: Interface for loading user data from data source
     * - UserDetailsManager: Extension of UserDetailsService with CRUD operations
     * - PasswordEncoder: Interface for encoding passwords securely
     */

    // Bean definition for password encoder
    // NoOpPasswordEncoder is used for development/testing - passwords are stored in
    // plain text
    // WARNING: Never use NoOpPasswordEncoder in production! Use
    // BCryptPasswordEncoder instead
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    /**
     * Configures the UserDetailsService bean for authentication
     * This bean is responsible for loading user-specific data during authentication
     * 
     * InMemoryUserDetailsManager: Simple implementation that stores user details in
     * memory
     * - Suitable for development/testing environments
     * - Users are lost when application restarts
     * - In production, use JdbcUserDetailsManager or custom implementation with
     * database
     */
    @Bean
    public UserDetailsService userDetailsService() {
        // Create an in-memory user details manager
        var manager = new InMemoryUserDetailsManager();

        // Create first user: "bill" with ADMIN role and "write" authority
        // User.withUsername() - Builder pattern for creating UserDetails objects
        // .password() - Sets the user's password (should be encoded in production)
        // .roles() - Assigns roles (automatically prefixed with "ROLE_")
        // .authorities() - Grants specific authorities/permissions
        UserDetails u1 = User.withUsername("bill")
                .password("12345") // Plain text password (encoded by PasswordEncoder)
                .roles("ADMIN") // Role-based access control
                .authorities("write") // Fine-grained permission
                .build();

        // Create second user: "john" with MANAGER role and "read" authority
        UserDetails u2 = User.withUsername("john")
                .password("12345")
                .roles("MANAGER")
                .authorities("read") // Read-only permission
                .build();

        // Add users to the in-memory manager
        manager.createUser(u1);
        manager.createUser(u2);

        return manager;
    }

    /**
     * Configures HTTP security settings including authentication and authorization
     * This method overrides the default Spring Security configuration
     * 
     * @param http HttpSecurity object to configure security settings
     * @throws Exception if configuration fails
     */
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        // Enable HTTP Basic Authentication
        // This means users must provide username/password in HTTP headers
        // Format: Authorization: Basic base64(username:password)
        http.httpBasic();

        // Configure authorization rules for different endpoints
        http.authorizeRequests()
                // For GET requests to "/hello" endpoint:
                // - Only users with 'write' authority can access
                // - hasAuthority() checks for specific permission/authority
                // - This is more fine-grained than role-based access
                .antMatchers(HttpMethod.GET, "/hello")
                .access("hasAuthority('write')")
                // All other requests are permitted without authentication
                // In production, you'd typically have more restrictive rules
                .anyRequest().permitAll();
    }
}
