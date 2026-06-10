package com.employee.service;
import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;
	public Employee saveEmployee(Employee employee)
	{
		return repository.save(employee);
	}
	public List<Employee > getAllEmployees()
	{
		return repository.findAll();
	}
	public Employee getEmployeeId(String Id)
	{
		return repository.findById(Id).orElse(null);
	}
	public Employee updateEmployee(String id, Employee employee)
	{
		Employee existing= repository.findById(id).orElse(null);
		if(existing !=null)
		{
			existing.setName(employee.getName());
            existing.setEmail(employee.getEmail());
            existing.setDepartment(employee.getDepartment());
            existing.setSalary(employee.getSalary());

            return repository.save(existing);
        }
		return null;
		
		}
	public void deleteEmployee(String id) {
        repository.deleteById(id);
    }
	}
	


