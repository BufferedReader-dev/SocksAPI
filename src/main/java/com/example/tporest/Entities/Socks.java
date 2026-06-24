package com.example.tporest.Entities;

import jakarta.persistence.*;

@Entity
public class Socks {
    @Id
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    @Column(name="name")
    private String name;
    @Column(name="material_id")
    private Long materialId;
    @Column(name="size_id")
    private Long sizeId;
    @Column(name="sex_id")
    private Long sexId;

    public Socks(String name, Long materialId, Long sizeId, Long sexId) {
        this.name = name;
        this.materialId = materialId;
        this.sizeId = sizeId;
        this.sexId = sexId;
    }

    public Socks() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public Long getSizeId() {
        return sizeId;
    }

    public void setSizeId(Long sizeId) {
        this.sizeId = sizeId;
    }

    public Long getSexId() {
        return sexId;
    }

    public void setSexId(Long sexId) {
        this.sexId = sexId;
    }
}
