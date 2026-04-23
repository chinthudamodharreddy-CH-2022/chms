package com.internal.chms.services.impl;

import com.internal.chms.entities.Category;
import com.internal.chms.payloads.ApiResponse;
import com.internal.chms.payloads.CategoryDto;
import com.internal.chms.repositories.CategoryRepo;
import com.internal.chms.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.internal.chms.Exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
         Category category= this.modelMapper.map(categoryDto, Category.class);
         Category savedCategory = this.categoryRepo.save(category);
         return this.modelMapper.map(savedCategory, CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, int categoryId) {
        Category exsistingCategory = this.categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category","categoryId",categoryId));
//        Category exsistingCategory = this.modelMapper.map(category, Category.class);
        exsistingCategory.setCategoryName(categoryDto.getCategoryName());
        exsistingCategory.setCtc(categoryDto.getCtc());
        Category updatedCategory = this.categoryRepo.save(exsistingCategory);

        return this.modelMapper.map(updatedCategory, categoryDto.getClass());
    }

    @Override
    public CategoryDto getCategory(int categoryId) {
        Category category = this.categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("category","categoryId",categoryId));
        return this.modelMapper.map(category, CategoryDto.class);
    }

//    @Override
//    public CategoryDto getCategory(int categoryId) throws ResourceNotFoundException {
//        Optional<Category> category = this.categoryRepo.findById(categoryId);
//        if(category.isPresent()){
//            return this.modelMapper.map(category, CategoryDto.class);
//        }else{
//            ResourceNotFoundException Rnfe = new ResourceNotFoundException("category with id :" + categoryId + "is not found");
//            throw Rnfe;
//        }
//    }


    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> allCategories = this.categoryRepo.findAll();
       return allCategories.stream().map((cat) -> this.modelMapper.map(cat, CategoryDto.class)).toList();
    }

    @Override
    public void deleteCategory(int id) {
        Category fetchedCategory = this.categoryRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("category","categoryId",id));
        this.categoryRepo.delete(fetchedCategory);

    }
}
