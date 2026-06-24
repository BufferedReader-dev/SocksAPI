package com.example.tporest.Controllers;

import com.example.tporest.DTOs.CreateSocksDto;
import com.example.tporest.DTOs.GetSocksDto;
import com.example.tporest.Errors.NotFoundException;
import com.example.tporest.Service.SocksService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SocksController {

    private final SocksService service;

    public SocksController(SocksService service) {
        this.service = service;
    }

    @GetMapping("/socks")
    public List<GetSocksDto> getSocks(){
        return service.getSocks();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addSocks(@RequestBody CreateSocksDto dto){
        try {
            service.createSocks(dto);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateSocks(@RequestBody CreateSocksDto dto){
        try {
            service.updateSocks(dto);
            return ResponseEntity.noContent().build();
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSocks(@PathVariable Long id){
        try {
            service.deleteSocks(id);
            return ResponseEntity.noContent().build();
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}

