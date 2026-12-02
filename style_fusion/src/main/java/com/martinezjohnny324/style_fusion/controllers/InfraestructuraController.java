package com.martinezjohnny324.style_fusion.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import com.martinezjohnny324.style_fusion.models.dto.CategoriaDto;
import com.martinezjohnny324.style_fusion.models.dto.InfraestructuraDto;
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

        model.addAttribute("Lista_Categorias", categoriaService.listaCategorias());
        model.addAttribute("Lista_Servicios", ifDto);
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
    
    


}
