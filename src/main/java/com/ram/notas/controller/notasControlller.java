package com.ram.notas.controller;

import com.ram.notas.model.Notas;
import com.ram.notas.service.NotasService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/notas")
public class notasControlller {

    private final NotasService notasService;

    public notasControlller(NotasService notasService) {
        this.notasService = notasService;
    }

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("notas", notasService.getAll());
        model.addAttribute("nuevaNota", new Notas());
        return "notas";
    }

    @PostMapping
    public String addNota(@ModelAttribute Notas nota) {
        notasService.addNota(nota);
        return "redirect:/notas";
    }
}