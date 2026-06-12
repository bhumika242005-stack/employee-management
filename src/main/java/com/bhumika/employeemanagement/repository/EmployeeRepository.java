package com.bhumika.employeemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bhumika.employeemanagement.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}