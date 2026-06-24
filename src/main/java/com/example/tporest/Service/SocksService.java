package com.example.tporest.Service;

import com.example.tporest.DTOs.CreateSocksDto;
import com.example.tporest.DTOs.GetSocksDto;
import com.example.tporest.Entities.Socks;
import com.example.tporest.Errors.NotFoundException;
import com.example.tporest.Repository.MaterialRepository;
import com.example.tporest.Repository.SexRepository;
import com.example.tporest.Repository.SizeRepository;
import com.example.tporest.Repository.SocksRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocksService {

    private final SocksRepository socksRepo;
    private final SexRepository sexRepo;
    private final MaterialRepository materialRepo;
    private final SizeRepository sizeRepo;


    public SocksService(SocksRepository socksRepo, SexRepository sexRepo, MaterialRepository materialRepo, SizeRepository sizeRepo) {
        this.socksRepo = socksRepo;
        this.sexRepo = sexRepo;
        this.materialRepo = materialRepo;
        this.sizeRepo = sizeRepo;
    }

    public List<GetSocksDto> getSocks(){
        return socksRepo.findAll().stream().map(el -> new GetSocksDto(el.getId(),
                el.getName(), materialRepo.findById(el.getMaterialId()).get().getName(),
                sizeRepo.findById(el.getSizeId()).get().getName(),
                sexRepo.findById(el.getSexId()).get().getName())).collect(Collectors.toList());
    }

    public void createSocks(CreateSocksDto dto) throws NotFoundException {

       var material = materialRepo.findByName(dto.getMaterialName());

       if(material == null) throw new NotFoundException("The material with name " + dto.getMaterialName() + " was not found");

        var sex = sexRepo.findByName(dto.getSexName());
        if(sex == null){
            throw new NotFoundException("The sex with name " + dto.getSexName() + " was not found");
        }

        var size = sizeRepo.findByName(dto.getSizeName());

        if(size == null){
            throw new NotFoundException("The size with name " + dto.getSizeName() + " was not found");
        }


        var toAdd = new Socks(dto.getName(), material.getId(), size.getId(), sex.getId());
        var id = socksRepo.findMaxId() + 1L;
        toAdd.setId(id);

        socksRepo.save(toAdd);

    }

    public void updateSocks(CreateSocksDto dto) throws NotFoundException {
        var socks = socksRepo.findByName(dto.getName());

        if(socks.isEmpty()){
            throw new NotFoundException("The socks with the name " + dto.getName() + " do not exist");
        }

        var material = materialRepo.findByName(dto.getMaterialName());

        if(material == null) throw new NotFoundException("The material with name " + dto.getMaterialName() + " was not found");

        var sex = sexRepo.findByName(dto.getSexName());
        if(sex == null){
            throw new NotFoundException("The sex with name " + dto.getSexName() + " was not found");
        }

        var size = sizeRepo.findByName(dto.getSizeName());

        if(size == null){
            throw new NotFoundException("The size with name " + dto.getSizeName() + " was not found");
        }

        for(var socksPair : socks){
            socksPair.setName(dto.getName());
            socksPair.setMaterialId(material.getId());
            socksPair.setSizeId(size.getId());
            socksPair.setSexId(sex.getId());

            socksRepo.save(socksPair);
        }

    }

    public void deleteSocks(Long id) throws NotFoundException {
        socksRepo.findById(id).orElseThrow(() -> new NotFoundException("The socks with id " + id + " were not found"));

        socksRepo.deleteById(id);

    }


}
