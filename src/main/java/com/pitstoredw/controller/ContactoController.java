package com.pitstoredw.controller;

import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactoController {
    @GetMapping("/contacto")
    public String contacto(Model model) {
        model.addAttribute("contacto", new ContactoForm());
        return "contacto";
    }

    @PostMapping("/contacto")
    public String enviar(@ModelAttribute("contacto") ContactoForm form, Model model) {
        model.addAttribute("ok", true);
        return "contacto";
    }

    @Data
    public static class ContactoForm {
        private String nombre;
        private String correo;
        private String mensaje;
    }
}
