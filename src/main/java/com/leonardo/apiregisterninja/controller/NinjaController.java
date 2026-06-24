package com.leonardo.apiregisterninja.controller;

import com.leonardo.apiregisterninja.entity.Ninja;
import com.leonardo.apiregisterninja.service.NinjaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ninjas")
public class NinjaController {
    private final NinjaService service;

    public NinjaController(NinjaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ninja> get() {
        return service.getAll();
    }

}
