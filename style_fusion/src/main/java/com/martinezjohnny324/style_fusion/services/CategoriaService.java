package com.martinezjohnny324.style_fusion.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.martinezjohnny324.style_fusion.models.Categoria;
import com.martinezjohnny324.style_fusion.models.dto.CategoriaDto;
import com.martinezjohnny324.style_fusion.models.mapper.Mapper;
import com.martinezjohnny324.style_fusion.repositories.CategoriaRepository;

@Service 
public class CategoriaService {
 
    private  CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository){
        this.categoriaRepository = categoriaRepository;
    }



    public CategoriaDto guardarCategoria(CategoriaDto caDto){
        Mapper mp = new Mapper();
        Categoria c = mp.DtoToEntity(caDto);
        Categoria c_save = categoriaRepository.save(c);

        return mp.EntityToDto(c_save);
    }


    public List<CategoriaDto> listaCategorias(){
        Mapper mp = new Mapper();
        List<Categoria> c = categoriaRepository.findAll();
        return c.stream().map(cDto -> mp.EntityToDto(cDto)).collect(Collectors.toList());
    }

    public void EliminarCategoria(Long id){

        if(!categoriaRepository.existsById(id)){
            throw new RuntimeException("Categoria no econtrada con ID: " + id);
        }

        categoriaRepository.deleteById(id);


    }

}
