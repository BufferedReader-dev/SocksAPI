package com.example.tporest.Repository;

import com.example.tporest.Entities.Material;
import com.example.tporest.Entities.Sex;
import com.example.tporest.Entities.Size;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SexRepository extends JpaRepository<Sex, Long> {
    boolean existsByName(String name);
    Sex findByName(String name);


}
