package com.rockdom.petsearch;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // 告诉数据库这是一个表
public class Pet {
    @Id // 主键ID
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double minHeight;
    private Double maxHeight;
    private Double minWeight;
    private Double maxWeight;

// 必须有一个无参构造器
    public Pet() {}

    // 全参构造器（方便咱们测试时手动创建数据）
    public Pet(String name, Double minHeight, Double maxHeight, Double minWeight, Double maxWeight) {
        this.name = name;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.minWeight = minWeight;
        this.maxWeight = maxWeight;
}

    // Getter 和 Setter 方法（IDEA 按 Alt+Insert 可以快速生成）
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getMinHeight() { return minHeight; }
    public void setMinHeight(Double minHeight) { this.minHeight = minHeight; }
    public Double getMaxHeight() { return maxHeight; }
    public void setMaxHeight(Double maxHeight) { this.maxHeight = maxHeight; }
    public Double getMinWeight() { return minWeight; }
    public void setMinWeight(Double minWeight) { this.minWeight = minWeight; }
    public Double getMaxWeight() { return maxWeight; }
    public void setMaxWeight(Double maxWeight) { this.maxWeight = maxWeight; }
}