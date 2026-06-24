package com.example.tporest.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Material {
    @Id
    private Long id;

    public Material() {

    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Material(String name) {
        this.name = name;
    }
}
