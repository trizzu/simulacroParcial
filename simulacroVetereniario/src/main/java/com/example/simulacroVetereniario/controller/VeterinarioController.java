package com.example.simulacroVetereniario.controller;

import com.example.simulacroVetereniario.model.Veterinario;
import com.example.simulacroVetereniario.repository.VeterinarioRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("api/veterinario")
public class VeterinarioController {
    private final VeterinarioRepository aux;

    public VeterinarioController(VeterinarioRepository aux) {
        this.aux = aux;
    }

    @PostMapping
    public void regiterVete(@RequestBody Veterinario veterinario)
    {
        aux.save(veterinario);
    }
}
