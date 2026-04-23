package com.internal.chms.controller;

import com.internal.chms.entities.Category;
import com.internal.chms.payloads.ApiResponse;
import com.internal.chms.payloads.CategoryDto;
import com.internal.chms.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired(required = true)
    private CategoryService categoryService;

    @PostMapping("/createCategory")
    public ResponseEntity<CategoryDto> createCategory(@RequestBody @Valid CategoryDto categoryDto){
        CategoryDto newCategoryDto = this.categoryService.createCategory(categoryDto);
        return new ResponseEntity<>(newCategoryDto, HttpStatus.CREATED);
    }

    @GetMapping("/getCategory/{categoryId}")
    public ResponseEntity<CategoryDto> getCategory(@PathVariable int categoryId){
        CategoryDto category = this.categoryService.getCategory(categoryId);
        return ResponseEntity.ok(category);
    }

    @GetMapping("/allCategories")
    public ResponseEntity<List<CategoryDto>> getAllCategories(){
        List<CategoryDto> allCategories = this.categoryService.getAllCategories();
        return ResponseEntity.ok(allCategories);

    }

    @PutMapping("/updateCategory/{categoryId}")
    public ResponseEntity<CategoryDto> updateCategory(@RequestBody @Valid CategoryDto categoryDto, @PathVariable Integer categoryId){
         CategoryDto categoryDto1 = this.categoryService.updateCategory(categoryDto, categoryId);
         return new ResponseEntity<CategoryDto>(categoryDto1, HttpStatus.OK);
    }
//    @GetMapping("/getCategory/{categoryId}")
//    public ResponseEntity<CategoryDto> getCategory(@PathVariable int categoryId) {
//        CategoryDto category = null;
//        try {
//            category = this.categoryService.getCategory(categoryId);
//        } catch (ResourceNotFoundException ex) {
//            System.out.println(ex.getMessage());
//        }
//        return ResponseEntity.ok(category);
//    }

    @DeleteMapping("/deleteCategory/{id}")
    public ResponseEntity<ApiResponse> deleteCategory(@PathVariable int id){
        this.categoryService.deleteCategory(id);
        return new ResponseEntity<ApiResponse>(new ApiResponse("category deleted successfully",true), HttpStatus.OK);
    }
}
