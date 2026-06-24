package com.example.tporest.Repository;

import com.example.tporest.DTOs.GetSocksDto;
import com.example.tporest.Entities.Material;
import com.example.tporest.Entities.Socks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SocksRepository extends JpaRepository<Socks, Long> {
    List<Socks> findByName(String name);


    @Query("SELECT MAX(id) FROM Socks")
     Long findMaxId();
}
