package com.example.b4.b4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.b4.b4.model.Category;
import com.example.b4.b4.service.CategoryService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // Hiển thị danh sách category
    @GetMapping()
    public String Index(Model model) {
        model.addAttribute("listCategory", categoryService.getAll());
        return "category/categories";
    }

    // Hiển thị form tạo mới
    @GetMapping("/create")
    public String Create(Model model) {
        model.addAttribute("category", new Category());
        return "category/create";
    }

    // Xử lý tạo mới
    @PostMapping("/create")
    public String Create(@Valid Category newCategory, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("category", newCategory);
            return "category/create";
        }
        categoryService.add(newCategory);
        return "redirect:/categories";
    }

    // Hiển thị form chỉnh sửa
    @GetMapping("/edit/{id}")
    public String Edit(@PathVariable int id, Model model) {
        Category find = categoryService.get(id);
        if (find == null) {
            return "redirect:/categories";
        }
        model.addAttribute("category", find);
        return "category/edit";
    }

    // Xử lý chỉnh sửa
    @PostMapping("/edit")
    public String Edit(@Valid Category editCategory, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("category", editCategory);
            return "category/edit";
        }
        categoryService.update(editCategory);
        return "redirect:/categories";
    }

    // Xóa category
    @GetMapping("/delete/{id}")
    public String Delete(@PathVariable int id) {
        categoryService.delete(id);
        return "redirect:/categories";
    }
}