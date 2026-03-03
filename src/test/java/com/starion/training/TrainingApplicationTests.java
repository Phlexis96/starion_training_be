package com.starion.training;

import com.starion.training.satellite.Satellite;
import com.starion.training.satellite.SatelliteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.ArrayList;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers
class TrainingApplicationTests {

	@Container
	static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

	@Autowired
	SatelliteRepository satelliteRepository;

	@DynamicPropertySource
	static void configureProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", postgres::getJdbcUrl);
		registry.add("spring.datasource.username", postgres::getUsername);
		registry.add("spring.datasource.password", postgres::getPassword);
	}

	@Test
	void shouldSaveMultipleSatellites() {
		long nToSave = 100;
		var list = new ArrayList<Satellite>();
		for(int i = 0; i < nToSave; i++) {
			var sat = new Satellite();
			sat.setName("Foo");
			sat.setStatus("Zig");
			sat.setType("Bar");
			list.add(sat);
		}

		satelliteRepository.saveAll(list);

		var foundSatellites = satelliteRepository.findAll();

		assertThat(foundSatellites.size()).isEqualTo(nToSave);
	}
}
