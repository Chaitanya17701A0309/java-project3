package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class EmployeeController{
	
	@Autowired
	private EmployeeService service;
	 @GetMapping("/")
	    public String loginPage() {
	        return "login"; // login.html
	    }
	 
	 @PostMapping("/login")
	 public String login(@RequestParam String username,
	                     @RequestParam String password) {
	     if(username.equals("admin") && password.equals("Admin123")) {
	         return "dashboard";
	     }
	     return "login";
	 }
	 @GetMapping("/registerpage")
	 public String registerpage() {
		 return "registerpage";
	 }
	 
	 @PostMapping("/registerpage")
	 public String register(@RequestParam String name,@RequestParam int age,@RequestParam String designation) {
		 double salary=0;
		 if(designation.equalsIgnoreCase("Manager")) {
			 salary=25000;
		 }else if(designation.equalsIgnoreCase("Programmer")) {
			 salary=20000;
		 }else if(designation.equalsIgnoreCase("Tester")) {
			 salary=15000;
		 }
		 Employee e= new Employee(name, age, designation, salary);
		 service.registerEmployee(e);
		 return "dashboard";
	 }
	 
	 @GetMapping("/display")
	 @ResponseBody
	 public List<Employee> display() {
		 return service.display();
	 }
	 @GetMapping("/raise-salarypage")
	 public String raiseSalaryPage() {
		 return "raise-salarypage";
	 }
	 @PostMapping("raise-salary")
	 public String raiseSalary(@RequestParam String name,@RequestParam int num) {
		 service.raiseSalarye(name,num);
		 return "dashboard";
	 }
	 @GetMapping("exit")
	 public String exit() {
			return "exit";
		 }
	 
}