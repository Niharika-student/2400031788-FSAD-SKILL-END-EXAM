package com.klef.fsad.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.entity.Hospital;
import com.klef.fsad.repository.Repository;

import java.util.Optional;

@Service
public class HospitalService {

    @Autowired
    private Repository repository;

    // Insert record
    public Hospital saveHospital(Hospital hospital) {
        return repository.save(hospital);
    }

    // Get by ID
    public Hospital getHospitalById(Long id) {
        Optional<Hospital> hospital = repository.findById(id);
        return hospital.orElse(null);
    }
}