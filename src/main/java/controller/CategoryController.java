package com.Feisal.pos.controller;

import com.perdiansah.pos.model.Category;
import com.perdiansah.pos.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    // Constructor Injection
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // GET semua data
    @GetMapping
    public List<Category> getAll() {
        return categoryService.getAll();
    }

    // GET berdasarkan ID
    @GetMapping("/{id}")
    public ResponseEntity<Category> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(categoryService.getById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST tambah data baru
    @PostMapping
    public Category create(@RequestBody Category category) {
        return categoryService.save(category);
    }

    // PUT update data
    @PutMapping("/{id}")
    public ResponseEntity<Category> update(@PathVariable Long id, @RequestBody Category details) {
        try {
            Category category = categoryService.getById(id);
            category.setName(details.getName());
            category.setDescription(details.getDescription());
            return ResponseEntity.ok(categoryService.save(category));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE hapus data
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            categoryService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}