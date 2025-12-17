package com.sravya.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import com.sravya.entity.Employee;
import com.sravya.repository.EmployeeRepository;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeRepository repository;
	
	@PostMapping
	public Employee saveEmployee(@RequestBody Employee employee)
	{
		return repository.save(employee);
	}

	@GetMapping("/fetch-all")
	//@RequestMapping(path="/fetch-all", method=RequestMethod.GET)
	public List<Employee> getAllEmployees()
	{
		return repository.findAll();
	}
	
	@GetMapping("/get/eid")
	public Employee getEmployeeId(@RequestParam Integer eid)
	{
		return repository.findById(eid)
		.orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + eid + " not found"));
    
		
	}
	
	@DeleteMapping("/delete/eid")
	public String deleteEmp(@RequestParam Integer eid)
	{
		 if (repository.existsById(eid)) {
		        repository.deleteById(eid);
		        return "Employee with ID " + eid + " has been deleted successfully.";
		  } else {
		       
		        throw new EmployeeNotFoundException("Employee with ID " + eid + " not found.");
		    }
	}
	/*
	 * repository.deleteById(eid); return
	 * " one Record will be Deleted successfully"; }
	 */
	
	@PutMapping
	public Employee updateEmployee(@RequestBody Employee employee)
	{
		return repository.save(employee);
	}
	/*
	 * @PutMapping("/update/{eid}") public Employee updateEmployee(@PathVariable
	 * Integer eid, @RequestBody Employee employee) { Employee existingEmployee =
	 * repository.findById(eid).orElse(null); if (existingEmployee != null) {
	 * existingEmployee.setName(employee.getName());
	 * existingEmployee.setSalary(employee.getSalary()); return
	 * repository.save(existingEmployee); } return null; }
	 */
	
	@PatchMapping("/update/{eid}")
	public Employee partialUpdateEmployee(@PathVariable Integer eid, @RequestBody Employee employee) {
		Employee existingEmployee = repository.findById(eid).orElse(null);
		if (existingEmployee != null) {
			if (employee.getName() != null) {
				existingEmployee.setName(employee.getName());
			}
			return repository.save(existingEmployee);
		}
		return null; 
	}
}

