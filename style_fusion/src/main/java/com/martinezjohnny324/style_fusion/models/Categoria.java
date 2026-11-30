package com.martinezjohnny324.style_fusion.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Categoria {
@Id 
@GeneratedValue(strategy = GenerationType.IDENTITY)                               
private Long id;

@Column(nullable = false)
private String nombre;

@Column(nullable = false)
private String descripcion;

@OneToMany (mappedBy = "categoria")
private List<Infraestructura> servicios;

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public String getDescripcion() {
    return descripcion;
}

public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
}

public List<Infraestructura> getServicios() {
    return servicios;
}

public void setServicios(List<Infraestructura> servicios) {
    this.servicios = servicios;
}




}
