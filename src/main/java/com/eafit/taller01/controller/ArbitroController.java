package com.eafit.taller01.controller;

import com.eafit.taller01.model.Arbitro;
import com.eafit.taller01.service.ArbitroService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/arbitro")
public class ArbitroController {

    private final ArbitroService service;

    public ArbitroController(ArbitroService service) {
        this.service = service;
    }

    // Actividad 1
    @GetMapping
    public String index() {
        return "/arbitro/index";
    }

    // Actividad 2
    @GetMapping("/nuevo")
    public String formCrear(Model model) {
        model.addAttribute("arbitro", new Arbitro());
        return "/arbitro/crear";
    }

    // Actividad 3
    @PostMapping
    public String crear(@Valid @ModelAttribute("arbitro") Arbitro arbitro,
                        BindingResult br,
                        Model model) {
        if (br.hasErrors()) {
            return "/arbitro/crear";
        }
        service.crear(arbitro);
        model.addAttribute("msg", "Elemento creado de manera satisfactoria");
        model.addAttribute("id", arbitro.getId());
        return "/arbitro/creado";
    }

    // Actividad 4
    @GetMapping("/lista")
    public String lista(Model model) {
        model.addAttribute("items", service.listar());
        return "/arbitro/lista";
    }

    // Actividad 5
    @GetMapping("/{id}")
    public String ver(@PathVariable Long id, Model model) {
        model.addAttribute("item", service.ver(id));
        return "/arbitro/ver";
    }

    // Actividad 6
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        service.borrar(id);
        return "redirect:/arbitro/lista";
    }
}
