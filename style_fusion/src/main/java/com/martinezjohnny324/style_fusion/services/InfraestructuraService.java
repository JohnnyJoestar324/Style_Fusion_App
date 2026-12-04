package com.martinezjohnny324.style_fusion.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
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

    public BigDecimal costos(List<ReporteInfraestructuraDto>reporteI, String moneda){

        if (reporteI==null || reporteI.isEmpty() || moneda==null) {
            
            return new BigDecimal ("0.00");
        }



        return reporteI.stream()
                        .filter(ri -> ri.getMoneda()!=null && moneda.equalsIgnoreCase(ri.getMoneda().trim()))
                        .map(ri -> ri.getCostoTotal() !=null ? ri.getCostoTotal():
                        BigDecimal.ZERO).reduce(BigDecimal.ZERO, BigDecimal::add);
                    
    }

    public BigDecimal costosAnuales(List<ReporteInfraestructuraDto> reporteAnual, String moneda){
        return  reporteAnual.stream()
                            .filter(r-> r.getMoneda()!=null && moneda.equalsIgnoreCase(r.getMoneda().trim()))
                            .map(r -> r.getTotalProyeccionAnual()!=null ? r.getTotalProyeccionAnual():
                            BigDecimal.ZERO).reduce(BigDecimal.ZERO, BigDecimal::add);
    }


    public Long CantidadCategorias(List<ReporteInfraestructuraDto>reporteCategorias){

        if (reporteCategorias==null||reporteCategorias.isEmpty()) {
            return 0L;
        }

        return reporteCategorias.stream().map(ReporteInfraestructuraDto::getCantidadCategorias)
                                .filter(Objects::nonNull)
                                .mapToLong(Long::longValue)
                                .sum();
    }

    public Long CantidadServicios(List<ReporteInfraestructuraDto>reportecantidad){
        return reportecantidad.stream().map(ReporteInfraestructuraDto::getCantidadServicios)
                                .reduce(0L, Long::sum);
    }


}
