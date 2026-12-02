package com.martinezjohnny324.style_fusion.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.martinezjohnny324.style_fusion.models.dto.CategoriaDto;
import com.martinezjohnny324.style_fusion.services.CategoriaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;






@Controller
@RequestMapping ("/infraestructura")
public class CategoriaController {

    private CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService){
        this.categoriaService=categoriaService;
    }

    @GetMapping("/nueva_categoria")
    public String NuevaCategoria(Model model) {
        model.addAttribute("categoria", new CategoriaDto());
        return "categoria/nueva_categoria";
    }
    
    @PostMapping("/guardar_categoria")
    public String guardarCategoria(@ModelAttribute ("categoria") CategoriaDto catDto) {
        categoriaService.guardarCategoria(catDto);
        
        return "redirect:/infraestructura";
    }

    @GetMapping("/categorias_disponibles")
    public String listaCategorias(Model model) {
        List<CategoriaDto> caDto = categoriaService.listaCategorias();
        model.addAttribute("Lista_Categorias", caDto);
        return "categoria/categorias_disponibles";
    }

    
}
      