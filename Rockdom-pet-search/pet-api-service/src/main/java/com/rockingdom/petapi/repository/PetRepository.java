package com.rockingdom.petapi.repository;

import com.rockingdom.petapi.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {

    @Query(value = "SELECT * FROM pet WHERE :height BETWEEN height_min AND height_max AND :weight BETWEEN weight_min AND weight_max", nativeQuery = true)
    List<Pet> findByHeightAndWeightRange(@Param("height") Double height, @Param("weight") Double weight);
}