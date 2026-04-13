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
    // here, to work with thymeleaf of template engine, the return value should only be String and need the Interface of Model
    public String index(Model model) {
        model.addAttribute("products", repository.findAll());
        //return the name of the template in resource package
        return "index";
    }
    //Show the creation form
    @GetMapping("/product/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("types", ProductType.values());
        return "newProduct";
    }
    // Add new products
    @GetMapping("/product/edit/{id}")
    public String showEditForm(@PathVariable long id, Model model) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));

        model.addAttribute("product", product);
        model.addAttribute("types", ProductType.values());
        return "editProduct";
    }

    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable long id, RedirectAttributes redirectAttributes) {
        repository.deleteById(id);
        return "redirect:/";
    }

}