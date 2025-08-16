package com.pitstoredw.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class CarritoController {
    @GetMapping("/carrito")
    public String carrito(Model model) {
        List<ItemCarrito> items = new ArrayList<>();
        items.add(new ItemCarrito("Producto A", 2, new BigDecimal("14990.00")));
        items.add(new ItemCarrito("Producto B", 1, new BigDecimal("25990.00")));

        BigDecimal total = items.stream()
                .map(i -> i.getPrecio().multiply(BigDecimal.valueOf(i.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "carrito";
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class ItemCarrito {
        private String nombre;
        private int cantidad;
        private BigDecimal precio;
    }
}
