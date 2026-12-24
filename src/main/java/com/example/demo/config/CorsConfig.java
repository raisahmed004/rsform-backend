package com.example.demo.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        // 👇 Your Angular app URL
        config.setAllowedOrigins(List.of("http://localhost:4200", "http://myprofile.local:8080"));  

        // 👇 Methods your frontend can use
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // 👇 Allow all headers
        config.setAllowedHeaders(List.of("*"));

        // 👇 Allow credentials if you're using cookies / Authorization header
        config.setAllowCredentials(true);

        // Optional: expose Authorization header
        config.setExposedHeaders(List.of("Authorization"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);  // apply to all routes
        
        

        return source;
    }
}
