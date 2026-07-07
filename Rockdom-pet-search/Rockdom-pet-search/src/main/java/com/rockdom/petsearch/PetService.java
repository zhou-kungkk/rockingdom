package com.rockdom.petsearch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service // 标记为业务层
public class PetService {

    @Autowired
    private PetRepository petRepository;

    public List<Pet> searchPets(Double height, Double weight) {
        // 1. 查出所有宠物
        List<Pet> allPets = petRepository.findAll();

        // 2. 筛选：用户输入的身高体重必须落在宠物的区间内
        return allPets.stream().filter(pet ->
                height >= pet.getMinHeight() && height <= pet.getMaxHeight() &&
                        weight >= pet.getMinWeight() && weight <= pet.getMaxWeight()
        ).collect(Collectors.toList());
    }
}