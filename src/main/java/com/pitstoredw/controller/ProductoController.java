package com.pitstoredw.controller;

import com.pitstoredw.domain.Producto;
import com.pitstoredw.domain.Categoria;
import com.pitstoredw.service.ProductoService;
import com.pitstoredw.service.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService ps;
    private final CategoriaService cs;

    public ProductoController(ProductoService ps, CategoriaService cs) {
        this.ps = ps;
        this.cs = cs;
    }

    @GetMapping
    public String listado(@RequestParam(name="cat", required = false) Long idCategoria, Model model) {
        List<Producto> productos = (idCategoria != null) ? ps.listarPorCategoria(idCategoria) : ps.listarActivos();
        model.addAttribute("productos", productos);
        model.addAttribute("categorias", cs.listar());
        model.addAttribute("catSeleccionada", idCategoria);
        return "productos/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", cs.listar());
        return "productos/nuevo";
    }

    @PostMapping
    public String crear(@ModelAttribute("producto") Producto p,
                        @RequestParam("categoria.idCategoria") Long idCategoria) {
        // asegurar categoria
        cs.buscarPorId(idCategoria).ifPresent(p::setCategoria);
        ps.guardar(p);
        return "redirect:/productos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        Optional<Producto> opt = ps.buscarPorId(id);
        if (opt.isEmpty()) return "redirect:/productos";
        model.addAttribute("producto", opt.get());
        model.addAttribute("categorias", cs.listar());
        return "productos/editar";
    }

    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable("id") Long id,
                             @ModelAttribute("producto") Producto p,
                             @RequestParam("categoria.idCategoria") Long idCategoria) {
        p.setIdProducto(id);
        cs.buscarPorId(idCategoria).ifPresent(p::setCategoria);
        ps.guardar(p);
        return "redirect:/productos";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        ps.eliminar(id);
        return "redirect:/productos";
    }

    @PostMapping("/toggle/{id}")
public String toggleActivo(@PathVariable Long id) {
    ps.buscarPorId(id).ifPresent(p -> {
        boolean current = Boolean.TRUE.equals(p.getActivo());
        p.setActivo(!current);
        ps.guardar(p);
    });
    return "redirect:/productos";
}
}

