package org.example.BolsaDeEmpleo.controller;

import org.example.BolsaDeEmpleo.logic.Services;
import org.example.BolsaDeEmpleo.logic.oferente.Usuario;
import org.example.BolsaDeEmpleo.logic.empresa.Empresa;
import org.example.BolsaDeEmpleo.logic.oferente.Oferente;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/login")
@SessionAttributes({"usuario"})
public class LoginController {

    @Autowired
    private Services services;

    // ================= MOSTRAR LOGIN =================
    @GetMapping("")
    public String showLogin(Model model,
                            @SessionAttribute(value = "usuario", required = false) Usuario usuario) {

        if (usuario != null) {
            return "redirect:/presentation/";
        }

        model.addAttribute("usuario", new Usuario());
        return "login";
    }

    // ================= PROCESAR LOGIN =================
    @PostMapping("")
    public String login(@ModelAttribute Usuario usuario, Model model) {

        try {
            Usuario u = services.login(usuario.getCorreo(), usuario.getClave());

            model.addAttribute("usuario", u);

            Empresa empresa = services.getEmpresaByUsuarioId(u.getId());
            if (empresa != null) {
                return "redirect:/presentation/empresa/show";
            }

            Oferente oferente = services.getOferenteByUsuarioId(u.getId());
            if (oferente != null) {
                return "redirect:/presentation/oferente/show";
            }

            return "redirect:/presentation/";

        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }

    // ================= LOGOUT =================
    @GetMapping("/logout")
    public String logout(SessionStatus status) {
        status.setComplete();
        return "redirect:/login";
    }
}