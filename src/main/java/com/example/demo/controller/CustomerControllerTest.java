package com.example.demo.controller;

import com.example.demo.dto.CustomerResponse;
import com.example.demo.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    CustomerService customerService;

    private CustomerResponse response;

    @BeforeEach
    void setup() {
        response = new CustomerResponse();
        response.setCustomerName("ABC Company");
    }

    @Test
    @WithMockUser(authorities = {"CUSTOMER_VIEW"})
    void getAll_shouldReturn200() throws Exception {
        when(customerService.getAll())
                .thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/customers"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = {"CUSTOMER_VIEW"})
    void getById_shouldReturn200() throws Exception {
        when(customerService.getById(1))
                .thenReturn(response);

        mockMvc.perform(get("/api/v1/customers/1"))
                .andExpect(status().isOk());
    }
}
