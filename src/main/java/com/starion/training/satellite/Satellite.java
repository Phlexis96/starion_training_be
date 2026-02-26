package com.starion.training.satellite;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "satellites")
public class Satellite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;
    private String status;
}
