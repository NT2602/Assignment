package com.example.demo.controller;

import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class OrderControllerSecurityTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    OrderService orderService;

    @Test
    void getAll_withoutToken_shouldReturn401() throws Exception {
        mockMvc.perform(get("/api/v1/orders"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(authorities = {})
    void getAll_withoutPermission_shouldReturn403() throws Exception {
        mockMvc.perform(get("/api/v1/orders"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(authorities = {"ORDER_VIEW"})
    void getAll_withPermission_shouldReturn200() throws Exception {
        when(orderService.getAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/orders"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = {"ORDER_ADMIN_VIEW"})
    void byEmployee_withAdminPermission_shouldReturn200() throws Exception {
        when(orderService.getByEmployeeId(1)).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/orders/by-employee/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = {"ORDER_VIEW"})
    void byEmployee_onlyOrderView_shouldReturn403() throws Exception {
        mockMvc.perform(get("/api/v1/orders/by-employee/1"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(authorities = {"ORDER_ADMIN_VIEW"})
    void between_withAdminPermission_shouldReturn200() throws Exception {
        when(orderService.getBetween(any(), any())).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/orders/between")
                        .param("from", "2026-07-01T00:00:00")
                        .param("to", "2026-08-01T00:00:00"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = {"ORDER_CREATE"})
    void create_withPermission_shouldReturn201() throws Exception {

        OrderResponse response = new OrderResponse();
        response.setOrderId(1);

        when(orderService.create(any(OrderRequest.class)))
                .thenReturn(response);

        String requestJson = """
        {
          "customerId": 1,
          "employeeId": 1,
          "orderDate": "2026-07-31T15:00:00"
        }
        """;

        mockMvc.perform(post("/api/v1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(authorities = {"ORDER_UPDATE"})
    void update_withPermission_shouldReturn200() throws Exception {

        OrderResponse response = new OrderResponse();
        response.setOrderId(1);

        when(orderService.update(eq(1), any(OrderRequest.class)))
                .thenReturn(response);

        String requestJson = """
        {
          "customerId": 1,
          "employeeId": 1,
          "orderDate": "2026-07-31T15:00:00"
        }
        """;

        mockMvc.perform(put("/api/v1/orders/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = {"ORDER_DELETE"})
    void delete_withPermission_shouldReturn204() throws Exception {
        mockMvc.perform(delete("/api/v1/orders/1"))
                .andExpect(status().isNoContent());
    }
}