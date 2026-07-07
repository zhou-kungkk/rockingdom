package com.rockingdom.petapi.controller;

import com.rockingdom.petapi.entity.Pet;
import com.rockingdom.petapi.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetApiController {

    @Autowired
    private PetService petService;

    @GetMapping
    public List<Pet> searchPets(@RequestParam Double height,
                                @RequestParam Double weight) {
        return petService.searchPets(height, weight);
    }
}