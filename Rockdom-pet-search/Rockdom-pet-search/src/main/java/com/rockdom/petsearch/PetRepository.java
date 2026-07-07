package com.rockdom.petsearch;

import org.springframework.data.jpa.repository.JpaRepository;

// 第一个泛型填实体类名(Pet)，第二个填主键类型(Long)
public interface PetRepository extends JpaRepository<Pet, Long> {
    // 里面不用写任何代码，Spring 会自动帮我们实现增删改查
}