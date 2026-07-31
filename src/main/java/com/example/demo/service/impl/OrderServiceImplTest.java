package com.example.demo.service.impl;

import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.entity.Customer;
import com.example.demo.entity.Employee;
import com.example.demo.entity.Order;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    OrderRepository orderRepository;

    @Mock
    CustomerRepository customerRepository;

    @Mock
    EmployeeRepository employeeRepository;

    @InjectMocks
    OrderServiceImpl orderService;

    private Customer customer;
    private Employee employee;
    private Order order;

    @BeforeEach
    void setup() {
        customer = new Customer();
        customer.setCustomerId(1);

        employee = new Employee();
        employee.setEmployeeId(1);

        order = new Order();
        order.setOrderId(1);
        order.setCustomer(customer);
        order.setEmployee(employee);
        order.setOrderDate(LocalDateTime.now());
    }

    @Test
    void create_whenOrderDateNull_shouldSetAutomatically() {
        OrderRequest req = new OrderRequest();
        req.setCustomerId(1);
        req.setEmployeeId(1);
        req.setOrderDate(null);

        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        OrderResponse res = orderService.create(req);

        assertNotNull(res);
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    void create_whenCustomerNotExists_shouldThrowException() {
        OrderRequest req = new OrderRequest();
        req.setCustomerId(99);
        req.setEmployeeId(1);

        when(customerRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> orderService.create(req));
    }

    @Test
    void update_shouldUpdateOrder() {
        when(orderRepository.findById(1)).thenReturn(Optional.of(order));
        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        OrderRequest req = new OrderRequest();
        req.setCustomerId(1);
        req.setEmployeeId(1);

        OrderResponse res = orderService.update(1, req);

        assertNotNull(res);
    }

    @Test
    void delete_whenExists_shouldCallDelete() {
        when(orderRepository.existsById(1)).thenReturn(true);

        orderService.delete(1);

        verify(orderRepository).deleteById(1);
    }

    @Test
    void delete_whenNotExists_shouldThrowException() {
        when(orderRepository.existsById(99)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class,
                () -> orderService.delete(99));
    }

    @Test
    void getById_shouldReturnOrder() {
        when(orderRepository.findById(1)).thenReturn(Optional.of(order));

        OrderResponse res = orderService.getById(1);

        assertNotNull(res);
    }

    @Test
    void getByEmployee_shouldReturnOrders() {
        when(orderRepository.findByEmployeeWithDetails(1))
                .thenReturn(List.of(order));

        List<OrderResponse> result = orderService.getByEmployeeId(1);

        assertEquals(1, result.size());
    }

    @Test
    void getBetween_shouldReturnOrders() {
        LocalDateTime from = LocalDateTime.now().minusDays(1);
        LocalDateTime to = LocalDateTime.now().plusDays(1);

        when(orderRepository.findByOrdersWithDetailsBetween(from, to))
                .thenReturn(List.of(order));

        List<OrderResponse> result = orderService.getBetween(from, to);

        assertEquals(1, result.size());
    }
}
