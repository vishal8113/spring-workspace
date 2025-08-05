package com.coforge.training.springcore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.coforge.training.springcore.model.Product;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 30, 2025
* Time    :10:14:57 AM
* Project :spring-core
*/

@Configuration
@ComponentScan(basePackages = "com.coforge.training.springcore.model")
public class ProductConfig {
	
	@Bean
	public Product product1() {
		Product product = new Product();
		product.setName("Laptop");
		product.setPrice(50000.00);
		return product;
	}
	
	@Bean
	public Product product2() {
		Product product = new Product();
		product.setName("Smartphone");
		product.setPrice(15000.00);
		return product;
	}
	
	@Bean
	public Product product3() {
		Product product = new Product();
		product.setName("Telivision");
		product.setPrice(15000.00);
		return product;
	}
}
