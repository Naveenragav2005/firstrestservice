package com.example;

import org.apache.log4j.BasicConfigurator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstrestserviceApplication {
	
	{
		BasicConfigurator.configure();
	}

	public static void main(String[] args) {
		SpringApplication.run(FirstrestserviceApplication.class, args);
	}
}
