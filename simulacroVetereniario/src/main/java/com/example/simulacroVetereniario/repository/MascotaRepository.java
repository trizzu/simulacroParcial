package com.example.simulacroVetereniario.repository;

import com.example.simulacroVetereniario.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MascotaRepository extends JpaRepository<Mascota, Integer> {
}
