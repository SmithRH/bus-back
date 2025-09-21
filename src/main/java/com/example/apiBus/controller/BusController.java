package com.example.apiBus.controller;


import com.example.apiBus.model.Bus;
import com.example.apiBus.repository.BusRepository;
import com.example.apiBus.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/bus")
public class BusController {

    @Autowired
    private BusService busService;

    @GetMapping
    public Page<Bus> listarBuses(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "5") int size){
        Pageable pageable= PageRequest.of(page,size);
        return busService.obtenerBuses(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bus> obtenerBusPorId(@PathVariable Long id){
        return busService.obtenerBusPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
