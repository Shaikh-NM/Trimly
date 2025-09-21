package com.nishan.controller;

import com.nishan.dto.SalonDTO;
import com.nishan.model.Category;
import com.nishan.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/categories/salon-owner")
public class SalonCategoryController {
    private final CategoryService categoryService;

    @PostMapping("/")
    public ResponseEntity<Category> getCategoriesBySalon(
            @RequestBody Category category
    ) {
        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);

        Category savedCategory = categoryService.saveCategory(category, salonDTO);
        return ResponseEntity.ok(savedCategory);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(
            @PathVariable("id") Long categoryId
    ) throws Exception {
        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);

        categoryService.deleteCategoryById(categoryId, salonDTO.getId());

        return ResponseEntity.ok("category deleted successfully");
    }
}
