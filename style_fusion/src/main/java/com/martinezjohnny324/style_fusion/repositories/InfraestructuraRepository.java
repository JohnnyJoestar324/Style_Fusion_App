package com.martinezjohnny324.style_fusion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.martinezjohnny324.style_fusion.models.Infraestructura;
import java.util.Optional;



public interface InfraestructuraRepository extends JpaRepository<Infraestructura, Long>{
                    Optional<Infraestructura>findByNombreServicios(String nombreServicios);

}
