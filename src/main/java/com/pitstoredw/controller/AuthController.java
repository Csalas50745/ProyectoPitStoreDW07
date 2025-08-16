package com.pitstoredw.controller;

import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("usuario", new RegistroForm());
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(@ModelAttribute("usuario") RegistroForm form, Model model) {
        model.addAttribute("ok", true);
        return "registro";
    }

    @Data
    public static class RegistroForm {
        private String nombre;
        private String apellidos;
        private String correo;
        private String username;
        private String password;
    }
}
