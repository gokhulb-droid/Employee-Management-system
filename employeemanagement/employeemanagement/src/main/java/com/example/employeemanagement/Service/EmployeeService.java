package com.example.employeemanagement.Service;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
	
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Employee addEmployee(Employee employee) {
        return repo.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Optional<Employee> optional = repo.findById(id);
        if (optional.isPresent()) {
            Employee emp = optional.get();
            emp.setName(employeeDetails.getName());
            emp.setDepartment(employeeDetails.getDepartment());
            emp.setSalary(employeeDetails.getSalary());
            return repo.save(emp);
        }
        return null;
    }

    public String deleteEmployee(Long id) {
        repo.deleteById(id);
        return "Employee removed with ID: " + id;
    }
}
