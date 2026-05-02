package com.klef.fsad.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.entity.Hospital;
import com.klef.fsad.service.HospitalService;

@RestController
@RequestMapping("/hospital")
public class Hospitalcontorller {

    @Autowired
    private HospitalService service;

    // Insert
    @PostMapping("/add")
    public Hospital addHospital(@RequestBody Hospital hospital) {
        return service.saveHospital(hospital);
    }

    // View by ID
    @GetMapping("/{id}")
    public Hospital getHospital(@PathVariable Long id) {
        return service.getHospitalById(id);
    }
}
