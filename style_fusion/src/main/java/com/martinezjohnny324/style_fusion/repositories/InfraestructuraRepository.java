package com.martinezjohnny324.style_fusion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.martinezjohnny324.style_fusion.models.Infraestructura;
import com.martinezjohnny324.style_fusion.models.dto.ReporteInfraestructuraDto;
import java.util.List;
import java.util.Optional;



public interface InfraestructuraRepository extends JpaRepository<Infraestructura, Long>{
                    Optional<Infraestructura>findByNombreServicios(String nombreServicios);
                    


    @Query(""" 
    
            SELECT new com.martinezjohnny324.style_fusion.models.dto.ReporteInfraestructuraDto(
            cat.nombre,
            COUNT(i.id),
            COUNT(DISTINCT cat.id),
            COALESCE (i.moneda,'SIN_MONEDA'),
            (COALESCE(SUM(i.costoMensual), 0)),
            (COALESCE(SUM(i.costoMensual) * 12 , 0))
            
            )
            FROM Categoria cat
            LEFT JOIN cat.servicios i
            Group By cat.id, cat.nombre, i.moneda
            ORDER BY COUNT(i.id) DESC
    """)
    List<ReporteInfraestructuraDto>obtenerCostoYProyeccionesInfraestructura();
    
    

}
