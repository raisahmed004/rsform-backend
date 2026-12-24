package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

@SpringBootApplication
public class RsformApplication {

	public static void main(String[] args) {
		SpringApplication.run(RsformApplication.class, args);
	}

//	@Bean
//    CommandLineRunner printMailHost(@Value("${spring.mail.host}") String host) {
//        return args -> System.out.println("Mail host being used: " + host);
//    }
//	@Bean
//	public MultipartResolver multipartResolver() {
//	    return new StandardServletMultipartResolver();
//	}
//	
	
}
