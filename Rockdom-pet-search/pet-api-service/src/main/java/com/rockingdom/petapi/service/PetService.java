package com.rockingdom.petapi.service;

import com.rockingdom.petapi.entity.Pet;
import com.rockingdom.petapi.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    public List<Pet> searchPets(Double height, Double weight) {
        return petRepository.findByHeightAndWeightRange(height, weight);
    }
}