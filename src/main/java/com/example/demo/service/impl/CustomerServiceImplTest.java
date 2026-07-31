package com.example.demo.service.impl;

import com.example.demo.dto.CustomerRequest;
import com.example.demo.dto.CustomerResponse;
import com.example.demo.entity.Customer;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    CustomerRepository customerRepository;

    @InjectMocks
    CustomerServiceImpl customerService;

    private Customer customer;

    @BeforeEach
    void setup() {
        customer = new Customer();
        customer.setCustomerId(1);
        customer.setCustomerName("ABC Company");
        customer.setContactName("Nguyen Van A");
        customer.setAddress("1 Tran Hung Dao");
        customer.setCity("Ha Noi");
        customer.setPostalCode("100000");
        customer.setCountry("Vietnam");
    }

    // ===== create =====
    @Test
    void create_shouldSaveCustomer() {
        CustomerRequest req = new CustomerRequest();
        req.setCustomerName("ABC Company");
        req.setContactName("Nguyen Van A");
        req.setAddress("1 Tran Hung Dao");
        req.setCity("Ha Noi");
        req.setPostalCode("100000");
        req.setCountry("Vietnam");

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(customer);

        CustomerResponse res = customerService.create(req);

        assertEquals("ABC Company", res.getCustomerName());
        verify(customerRepository).save(any(Customer.class));
    }

    // ===== update – success =====
    @Test
    void update_whenExists_shouldUpdate() {
        when(customerRepository.findById(1))
                .thenReturn(Optional.of(customer));
        when(customerRepository.save(any(Customer.class)))
                .thenReturn(customer);

        CustomerRequest req = new CustomerRequest();
        req.setCustomerName("ABC Updated");

        CustomerResponse res = customerService.update(1, req);

        assertEquals("ABC Updated", res.getCustomerName());
    }

    // ===== update – not found =====
    @Test
    void update_whenNotExists_shouldThrowException() {
        when(customerRepository.findById(99))
                .thenReturn(Optional.empty());

        CustomerRequest req = new CustomerRequest();

        assertThrows(ResourceNotFoundException.class,
                () -> customerService.update(99, req));
    }

    // ===== delete – success =====
    @Test
    void delete_whenExists_shouldCallDelete() {
        when(customerRepository.existsById(1))
                .thenReturn(true);

        customerService.delete(1);

        verify(customerRepository).deleteById(1);
    }

    // ===== delete – not found =====
    @Test
    void delete_whenNotExists_shouldThrowException() {
        when(customerRepository.existsById(99))
                .thenReturn(false);

        assertThrows(ResourceNotFoundException.class,
                () -> customerService.delete(99));
    }

    // ===== getById =====
    @Test
    void getById_whenExists_shouldReturnCustomer() {
        when(customerRepository.findById(1))
                .thenReturn(Optional.of(customer));

        CustomerResponse res = customerService.getById(1);

        assertEquals("ABC Company", res.getCustomerName());
    }

    @Test
    void getById_whenNotExists_shouldThrowException() {
        when(customerRepository.findById(99))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> customerService.getById(99));
    }

    // ===== getAll =====
    @Test
    void getAll_shouldReturnList() {
        when(customerRepository.findAll())
                .thenReturn(List.of(customer, customer));

        List<CustomerResponse> result = customerService.getAll();

        assertEquals(2, result.size());
    }

    // ===== searchByName =====
    @Test
    void searchByName_shouldReturnMatchingCustomers() {
        when(customerRepository.findByCustomerNameContainingIgnoreCase("ABC"))
                .thenReturn(List.of(customer));

        List<CustomerResponse> result = customerService.searchByName("ABC");

        assertEquals(1, result.size());
        assertEquals("ABC Company", result.get(0).getCustomerName());
    }
}
