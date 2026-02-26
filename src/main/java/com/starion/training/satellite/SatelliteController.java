package com.starion.training.satellite;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/satellites")
@CrossOrigin(origins = "*")
public class SatelliteController {
    private final SatelliteRepository repository;

    public SatelliteController(SatelliteRepository repository) {
       this.repository = repository;
    }

    @GetMapping
    public List<Satellite> getAllSatellites() {
        return repository.findAll();
    }

    @PostMapping
    public Satellite addSatellite(@RequestBody Satellite satellite) {
        return repository.save(satellite);
    }
}
