package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.repository.LanchesRepository;
import org.springframework.stereotype.Service;

@Service
public class LanchesService {

    private final LanchesRepository lanchesRepository;

    public LanchesService(LanchesRepository lanchesRepository) {
        this.lanchesRepository = lanchesRepository;
    }
}