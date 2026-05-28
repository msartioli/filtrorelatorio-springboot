package com.ava.filtrorelatorio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ava.filtrorelatorio.model.FiltroRelatorioModel;
import com.ava.filtrorelatorio.repository.FiltroRelatorioRepository;

@Controller
@RequestMapping("/filtrorelatorio")
public class FiltroRelatorioController {

    @Autowired
    private FiltroRelatorioRepository repository;

    @GetMapping("/cadastrar")
    public String cadastrar(Model model) {
        model.addAttribute("filtroRelatorio", new FiltroRelatorioModel());
        return "filtrorelatorio_forms";
    }

    @PostMapping("/salvar")
    public String salvar(FiltroRelatorioModel filtroRelatorio) {
        repository.save(filtroRelatorio);
        return "redirect:/filtrorelatorio/listar";
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("filtros", repository.findAll());
        return "filtrorelatorio_listar";
    }

    @GetMapping("/lista/{id}")
    public String listarPorId(@PathVariable Integer id, Model model) {
        repository.findById(id).ifPresentOrElse(
            filtro -> model.addAttribute("filtros", List.of(filtro)),
            () -> model.addAttribute("filtros", List.of())
        );

        return "filtrorelatorio_listar";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        FiltroRelatorioModel filtroRelatorio = repository.findById(id).orElse(new FiltroRelatorioModel());
        model.addAttribute("filtroRelatorio", filtroRelatorio);
        return "filtrorelatorio_forms";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        repository.deleteById(id);
        return "redirect:/filtrorelatorio/listar";
    }
}