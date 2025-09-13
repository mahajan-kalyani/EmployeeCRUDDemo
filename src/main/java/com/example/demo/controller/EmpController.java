package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmpRepository;

@RestController
public class EmpController {

	@Autowired 
	EmpRepository repo;
	
	@GetMapping("/emp")
	public List<Employee> getEmp()
	{
		List<Employee> e=repo.findAll();
		return e;
		
	}
	
	@GetMapping("/emp/{eid}")
	public Employee getEmpById(@PathVariable int eid)
	{
		Employee e=repo.findById(eid).get();
		return e;
		
		
	}
	
	@PostMapping("/add")
	public void addEmp(@RequestBody Employee e)
	{
		repo.save(e);
		
		
	}
	
	@PostMapping("/addAll")
	public void addAll(@RequestBody List<Employee>e)
	{
		repo.saveAll(e);
	}
	
	@PutMapping("/update/{roll}")
	public Employee updateEmp(@PathVariable int roll,@RequestBody Employee e)
	{
		Optional<Employee> existingemp=repo.findById(roll);
		
		if(existingemp.isPresent())
		{
			Employee empUpdate=existingemp.get();
			empUpdate.setName(e.getName());
			repo.save(empUpdate);
			return empUpdate;
			
			
		}else
		{
			
		}
		
		return null;
		
	}
	
	@DeleteMapping("/delete/{roll}")
	public void deleteEmp(@PathVariable int roll)
	{
		repo.deleteById(roll);
		
	}
}
