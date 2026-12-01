package com.martinezjohnny324.style_fusion.models.dto;

import java.util.List;

public class CategoriaDto {

private Long id;
private String nombre;
private String descripcion;
private List<InfraestructuraDto>ifDto;


public CategoriaDto() {
}



public Long getId() {
    return id;
}


public void setId(Long id) {
    this.id = id;
}


public String getDescripcion() {
    return descripcion;
}


public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
}


public String getNombre() {
    return nombre;
}



public void setNombre(String nombre) {
    this.nombre = nombre;
}



public List<InfraestructuraDto> getIfDto() {
    return ifDto;
}



public void setIfDto(List<InfraestructuraDto> ifDto) {
    this.ifDto = ifDto;
}




}
