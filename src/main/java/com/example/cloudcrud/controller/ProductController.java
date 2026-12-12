package com.example.cloudcrud.controller;

import com.example.cloudcrud.model.Product;
import com.example.cloudcrud.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String viewHome(Model model) {
        model.addAttribute("products", repo.findAll());
        model.addAttribute("product", new Product());
        return "index";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {
        repo.save(product);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        Product existing = repo.findById(id).orElseThrow();
        model.addAttribute("product", existing);
        model.addAttribute("products", repo.findAll());
        return "index";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}
