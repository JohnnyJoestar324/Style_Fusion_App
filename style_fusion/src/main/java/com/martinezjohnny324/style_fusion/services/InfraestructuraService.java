package com.martinezjohnny324.style_fusion.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.martinezjohnny324.style_fusion.models.Infraestructura;
import com.martinezjohnny324.style_fusion.models.dto.InfraestructuraDto;
import com.martinezjohnny324.style_fusion.models.dto.ReporteInfraestructuraDto;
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

    public InfraestructuraDto ObtenerInfraestrucutraPorId( Long id){
            Mapper mp = new Mapper();
            Infraestructura i = infraRepo.findById(id).orElse(null);
           InfraestructuraDto iDto = mp.EntityToDto(i);
           
           return iDto;
           
    }

    public void  eliminarServicio(Long id){
        if (!infraRepo.existsById(id)) {
            throw new RuntimeException("Servicio no encontrado con ID: " + id);
        }
        infraRepo.deleteById(id);
    }


    public List<ReporteInfraestructuraDto>proyeccionesInfraestructuras(){
        return infraRepo.obtenerCostoYProyeccionesInfraestructura();
    }

    public BigDecimal costos(List<ReporteInfraestructuraDto>reporteI){
        return reporteI.stream().map(ReporteInfraestructuraDto::getCostoTotal)
                        .reduce(BigDecimal.ZERO,BigDecimal::add);
    }

    public BigDecimal costosAnuales(List<ReporteInfraestructuraDto> reporteAnual){
        return  reporteAnual.stream().map(ReporteInfraestructuraDto::getTotalProyeccionAnual)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


    public Long CantidadCategorias(List<ReporteInfraestructuraDto>reporteCategorias){
        return reporteCategorias.stream().map(ReporteInfraestructuraDto::getCantidadCategorias)
                                .reduce(0L, Long::sum);
    }

    public Long CantidadServicios(List<ReporteInfraestructuraDto>reportecantidad){
        return reportecantidad.stream().map(ReporteInfraestructuraDto::getCantidadServicios)
                                .reduce(0L, Long::sum);
    }

}
