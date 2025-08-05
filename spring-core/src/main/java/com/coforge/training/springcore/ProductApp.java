package com.coforge.training.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.coforge.training.springcore.config.ProductConfig;
import com.coforge.training.springcore.model.Product;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 30, 2025
* Time    :10:23:29 AM
* Project :spring-core
*/
// Spring App for setter DI with Annotation configuration
public class ProductApp {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(ProductConfig.class);
		
		Product product1 = context.getBean("product1",Product.class);
		Product product2 = context.getBean("product2",Product.class);
		Product product3 = context.getBean("product3",Product.class);
		
		System.out.println("Product 1: " + product1); //toString() method
		System.out.println("Product 2: " + product2);
		System.out.println("Product 3: " + product3);
		

	}

}
