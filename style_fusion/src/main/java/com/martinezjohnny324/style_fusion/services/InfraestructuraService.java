package com.martinezjohnny324.style_fusion.services;

import org.springframework.stereotype.Service;

import com.martinezjohnny324.style_fusion.repositories.InfraestructuraRepository;

@Service 
public class InfraestructuraService {

    private InfraestructuraRepository infraRepo;

    public InfraestructuraService(InfraestructuraRepository infraRepo){
            this.infraRepo = infraRepo;
    }

    



}
