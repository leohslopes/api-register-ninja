package com.leonardo.apiregisterninja.service;

import com.leonardo.apiregisterninja.entity.Ninja;
import com.leonardo.apiregisterninja.repository.NinjaRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class NinjaService {

    private final NinjaRepository repository;

    public NinjaService(NinjaRepository repository) {
        this.repository = repository;
    }

    public List<Ninja> getAll() {
        return repository.findAll();
    }
}
