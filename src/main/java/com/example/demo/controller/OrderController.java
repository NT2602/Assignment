package com.example.demo.controller;

import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PreAuthorize("hasAuthority('ORDER_CREATE')")
    @PostMapping
    public ResponseEntity<OrderResponse> create(
            @Valid @RequestBody OrderRequest req) {

        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PreAuthorize("hasAuthority('ORDER_VIEW')")
    @GetMapping("/{id}")
    public OrderResponse get(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PreAuthorize("hasAuthority('ORDER_VIEW')")
    @GetMapping
    public List<OrderResponse> getAll() {
        return service.getAll();
    }

    @PreAuthorize("hasAuthority('ORDER_ADMIN_VIEW')")
    @GetMapping("/by-employee/{employeeId}")
    public List<OrderResponse> byEmployee(@PathVariable Integer employeeId) {
        return service.getByEmployeeId(employeeId);
    }

    @PreAuthorize("hasAuthority('ORDER_ADMIN_VIEW')")
    @GetMapping("/between")
    public List<OrderResponse> between(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime to) {

        return service.getBetween(from, to);
    }

    @PreAuthorize("hasAuthority('ORDER_UPDATE')")
    @PutMapping("/{id}")
    public OrderResponse update(
            @PathVariable Integer id,
            @Valid @RequestBody OrderRequest req) {

        return service.update(id, req);
    }

    @PreAuthorize("hasAuthority('ORDER_DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}