package com.martinezjohnny324.style_fusion.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.martinezjohnny324.style_fusion.models.Infraestructura;
import com.martinezjohnny324.style_fusion.models.dto.InfraestructuraDto;
import com.martinezjohnny324.style_fusion.models.mapper.Mapper;
import com.martinezjohnny324.style_fusion.repositories.InfraestructuraRepository;

@Service 
public class InfraestructuraService {

    private InfraestructuraRepository infraRepo;

    public InfraestructuraService(InfraestructuraRepository infraRepo){
            this.infraRepo = infraRepo;
            
    }

    public InfraestructuraDto guardarServicio(InfraestructuraDto iDto){
        Mapper mp = new Mapper();
        Infraestructura i = mp.DtoToEntity(iDto);
        Infraestructura inf_save = infraRepo.save(i);
        return mp.EntityToDto(inf_save);
        
    }

    public List<InfraestructuraDto>ListarServicios(){
        Mapper mp = new Mapper();
        List<Infraestructura> lInfra= infraRepo.findAll();

        return lInfra.stream().map(iDto -> mp.EntityToDto(iDto)).collect(Collectors.toList());
    }





}
