package com.example.tporest.DTOs;

public class CreateSocksDto {

    private String name;
    private String materialName;
    private String sizeName;
    private String sexName;

    public CreateSocksDto(String name, String materialName, String sizeName, String sexName) {
        this.name = name;
        this.materialName = materialName;
        this.sizeName = sizeName;
        this.sexName = sexName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getSizeName() {
        return sizeName;
    }

    public void setSizeName(String sizeName) {
        this.sizeName = sizeName;
    }

    public String getSexName() {
        return sexName;
    }

    public void setSexName(String sexName) {
        this.sexName = sexName;
    }
}
