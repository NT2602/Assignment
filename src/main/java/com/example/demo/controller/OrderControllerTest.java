package com.example.demo.controller;

import com.example.demo.dto.OrderResponse;
import com.example.demo.service.OrderService;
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

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    OrderService orderService;

    @Test
    @WithMockUser(authorities = {"ORDER_VIEW"})
    void getAll_shouldReturn200() throws Exception {
        when(orderService.getAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/orders"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = {"ORDER_VIEW"})
    void getById_shouldReturn200() throws Exception {
        when(orderService.getById(1)).thenReturn(new OrderResponse());

        mockMvc.perform(get("/api/v1/orders/1"))
                .andExpect(status().isOk());
    }
}
