package com.example.simulacroVetereniario.controller;

import com.example.simulacroVetereniario.model.Duenio;
import com.example.simulacroVetereniario.repository.DuenioRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/api/duenio")
public class DuenioController {
    private final DuenioRepository aux;

    public DuenioController(DuenioRepository aux) {
        this.aux = aux;
    }

    @GetMapping
    public List<Duenio> getAllduenio(){
        return aux.findAll();
    }


}
