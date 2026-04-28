package com.financas.controller;

import com.financas.model.Transacao;
import com.financas.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TransacaoController {

    private final TransacaoService service;

    public TransacaoController(TransacaoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("transacoes", service.listarTodas());
        model.addAttribute("totalReceitas", service.totalReceitas());
        model.addAttribute("totalDespesas", service.totalDespesas());
        model.addAttribute("saldo", service.saldo());
        model.addAttribute("taxaPoupanca", service.taxaPoupanca());
        model.addAttribute("gastosPorCategoria", service.gastosPorCategoria());
        return "dashboard";
    }

    @GetMapping("/nova")
    public String novaForm(Model model) {
        model.addAttribute("transacao", new Transacao());
        model.addAttribute("tipos", Transacao.Tipo.values());
        model.addAttribute("categorias", Transacao.Categoria.values());
        return "form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Transacao transacao,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("tipos", Transacao.Tipo.values());
            model.addAttribute("categorias", Transacao.Categoria.values());
            return "form";
        }
        service.salvar(transacao);
        redirect.addFlashAttribute("sucesso", "Transação salva com sucesso!");
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        model.addAttribute("transacao", service.buscar(id));
        model.addAttribute("tipos", Transacao.Tipo.values());
        model.addAttribute("categorias", Transacao.Categoria.values());
        return "form";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id, RedirectAttributes redirect) {
        service.deletar(id);
        redirect.addFlashAttribute("sucesso", "Transação removida.");
        return "redirect:/";
    }

    @GetMapping("/financiamento")
    public String financiamento() {
        return "financiamento";
    }
}
