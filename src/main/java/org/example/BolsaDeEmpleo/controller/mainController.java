package org.example.BolsaDeEmpleo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.example.BolsaDeEmpleo.logic.Services;
import org.example.BolsaDeEmpleo.logic.empresa.*;
import org.example.BolsaDeEmpleo.logic.oferente.*;

@Controller
public class mainController {

    @Autowired
    private Services services;

    // ============ MOSTRAR VISTAS ============
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("puestos", services.obtenerTodosLosPuestos());
        return "principal/index";
    }

    @GetMapping("/buscar-puestos")
    public String buscarPuestos(Model model) {
        model.addAttribute("puestos", services.obtenerTodosLosPuestos());
        return "BuscaPuestos";
    }

    @GetMapping("/crear-empresa")
    public String mostrarCrearEmpresa(Model model) {
        model.addAttribute("empresa", new Empresa());
        return "crear-empresa";
    }

    @GetMapping("/crear-puesto")
    public String mostrarCrearPuesto(Model model) {
        model.addAttribute("puesto", new Puesto());
        model.addAttribute("empresas", services.obtenerTodasLasEmpresas());
        return "crear-puesto";
    }

    // ============ REGISTRAR DATOS ============
    @PostMapping("/registrar-empresa")
    public String registrarEmpresa(@ModelAttribute Empresa empresa) {
        services.registrarEmpresa(empresa);
        return "redirect:/crear-empresa?success=true";
    }

    @PostMapping("/registrar-puesto")
    public String registrarPuesto(@ModelAttribute Puesto puesto) {
        services.registrarPuesto(puesto);
        return "redirect:/crear-puesto?success=true";
    }

    @PostMapping("/registrar-oferente")
    public String registrarOferente(@ModelAttribute Oferente oferente) {
        services.registrarOferente(oferente);
        return "redirect:/?success=true";
    }
}
