package com.freshtrack.freshtrack;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
//@SpringBootApplication
@SpringBootApplication(scanBasePackages = { "com.freshtrack.freshtrack", "com.freshtrack.controller",
		"com.freshtrack.dao","com.freshtrack.entities","com.freshtrack.services" })
public class FreshtrackApplication {

	private static final Logger logger = LoggerFactory.getLogger(FreshtrackApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(FreshtrackApplication.class, args);
		logger.info("Inicio de la aplicacion");
	}

}
