package com.example.simulacroVetereniario.repository;

import com.example.simulacroVetereniario.model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeterinarioRepository extends JpaRepository<Veterinario, Integer> {
}
