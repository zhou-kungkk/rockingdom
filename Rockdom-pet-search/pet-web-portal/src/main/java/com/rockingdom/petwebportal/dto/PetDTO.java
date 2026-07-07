package com.rockingdom.petwebportal.dto;   // 如果你的包名不同，请改成你自己的

public class PetDTO {
    private Long id;
    private String name;
    private Double heightMin;
    private Double heightMax;
    private Double weightMin;
    private Double weightMax;
    private String attribute;
    private String imageUrl;

    // 无参构造器（必须）
    public PetDTO() {}

    // ---- 以下是 Getter 和 Setter ----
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