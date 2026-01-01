package com.twg.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


import com.twg.springboot.entity.Employee;
import com.twg.springboot.service.EmployeeService;

@Controller
public class HomeController {
	
	@Autowired
	private EmployeeService employeeService;
	
    @GetMapping("/")
	public String insertEmployee(Model model)
	{
	
	Employee employee = new Employee();
	employee.setName("ram");
	employee.setDesignation("manager");
	employee.setdepartment("Accounts");
	employee.setExp(30);
	
	Employee emp=employeeService.saveEmployee(employee);
	 String msg= "Employee "+emp.getName()+ "with id " +emp.getid()+ "is saved sucessfully";
	 model.addAttribute("employee", emp);
	 model.addAttribute("message" , msg);
	 return "home";
	 
	
	 
	 
	
}
	

}
