package com.example.b4.b4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.b4.b4")

public class B4Application {

	public static void main(String[] args) {
		SpringApplication.run(B4Application.class, args);
	}

}
