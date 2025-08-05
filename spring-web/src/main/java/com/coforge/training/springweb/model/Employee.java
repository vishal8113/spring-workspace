package com.coforge.training.springweb.model;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 31, 2025
* Time    :11:33:07 AM
* Project :spring-web
*/

public class Employee {
	private String name;
    private long id;
    private String contactNumber;
    
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
    
    
}
