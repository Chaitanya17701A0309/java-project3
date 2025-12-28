package com.example.demo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class EmployeeService {

	    @Autowired
	    private EmployeeRepository repo;

	    public void registerEmployee(Employee employee) {
	        repo.save(employee);
	    }
	    
	    public List<Employee> display(){
	    	return repo.findAll();
	    }
	    public void raiseSalarye(String name,int num) {
	    	Employee e = repo.findByName(name);
	    	double updatedSalary=e.getSalary()+(e.getSalary()*num/100);
	    	e.setSalary(updatedSalary);
	    	repo.save(e);
	    	
	    }
	}
