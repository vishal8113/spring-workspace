package com.coforge.training.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.training.springcore.model.Person;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 29, 2025
* Time    :3:35:49 PM
* Project :spring-core
*/
/*
 * Spring Program to demonstrate Dependency Injection using Setter using 
 * Dependent Object - Class with has- a relationship
 */
public class PersonApp {

	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("PersonConfig.xml");

		//Get the Book Bean/Object from xml file
		Person p1=(Person) context.getBean("person1");
		Person p2=(Person) context.getBean("person2");
		
		p1.display();	
		p2.display();
		
		((ClassPathXmlApplicationContext) context).close();

	}

}
