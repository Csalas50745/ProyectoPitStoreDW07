package com.pitstoredw.controller;

import com.pitstoredw.domain.Categoria;
import com.pitstoredw.service.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService cs;

    public CategoriaController(CategoriaService cs) {
        this.cs = cs;
    }

    @GetMapping
    public String listado(Model model) {
        model.addAttribute("categorias", cs.listar());
        return "categorias/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categorias/nuevo";
    }

    @PostMapping
    public String crear(@RequestParam String descripcion,
                        @RequestParam(required = false) String imagen,
                        @RequestParam(defaultValue = "true") boolean activo) {
        Categoria c = new Categoria();
        c.setDescripcion(descripcion);
        c.setImagen(imagen);
        c.setActivo(activo);
        cs.guardar(c);
        return "redirect:/categorias";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        cs.eliminar(id);
        return "redirect:/categorias";
    }
}
