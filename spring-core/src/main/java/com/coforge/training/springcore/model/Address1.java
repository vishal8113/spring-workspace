package com.coforge.training.springcore.model;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 30, 2025
* Time    :11:19:38 AM
* Project :spring-core
*/

public class Address1 {
	
	 private String street;
	 private String city;
	 
	 public Address1(String street, String city) {
		super();
		this.street = street;
		this.city = city;
	 }

	 @Override
	 public String toString() {
		return "Address1 [street=" + street + ", city=" + city + "]";
	 }

}
