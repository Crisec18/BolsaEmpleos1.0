package org.example.BolsaDeEmpleo.controller;

import jakarta.validation.Valid;
import org.example.BolsaDeEmpleo.logic.Services;
import org.example.BolsaDeEmpleo.logic.empresa.Empresa;
import org.example.BolsaDeEmpleo.logic.empresa.Puesto;
import org.example.BolsaDeEmpleo.logic.oferente.Oferente;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/presentation")
public class mainController {

    @Autowired
    private Services services;

    // ================== HOME ==================
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("puestos", services.obtenerTodosLosPuestos());
        return "principal/index";
    }

    // ================== BUSCAR PUESTOS ==================
    @GetMapping("/buscar-puestos")
    public String buscarPuestos(Model model) {
        model.addAttribute("puestos", services.obtenerTodosLosPuestos());
        return "BuscaPuestos";
    }

    // ================== EMPRESA ==================

    // Mostrar formulario
    @GetMapping("/empresa/show")
    public String mostrarCrearEmpresa(Model model) {
        model.addAttribute("empresa", new Empresa());
        model.addAttribute("editing", false);
        return "crear-empresa";
    }

    // Registrar empresa
    @PostMapping("/empresa/create")
    public String registrarEmpresa(Model model,
                                   @ModelAttribute @Valid Empresa empresa,
                                   BindingResult result) {

        if (result.hasErrors()) {
            model.addAttribute("editing", false);
            return "crear-empresa";
        }

        try {
            services.registrarEmpresa(empresa);
            return "redirect:/presentation/empresa/show?success=true";
        } catch (Exception e) {
            result.addError(new FieldError("empresa", "id", "Error al registrar empresa"));
            model.addAttribute("editing", false);
            return "crear-empresa";
        }
    }

    // ================== PUESTO ==================

    // Mostrar formulario
    @GetMapping("/puesto/show")
    public String mostrarCrearPuesto(Model model) {
        model.addAttribute("puesto", new Puesto());
        model.addAttribute("empresas", services.obtenerTodasLasEmpresas());
        model.addAttribute("editing", false);
        return "crear-puesto";
    }

    // Registrar puesto
    @PostMapping("/puesto/create")
    public String registrarPuesto(Model model,
                                  @ModelAttribute @Valid Puesto puesto,
                                  BindingResult result) {

        if (result.hasErrors()) {
            model.addAttribute("empresas", services.obtenerTodasLasEmpresas());
            model.addAttribute("editing", false);
            return "crear-puesto";
        }

        try {
            services.registrarPuesto(puesto);
            return "redirect:/presentation/puesto/show?success=true";
        } catch (Exception e) {
            result.addError(new FieldError("puesto", "id", "Error al registrar puesto"));
            model.addAttribute("empresas", services.obtenerTodasLasEmpresas());
            model.addAttribute("editing", false);
            return "crear-puesto";
        }
    }

    // ================== OFERENTE ==================

    // Mostrar formulario
    @GetMapping("/oferente/show")
    public String mostrarCrearOferente(Model model) {
        model.addAttribute("oferente", new Oferente());
        model.addAttribute("editing", false);
        return "crear-oferente";
    }

    // Registrar oferente
    @PostMapping("/oferente/create")
    public String registrarOferente(Model model,
                                    @ModelAttribute @Valid Oferente oferente,
                                    BindingResult result) {

        if (result.hasErrors()) {
            model.addAttribute("editing", false);
            return "crear-oferente";
        }

        try {
            services.registrarOferente(oferente);
            return "redirect:/presentation/?success=true";
        } catch (Exception e) {
            result.addError(new FieldError("oferente", "id", "Error al registrar oferente"));
            model.addAttribute("editing", false);
            return "crear-oferente";
        }
    }
}