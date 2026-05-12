package com.example.simulacroVetereniario.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@ToString
public class Mascota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private String especio;
    private String raza;
    private int edad;
    @ManyToOne
    @JoinColumn(name = "id_duenio")
    private Duenio duenio;

}
