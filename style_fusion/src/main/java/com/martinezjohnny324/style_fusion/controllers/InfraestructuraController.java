package com.martinezjohnny324.style_fusion.controllers;

import com.martinezjohnny324.style_fusion.services.ClienteBarberoService;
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
import org.springframework.web.bind.annotation.RequestBody;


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
    public String InfraHome(){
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

        return "redirect:/infraestructura/infra_home";

    }
    
    


}
