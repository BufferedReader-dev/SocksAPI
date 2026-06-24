package com.example.tporest.Repository;

import com.example.tporest.Entities.Material;
import com.example.tporest.Entities.Size;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SizeRepository extends JpaRepository<Size, Long>
{
    boolean existsByName(String name);
    Size findByName(String name);

}
