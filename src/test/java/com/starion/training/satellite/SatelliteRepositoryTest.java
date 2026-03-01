package com.starion.training.satellite;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class SatelliteRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private SatelliteRepository satelliteRepository;

    @Test
    void shouldSaveAndFindSatellite() {
        // Arrange
        Satellite sat = new Satellite();
        sat.setName("Voyager 1");
        sat.setType("Probe");
        sat.setStatus("Interstellar");

        // Act
        Satellite saved = satelliteRepository.save(sat);
        List<Satellite> allSatellites = satelliteRepository.findAll();

        // Assert
        assertThat(saved.getId()).isNotNull();
        assertThat(allSatellites).hasSize(1);
        assertThat(allSatellites.get(0).getName()).isEqualTo("Voyager 1");
    }
}