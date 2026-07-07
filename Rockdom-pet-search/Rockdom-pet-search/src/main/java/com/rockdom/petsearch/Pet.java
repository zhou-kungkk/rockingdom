package com.rockdom.petsearch;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // 告诉 Spring 这是一个数据库表对应的类
public class Pet {

    @Id // 主键 ID
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 自增
    private Long id;

    private String name;
    private Double minHeight;
    private Double maxHeight;
    private Double minWeight;
    private Double maxWeight;

    // --- 下面是必须的空方法 (Getter 和 Setter) ---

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