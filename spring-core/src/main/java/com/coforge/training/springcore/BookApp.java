package com.coforge.training.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.training.springcore.model.Book;
import com.coforge.training.springcore.model.Employee;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 29, 2025
* Time    :3:09:19 PM
* Project :spring-core
*/
/**
 * Spring Program to demonstrate Dependency Injection using Constructor with XML Config
 *
 */
public class BookApp {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("BookConfig.xml");
		
		Book b1 = (Book) context.getBean("book1");
		Book b2 = (Book) context.getBean("book2");
		Book b3 = (Book) context.getBean("book3");
		
		b1.display();
		b2.display();
		b3.display();
		
		((ClassPathXmlApplicationContext) context).close();

	}

}
