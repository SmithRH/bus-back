package com.example.apiBus.service;

import com.example.apiBus.model.Bus;
import com.example.apiBus.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BusServiceImpl implements BusService {

    @Autowired
    private BusRepository busRepository;

    @Override
    public Page<Bus> obtenerBuses(Pageable pageable){

        return busRepository.findAll(pageable);
    }

    @Override
    public  Optional<Bus> obtenerBusPorId(Long id){
        return busRepository.findById(id);
    }
}
