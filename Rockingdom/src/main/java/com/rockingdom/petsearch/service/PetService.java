package com.rockingdom.petsearch.service;

import com.rockingdom.petsearch.entity.Pet;
import com.rockingdom.petsearch.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    public List<Pet> searchPets(Double height, Double weight) {
        // 直接调用新方法，不再需要手动加减误差
        return petRepository.findByHeightAndWeightRange(height, weight);
    }
}