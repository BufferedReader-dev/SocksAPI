package com.example.tporest.DTOs;

public class GetSocksDto {

    private Long id;
    private String name;
    private String material;
    private String sex;
    private String size;


    public GetSocksDto(Long id, String name, String material, String size, String sex) {
        this.id = id;
        this.name = name;
        this.material = material;
        this.sex = sex;
        this.size = size;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }
}
