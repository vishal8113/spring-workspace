package com.coforge.training.springcore.model;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 30, 2025
* Time    :10:09:52 AM
* Project :spring-core
*/

// Bean class for setter injection using Annotation Configuration

public class Product {
	private String name;
	private double price;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Product [name=" + name + ", price=" + price + "]";
	}
	
	
}
