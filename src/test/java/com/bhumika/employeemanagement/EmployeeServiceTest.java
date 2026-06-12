package com.bhumika.employeemanagement;

import com.bhumika.employeemanagement.entity.Employee;
import com.bhumika.employeemanagement.repository.EmployeeRepository;
import com.bhumika.employeemanagement.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testSaveEmployee() {
        Employee employee = new Employee();
        employee.setName("Bhumika");
        employee.setDepartment("CSE");
        employee.setSalary(75000);

        when(employeeRepository.save(employee)).thenReturn(employee);

        Employee saved = employeeService.saveEmployee(employee);

        assertNotNull(saved);
        assertEquals("Bhumika", saved.getName());
        verify(employeeRepository, times(1)).save(employee);
    }

    @Test
    void testGetAllEmployees() {
        Employee e1 = new Employee();
        e1.setName("Bhumika");

        Employee e2 = new Employee();
        e2.setName("Rahul");

        when(employeeRepository.findAll()).thenReturn(Arrays.asList(e1, e2));

        List<Employee> employees = employeeService.getAllEmployees();

        assertEquals(2, employees.size());
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    void testGetEmployeeById() {
        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Bhumika");

        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));

        Optional<Employee> found = employeeService.getEmployeeById(1);

        assertTrue(found.isPresent());
        assertEquals("Bhumika", found.get().getName());
    }

    @Test
    void testDeleteEmployee() {
        doNothing().when(employeeRepository).deleteById(1);

        employeeService.deleteEmployee(1);

        verify(employeeRepository, times(1)).deleteById(1);
    }

    @Test
    void testUpdateEmployee() {
        Employee existing = new Employee();
        existing.setId(1);
        existing.setName("Bhumika");
        existing.setDepartment("CSE");
        existing.setSalary(50000);

        Employee updated = new Employee();
        updated.setName("Bhumika Srivastava");
        updated.setDepartment("CSE");
        updated.setSalary(75000);

        when(employeeRepository.findById(1)).thenReturn(Optional.of(existing));
        when(employeeRepository.save(existing)).thenReturn(existing);

        Employee result = employeeService.updateEmployee(1, updated);

        assertEquals("Bhumika Srivastava", result.getName());
        assertEquals(75000, result.getSalary());
    }
}