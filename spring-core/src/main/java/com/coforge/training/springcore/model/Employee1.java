package com.coforge.training.springcore.model;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 30, 2025
* Time    :11:21:42 AM
* Project :spring-core
*/
/*

 * Example of using Spring Core Dependency Injection (DI) using Constructor Injection with an Employee1 class.

 * This example will demonstrate how to inject dependencies into the Employee1 class,

 * such as a Department and an Address1 using Java Configuration.

 */

//Employee class with MyAddress & Department as Dependent Objects .
public class Employee1 {

	private int empId;
	private String name;
	private Address1 address; //private MyAddress address;
	private Department department;

	public Employee1(int empId, String name, Address1 address, Department department) {
		super();
		this.empId = empId;
		this.name = name;
		this.address = address;
		this.department = department;
	}
	
	public void displayEmployeeInfo() {
		System.out.println("Employee Id         :" + empId);
		System.out.println("Employee Name       :" + name);
		System.out.println("Employee Address    :" + address);
		System.out.println("Employee Department :" + department);
	}
	
}
