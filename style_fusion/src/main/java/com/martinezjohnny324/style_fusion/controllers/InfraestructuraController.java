package com.martinezjohnny324.style_fusion.controllers;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import com.martinezjohnny324.style_fusion.models.dto.InfraestructuraDto;
import com.martinezjohnny324.style_fusion.models.dto.ReporteInfraestructuraDto;
import com.martinezjohnny324.style_fusion.services.CategoriaService;
import com.martinezjohnny324.style_fusion.services.InfraestructuraService;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
@RequestMapping("/infraestructura") 
public class InfraestructuraController {

    
    private final InfraestructuraService infraestructuraService;
    private CategoriaService categoriaService;

    InfraestructuraController(CategoriaService categoriaService, InfraestructuraService infraestructuraService) {
        this.categoriaService = categoriaService;
        this.infraestructuraService = infraestructuraService;
    }
    
    @GetMapping("")
    public String InfraHome(Model model){

        List<InfraestructuraDto>ifDto=infraestructuraService.ListarServicios();
        List<ReporteInfraestructuraDto>reporteI=infraestructuraService.proyeccionesInfraestructuras();

        model.addAttribute("Lista_Categorias", categoriaService.listaCategorias());
        model.addAttribute("CostosYProyecciones", reporteI);
        model.addAttribute("CantidadServicios", infraestructuraService.CantidadServicios(reporteI));
        model.addAttribute("CantidadCategorias", infraestructuraService.CantidadCategorias(reporteI));
        model.addAttribute("CostoTotalMensualNIO", infraestructuraService.costos(reporteI,"NIO"));
        model.addAttribute("CostoTotalMensualUSD", infraestructuraService.costos(reporteI,"USD" ));
        model.addAttribute("CostoTotalAnualNIO", infraestructuraService.costosAnuales(reporteI,"NIO" ));
        model.addAttribute("CostoTotalAnualUSD", infraestructuraService.costosAnuales(reporteI,"USD" ));
        model.addAttribute("Lista_Servicios", ifDto);

        System.out.println("El tamaño de reporteI es de : " + reporteI.size() + " | CantidadCategorias " + infraestructuraService.CantidadCategorias(reporteI));

        return "infraestructura/infra_home";
    }

    @GetMapping("/nuevo_servicio")
    public String nuevoServicio(Model model){
        model.addAttribute("servicio", new InfraestructuraDto());
        model.addAttribute("categoria", categoriaService.listaCategorias());

        return "infraestructura/nuevo_servicio";

    }

    @PostMapping("/guardar")
    public String guardarServicio(@ModelAttribute ("servicio") InfraestructuraDto infDto) {
        
        infraestructuraService.guardarServicio(infDto);

        return "redirect:/infraestructura";

    }
    
    @GetMapping("/editar_servicio/{id}")
    public String editarServicioPorId(@PathVariable ("id") Long id, Model model) {
        InfraestructuraDto iDto = infraestructuraService.ObtenerInfraestrucutraPorId(id);

        if (iDto == null) {
            throw new RuntimeException("No se encontro el id: " + id);
        }

        model.addAttribute("servicio", iDto);
        model.addAttribute("categoria", categoriaService.listaCategorias());

        return "infraestructura/editar_servicio";
    }

    @PostMapping("/editar_servicio")
    public String guardarEdicion(@ModelAttribute ("servicio") InfraestructuraDto iDto) {
        
        if(iDto.getId()==null){
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        
        InfraestructuraDto servicioExistente = infraestructuraService.ObtenerInfraestrucutraPorId(iDto.getId());
            if (servicioExistente == null) {
            throw new RuntimeException("EL servicio no encontrado con ID: " + iDto.getId());
                
            }

            servicioExistente.setId(iDto.getId());
            servicioExistente.setPlan(iDto.getPlan());
            servicioExistente.setCostoMensual(iDto.getCostoMensual());
            servicioExistente.setNotas(iDto.getNotas());

            if (iDto.getId_categoria() != null) {
            servicioExistente.setId_categoria(iDto.getId_categoria()); 
        }

            infraestructuraService.guardarServicio(servicioExistente);
        
        return "redirect:/infraestructura";
    }

    @PostMapping("/eliminar_servicio/{id}")
    public String EliminarServicio(@PathVariable ("id") Long id) {
        infraestructuraService.eliminarServicio(id);
        
        return "redirect:/infraestructura";
    }
    
    @PostMapping("/eliminar_categoria/{id}")
    public String eliminarCategoria(@PathVariable("id") Long id){
        categoriaService.EliminarCategoria(id);

        return "redirect:/infraestructura";
    }
    


}
