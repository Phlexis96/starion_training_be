package com.starion.training.satellite;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean; // Modern Mockito annotation
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SatelliteController.class)
public class SatelliteControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // @MockitoBean replaces @MockBean in newer Spring Boot versions
    @MockitoBean
    private SatelliteRepository satelliteRepository;

    @Test
    void shouldReturnAllSatellites() throws Exception {
        // Arrange
        Satellite sat = new Satellite();
        sat.setId(1L);
        sat.setName("Hubble");
        sat.setType("Telescope");
        sat.setStatus("Active");

        Mockito.when(satelliteRepository.findAll()).thenReturn(List.of(sat));

        // Act & Assert
        mockMvc.perform(get("/api/satellites"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].name").value("Hubble"));
    }

    @Test
    void shouldCreateNewSatellite() throws Exception {
        // Arrange
        Satellite newSat = new Satellite();
        newSat.setName("James Webb");
        newSat.setType("Telescope");
        newSat.setStatus("Active");

        Satellite savedSat = new Satellite();
        savedSat.setId(2L);
        savedSat.setName("James Webb");
        savedSat.setType("Telescope");
        savedSat.setStatus("Active");

        Mockito.when(satelliteRepository.save(Mockito.any(Satellite.class))).thenReturn(savedSat);

        // Act & Assert
        mockMvc.perform(post("/api/satellites")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newSat)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("James Webb"));
    }
}

