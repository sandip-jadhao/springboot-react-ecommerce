package com.ecom.productcatalog.config;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Component
@Transactional
public class DataSeeder implements CommandLineRunner {
	
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;
	
	public DataSeeder(ProductRepository produdctRepository, CategoryRepository categoryRepository) {
		this.productRepository = produdctRepository;
		this.categoryRepository = categoryRepository;
	}
	
	@Override
	public void run(String... args) throws Exception {
		// clear all existing data
		productRepository.deleteAll();  //child first
		categoryRepository.deleteAll(); //parent after
	
		//create categories
		
		//category 1
		Category electronics =new Category();
		electronics.setName("Electronics");
		
		//category 2
		Category home =new Category();
		home.setName("Home and Kitchen");
		
		//category 3
		Category fashion =new Category();
		fashion.setName("fashion");
		
		categoryRepository.saveAll(Arrays.asList(electronics,home,fashion));
		
		//create product
		
		//product 1
		Product phone = new Product();
		phone.setName("iPhone 15");
		phone.setDescription("Latest Apple iPhone");
		phone.setImageUrl("https://placehold.co/600x400");
		phone.setPrice(699.99);
		phone.setCategory(electronics);
		
		//product 2
		Product laptop = new Product();
		laptop.setName("MacBook Air M2");
		laptop.setDescription("Apple MacBook Air with M2 processor");
		laptop.setImageUrl("https://placehold.co/600x400");
		laptop.setPrice(1199.99);
		laptop.setCategory(electronics);
	
		//product 3
		Product headphones = new Product();
		headphones.setName("Sony WH-1000XM5");
		headphones.setDescription("Noise-cancelling wireless headphones");
		headphones.setImageUrl("https://placehold.co/600x400");
		headphones.setPrice(349.99);
		headphones.setCategory(electronics);
		
		//product 4
		Product tshirt = new Product();
		tshirt.setName("Men's Cotton T-Shirt");
		tshirt.setDescription("Comfortable cotton t-shirt");
		tshirt.setImageUrl("https://placehold.co/600x400");
		tshirt.setPrice(19.99);
		tshirt.setCategory(fashion);
		
		//product 5
		Product shoes = new Product();
		shoes.setName("Running Shoes");
		shoes.setDescription("Lightweight running shoes for daily workouts");
		shoes.setImageUrl("https://placehold.co/600x400");
		shoes.setPrice(89.99);
		shoes.setCategory(fashion);
	
		// Product 6
		Product blender = new Product();
		blender.setName("Kitchen Blender");
		blender.setDescription("High-speed blender for smoothies and shakes");
		blender.setImageUrl("https://placehold.co/600x400");
		blender.setPrice(79.99);
		blender.setCategory(home);
		
		// Product 7
		Product vacuum = new Product();
		vacuum.setName("Vacuum Cleaner");
		vacuum.setDescription("Powerful vacuum cleaner for home cleaning");
		vacuum.setImageUrl("https://placehold.co/600x400");
		vacuum.setPrice(149.99);
		vacuum.setCategory(home);
		
		// Product 8
		Product cookware = new Product();
		cookware.setName("Non-Stick Cookware Set");
		cookware.setDescription("Durable non-stick cookware set for everyday cooking");
		cookware.setImageUrl("https://placehold.co/600x400");
		cookware.setPrice(199.99);
		cookware.setCategory(home);
		
		productRepository.saveAll(Arrays.asList(phone,laptop,headphones,tshirt,shoes,blender,vacuum,cookware));
	}
}
