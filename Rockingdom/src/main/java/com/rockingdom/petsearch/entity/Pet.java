package com.rockingdom.petsearch.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "pet")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "height_min")
    private Double heightMin;

    @Column(name = "height_max")
    private Double heightMax;

    @Column(name = "weight_min")
    private Double weightMin;

    @Column(name = "weight_max")
    private Double weightMax;

    private String attribute;

    @Column(name = "image_url")
    private String imageUrl;

    // 无参构造器（JPA 需要）
    public Pet() {}

    // Getter 和 Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getHeightMin() { return heightMin; }
    public void setHeightMin(Double heightMin) { this.heightMin = heightMin; }

    public Double getHeightMax() { return heightMax; }
    public void setHeightMax(Double heightMax) { this.heightMax = heightMax; }

    public Double getWeightMin() { return weightMin; }
    public void setWeightMin(Double weightMin) { this.weightMin = weightMin; }

    public Double getWeightMax() { return weightMax; }
    public void setWeightMax(Double weightMax) { this.weightMax = weightMax; }

    public String getAttribute() { return attribute; }
    public void setAttribute(String attribute) { this.attribute = attribute; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}