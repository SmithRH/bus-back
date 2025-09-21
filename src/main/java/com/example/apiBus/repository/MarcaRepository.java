package com.example.apiBus.repository;

import com.example.apiBus.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository <Marca, Long> {
}
