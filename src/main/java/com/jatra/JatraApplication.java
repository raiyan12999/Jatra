package com.jatra;

import com.jatra.model.Trip;
import com.jatra.repository.TripRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;


@SpringBootApplication
@EnableCaching
public class JatraApplication {

	public static void main(String[] args) {
		SpringApplication.run(JatraApplication.class, args);


	}

	@Bean
	CommandLineRunner seed(TripRepository repo) {
		return args -> {
			if (repo.count() == 0) {
				repo.save(new Trip("Dhaka", "Cox's Bazar", LocalDateTime.now().plusDays(2), 1200, 40));
				repo.save(new Trip("Dhaka", "Sylhet", LocalDateTime.now().plusDays(3), 800, 40));
			}
		};
	}

}
