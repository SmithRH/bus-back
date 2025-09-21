package com.example.apiBus.service;

import com.example.apiBus.model.Bus;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface BusService {
    Page<Bus> obtenerBuses(Pageable pageable);
    Optional<Bus> obtenerBusPorId(Long id);
}
