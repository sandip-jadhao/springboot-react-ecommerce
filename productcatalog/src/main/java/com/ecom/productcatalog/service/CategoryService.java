package com.ecom.productcatalog.service;

import java.lang.module.ModuleDescriptor.Builder;
import java.util.List;

import org.springframework.boot.autoconfigure.info.ProjectInfoProperties.Build;
import org.springframework.stereotype.Service;
import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.repository.CategoryRepository;

@Service
public class CategoryService {
	
	private final CategoryRepository categoryRepository;
	
	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	public List<Category> getAllCategories() {
		return categoryRepository.findAll();
	}

	public void saveCategory() {

//	    Category electronics = new Category.Builder()
//	            .setName("Electronics")
//	            .build();
//
//	    Category clothing = new Category.Builder()
//	            .setName("Clothing")
//	            .build();
//
//	    Category home = new Category.Builder()
//	            .setName("Home and Kitchen")
//	            .build();
//
//	    Category kids = new Category.Builder()
//	            .setName("Kids")
//	            .build();

	    // save categories here
	}

}
