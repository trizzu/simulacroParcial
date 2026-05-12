package com.example.simulacroVetereniario.controller;

import com.example.simulacroVetereniario.model.Duenio;
import com.example.simulacroVetereniario.model.Mascota;
import com.example.simulacroVetereniario.model.Turno;
import com.example.simulacroVetereniario.repository.DuenioRepository;
import com.example.simulacroVetereniario.repository.MascotaRepository;
import com.example.simulacroVetereniario.repository.TurnoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("api/mascota")
public class MascotaController {
private final MascotaRepository mascotaRepository;
private final TurnoRepository turnoRepository;
private final DuenioRepository duenioRepository;

    public MascotaController(MascotaRepository mascotaRepository, TurnoRepository turnoRepository, DuenioRepository duenioRepository) {
        this.mascotaRepository = mascotaRepository;
        this.turnoRepository = turnoRepository;
        this.duenioRepository = duenioRepository;
    }

    @GetMapping("/{id]")
    public void mostrarMascota(@PathVariable Integer id_mascota){
        Mascota mascota = mascotaRepository.findById(id_mascota).orElse(null);
        List<Turno> aux=turnoRepository.findAll();
        List<Turno>b= aux.stream().filter(a-> a.getMascotas().getId() ==id_mascota).toList();
        Duenio duenio = duenioRepository.findById(mascota.getDuenio().getId()).orElse(null);
        System.out.println(b);
        System.out.println("Nombre dueño: " + duenio.getNombre() + ". Telefono: " + duenio.getTelefono());
    }
}
