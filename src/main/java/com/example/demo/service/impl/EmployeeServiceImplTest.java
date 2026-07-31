package com.example.demo.service.impl;

import com.example.demo.dto.EmployeeRequest;
import com.example.demo.dto.EmployeeResponse;
import com.example.demo.entity.Employee;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.impl.EmployeeServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    EmployeeRepository employeeRepository;

    @InjectMocks
    EmployeeServiceImpl employeeService;

    private Employee employee;

    @BeforeEach
    void setup() {
        employee = new Employee();
        employee.setEmployeeId(1);
        employee.setFirstName("John");
        employee.setLastName("Doe");
        employee.setBirthDate(LocalDate.of(1995, 1, 1));

        Employee supervisor = new Employee();
        supervisor.setEmployeeId(10);
        employee.setSupervisor(supervisor);
    }

    // ===== getAll =====
    @Test
    void getAll_shouldReturnList() {
        when(employeeRepository.findAll())
                .thenReturn(List.of(employee, employee));

        List<EmployeeResponse> result = employeeService.getAll();

        assertEquals(2, result.size());
    }

    // ===== getById – success =====
    @Test
    void getById_whenExists_shouldReturnEmployee() {
        when(employeeRepository.findById(1))
                .thenReturn(Optional.of(employee));

        EmployeeResponse res = employeeService.getById(1);

        assertEquals("John", res.getFirstName());
    }

    // ===== getById – not found =====
    @Test
    void getById_whenNotExists_shouldThrowException() {
        when(employeeRepository.findById(99))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> employeeService.getById(99));
    }

    // ===== create =====
    @Test
    void create_shouldSaveEmployee() {
        EmployeeRequest req = new EmployeeRequest();
        req.setFirstName("John");
        req.setLastName("Doe");
        req.setBirthDate(LocalDate.of(1995, 1, 1));
        req.setSupervisorId(10);

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(employee);

        EmployeeResponse res = employeeService.create(req);

        assertEquals("John", res.getFirstName());
        verify(employeeRepository).save(any(Employee.class));
    }

    // ===== update =====
    @Test
    void update_whenExists_shouldUpdate() {
        when(employeeRepository.findById(1))
                .thenReturn(Optional.of(employee));

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(employee);

        EmployeeRequest req = new EmployeeRequest();
        req.setFirstName("Jane");
        req.setLastName("Smith");

        EmployeeResponse res = employeeService.update(1, req);

        assertEquals("Jane", res.getFirstName());
    }
}
