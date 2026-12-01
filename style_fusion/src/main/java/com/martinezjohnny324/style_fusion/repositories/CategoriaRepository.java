package com.martinezjohnny324.style_fusion.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.martinezjohnny324.style_fusion.models.Categoria;


public interface CategoriaRepository extends JpaRepository<Categoria,Long> {
    Optional<Categoria>findByNombre(String nombre);
}
