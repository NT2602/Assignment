package com.example.demo.dto;

import com.example.demo.entity.Employee;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeRequest {
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private Integer supervisorId;
}
