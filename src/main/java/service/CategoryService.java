package com.Feisal.pos.service;

import com.perdiansah.pos.model.Category;
import com.perdiansah.pos.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    // Constructor Injection (lebih baik dari @Autowired)
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // Ambil semua data
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    // Ambil berdasarkan ID
    public Category getById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category tidak ditemukan dengan id: " + id));
    }

    // Simpan / update
    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    // Hapus
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Category tidak ditemukan dengan id: " + id);
        }
        categoryRepository.deleteById(id);
    }

    // Search
    public List<Category> search(String name) {
        return categoryRepository.findByNameContainingIgnoreCase(name);
    }
}