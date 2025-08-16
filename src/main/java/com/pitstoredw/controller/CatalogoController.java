package com.pitstoredw.controller;
import com.pitstoredw.service.ProductoService;
import com.pitstoredw.service.CategoriaService;
import com.pitstoredw.domain.Producto;
import com.pitstoredw.domain.Categoria;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.*;

@Controller
public class CatalogoController {
    private final ProductoService ps;
    private final CategoriaService cs;
    public CatalogoController(ProductoService ps, CategoriaService cs){
        this.ps = ps; this.cs = cs;
    }

    @GetMapping({"/catalogo"})
    public String catalogo(
            @RequestParam(name="q", required=false) String q,
            @RequestParam(name="cat", required=false) Long idCategoria,
            @RequestParam(name="marca", required=false) String marca,
            @RequestParam(name="min", required=false) Double precioMin,
            @RequestParam(name="max", required=false) Double precioMax,
            Model model){

        List<Producto> base = (idCategoria != null) ? ps.listarPorCategoria(idCategoria) : ps.listarActivos();

        // Texto
        if(q != null && !q.isBlank()){
            String qq = q.toLowerCase(Locale.ROOT);
            base.removeIf(p -> {
                String d = p.getDescripcion() != null ? p.getDescripcion().toLowerCase(Locale.ROOT) : "";
                String dt = p.getDetalle() != null ? p.getDetalle().toLowerCase(Locale.ROOT) : "";
                return !(d.contains(qq) || dt.contains(qq));
            });
        }
        // Precio
        if(precioMin != null){
            base.removeIf(p -> p.getPrecio() == null || p.getPrecio() < precioMin);
        }
        if(precioMax != null){
            base.removeIf(p -> p.getPrecio() == null || p.getPrecio() > precioMax);
        }
        // Marca (si tu entidad Producto tiene getMarca() y devuelve String o un objeto con getDescripcion()/getNombre())
        if(marca != null && !marca.isBlank()){
            try {
                // Intenta getMarca(): String
                var m = Producto.class.getMethod("getMarca");
                base.removeIf(p -> {
                    try{
                        Object v = m.invoke(p);
                        if(v == null) return true;
                        if(v instanceof String s) {
                            return !s.equalsIgnoreCase(marca);
                        } else {
                            // Si es objeto, intenta getDescripcion o getNombre
                            try{
                                var md = v.getClass().getMethod("getDescripcion");
                                Object vd = md.invoke(v);
                                return vd == null || !vd.toString().equalsIgnoreCase(marca);
                            }catch(Exception e1){
                                try{
                                    var mn = v.getClass().getMethod("getNombre");
                                    Object vn = mn.invoke(v);
                                    return vn == null || !vn.toString().equalsIgnoreCase(marca);
                                }catch(Exception e2){
                                    return true;
                                }
                            }
                        }
                    }catch(Exception ex){
                        return true;
                    }
                });
            }catch(NoSuchMethodException ignore){
                // La entidad no tiene marca aún: se ignora el filtro
            }catch(Exception ignore){}
        }

        // Construir lista de marcas si existe getMarca()
        Set<String> marcas = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        try{
            var m = Producto.class.getMethod("getMarca");
            for(Producto p : ps.listarActivos()){
                Object v = m.invoke(p);
                if(v == null) continue;
                if(v instanceof String s){
                    if(!s.isBlank()) marcas.add(s);
                } else {
                    try{
                        var md = v.getClass().getMethod("getDescripcion");
                        Object vd = md.invoke(v);
                        if(vd != null && !vd.toString().isBlank()) marcas.add(vd.toString());
                    }catch(Exception e1){
                        try{
                            var mn = v.getClass().getMethod("getNombre");
                            Object vn = mn.invoke(v);
                            if(vn != null && !vn.toString().isBlank()) marcas.add(vn.toString());
                        }catch(Exception e2){}
                    }
                }
            }
        }catch(Exception ignore){ /* si no hay getMarca, marcas queda vacío */ }

        model.addAttribute("productos", base);
        model.addAttribute("categorias", cs.listar());
        model.addAttribute("marcas", marcas);
        model.addAttribute("q", q);
        model.addAttribute("catSeleccionada", idCategoria);
        model.addAttribute("marcaSeleccionada", marca);
        model.addAttribute("precioMin", precioMin);
        model.addAttribute("precioMax", precioMax);

        return "catalogo";
    }
}
