package br.com.etecia.epictask.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class ConfeitariaController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("titulo", "Bem-vindo à Confeitaria Doce Sabor");

        List<String> produtos = Arrays.asList("Bolo de Chocolate", "Torta de Morango", "Cupcake de Baunilha", "Pão de Mel");
        model.addAttribute("produtos", produtos);

        return "index"; // conecta com index.html
    }

    @GetMapping("/produtos")
    public String produtos(Model model) {
        model.addAttribute("titulo", "Nossos Produtos");
        
        List<String> produtos = Arrays.asList("Bolo Red Velvet", "Cheesecake", "Brownie", "Brigadeiro Gourmet");
        model.addAttribute("produtos", produtos);

        return "tasks"; // conecta com tasks.html (você pode renomear para produtos.html depois)
    }
}
