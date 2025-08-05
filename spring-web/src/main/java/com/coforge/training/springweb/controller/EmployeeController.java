package com.coforge.training.springweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.coforge.training.springweb.model.Employee;

/**
* Author  :Vishal.1.Chauhan
* Date    :Jul 31, 2025
* Time    :11:49:02 AM
* Project :spring-web
*/

@Controller
public class EmployeeController {
	
	// model is used to pass data/object to view
	@GetMapping("/register")
	public String showEmployeeForm(Model theModel) {
		Employee theEmp = new Employee();
		theModel.addAttribute("emp",theEmp);
		return "employee"; // emp object is passed to employee.jsp
	}
	
	@PostMapping("/addEmployee")
	public String submit(@ModelAttribute("emp") Employee employee,ModelMap model)
	{
		model.addAttribute("name", employee.getName());
		model.addAttribute("contactNumber",employee.getContactNumber());
		model.addAttribute("id",employee.getId());
		return "viewEmployee"; // it has 3 attributes
	}
}
