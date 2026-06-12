package com.bhumika.employeemanagement.service;

import com.bhumika.employeemanagement.entity.Employee;
import com.bhumika.employeemanagement.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee saveEmployee(Employee employee) {
        logger.info("Saving new employee: {}", employee.getName());
        Employee saved = employeeRepository.save(employee);
        logger.info("Employee saved with ID: {}", saved.getId());
        return saved;
    }

    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees");
        List<Employee> employees = employeeRepository.findAll();
        logger.info("Total employees found: {}", employees.size());
        return employees;
    }

    public Optional<Employee> getEmployeeById(int id) {
        logger.info("Fetching employee with ID: {}", id);
        return employeeRepository.findById(id);
    }

    public Employee updateEmployee(int id, Employee updatedEmployee) {
        logger.info("Updating employee with ID: {}", id);
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Employee not found with ID: {}", id);
                    return new RuntimeException("Employee not found with id: " + id);
                });
        existing.setName(updatedEmployee.getName());
        existing.setDepartment(updatedEmployee.getDepartment());
        existing.setSalary(updatedEmployee.getSalary());
        Employee updated = employeeRepository.save(existing);
        logger.info("Employee updated successfully: {}", updated.getName());
        return updated;
    }

    public void deleteEmployee(int id) {
        logger.info("Deleting employee with ID: {}", id);
        employeeRepository.deleteById(id);
        logger.info("Employee deleted successfully with ID: {}", id);
    }
}