package com.lulu.spring_boot_thymeleaf.controller;

import com.lulu.spring_boot_thymeleaf.model.Product;
import com.lulu.spring_boot_thymeleaf.model.ProductType;
import com.lulu.spring_boot_thymeleaf.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository repository;

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("products", repository.findAll());
        return "index";
    }

    @GetMapping("/product/new")
    public String newProduct(Model model){
        model.addAttribute("product", new Product());
        model.addAttribute("types", ProductType.values());
        return "newProduct";
    }

    @PostMapping("/product")
    public String saveProduct(@Valid @ModelAttribute("product") Product product, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            model.addAttribute("types", ProductType.values());
            return "newProduct";
        }

        repository.save(product);
        return "redirect:/";

    }

    @GetMapping("/product/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        Product product = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
        model.addAttribute("product", product);
        model.addAttribute("types", ProductType.values());
        return "newProduct";
    }

    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Long id){
        repository.deleteById(id);
        return "redirect:/";
    }

}