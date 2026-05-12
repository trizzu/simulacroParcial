package com.example.simulacroVetereniario.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Turno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime fecha_hora;
    private Estado estado;
    @PrePersist
    protected void onCreate(){
        this.estado = Estado.PENDIENTE;
    }
    @OneToOne
    @JoinColumn(name = "id_veterianrio")
    private Veterinario veterinario;
    @OneToOne
    @JoinColumn(name = "id_mascota")
    private Mascota mascotas;

}
