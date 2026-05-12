package com.example.simulacroVetereniario.controller;

import com.example.simulacroVetereniario.TurnoInvalidoException;
import com.example.simulacroVetereniario.model.Estado;
import com.example.simulacroVetereniario.model.Turno;
import com.example.simulacroVetereniario.repository.MascotaRepository;
import com.example.simulacroVetereniario.repository.TurnoRepository;
import com.example.simulacroVetereniario.repository.VeterinarioRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RequestMapping("api/turno")
public class TurnoController {
    private final TurnoRepository turnoRepository;
    private final MascotaRepository mascotaRepository;
    private final VeterinarioRepository veterinarioRepository;

    public TurnoController(TurnoRepository turnoRepository, MascotaRepository mascotaRepository, VeterinarioRepository veterinarioRepository) {
        this.turnoRepository = turnoRepository;
        this.mascotaRepository = mascotaRepository;
        this.veterinarioRepository = veterinarioRepository;
    }

    @PostMapping
    public void updateturno(@RequestBody Turno turno) throws TurnoInvalidoException{
        boolean existeVet = veterinarioRepository.existsById(turno.getVeterinario().getId());
        boolean existeMas = mascotaRepository.existsById(turno.getMascotas().getId());
        if (!existeVet){
            throw new TurnoInvalidoException("El veterinario no existe");
        } else if(!existeMas) {
            throw new TurnoInvalidoException("La mascota no existe");
        }else if(turno.getFecha_hora().isBefore(LocalDateTime.now())){
            throw new TurnoInvalidoException("La fecha es invalida");
        }else {
            turnoRepository.save(turno);
        }
    }

    @PutMapping("/{id}")
    public void finalizarTurno(@PathVariable Integer id){
        Turno t =turnoRepository.findById(id).orElse(null);
        t.setEstado(Estado.REALIZADO);
        turnoRepository.save(t);
    }


}
