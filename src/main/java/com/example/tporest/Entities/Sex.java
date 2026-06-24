package com.example.tporest.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Sex {
    @Id
    private Long id;

    public Sex() {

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

    public Sex(String name) {
        this.name = name;
    }
}
