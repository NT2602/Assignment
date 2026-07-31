package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Integer orderId;
    private LocalDateTime orderDate;

    private Integer customerId;
    private String customerName;

    private Integer employeeId;
    private String employeeName;
}
