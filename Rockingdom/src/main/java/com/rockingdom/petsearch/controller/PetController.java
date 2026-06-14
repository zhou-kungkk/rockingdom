package com.rockingdom.petsearch.controller;

import com.rockingdom.petsearch.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PetController {

    @Autowired
    private PetService petService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/search")
    public String search(@RequestParam Double height,
                         @RequestParam Double weight,
                         Model model) {
        var pets = petService.searchPets(height, weight);
        model.addAttribute("pets", pets);
        return "result";
    }
}