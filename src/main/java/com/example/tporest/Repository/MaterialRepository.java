package com.example.tporest.Repository;

import com.example.tporest.Entities.Material;
import com.example.tporest.Entities.Size;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaterialRepository extends JpaRepository<Material, Long> {


    boolean existsByName(String name);
    Material findByName(String name);
}
