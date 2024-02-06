package app.rentice;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class AppRenticeApplication {
	private static final Logger logger = LoggerFactory.getLogger(AppRenticeApplication.class);
	
	public static void main(String[] args) {
		SpringApplication.run(AppRenticeApplication.class, args);
		logger.info("START UP APPLICATION !");
	}

}