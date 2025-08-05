package com.coforge.training.springcore.model;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 29, 2025
* Time    :2:59:27 PM
* Project :spring-core
*/

public class Book {

	private int id;  
	private String name,author,publisher;  
	private int quantity;
	
	public Book(int id, String name, String author, String publisher, int quantity) {
		super();
		this.id = id;
		this.name = name;
		this.author = author;
		this.publisher = publisher;
		this.quantity = quantity;
	}
	
	  
	  public void display()
		{
			System.out.println("********** Book Details ******************");
			System.out.println(id +" "+name+" "+author+" "+publisher+" "+quantity);
		}
	


}
