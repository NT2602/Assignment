package com.example.demo.repository;

import com.example.demo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    // Derived query (works, but may cause N+1 if you access customer/employee later)
    List<Order> findByCustomerCustomerId(Integer customerId);

    // JPQL + JOIN FETCH to avoid LazyInitialization/N+1
    @Query("""
                select o from Order o 
                join fetch o.customer c 
                join fetch o.employee e 
                where o.orderDate between :from and :to
           """)
    List<Order> findByOrdersWithDetailsBetween(
            @Param("from")LocalDateTime from,
            @Param("to") LocalDateTime to
            );

    @Query("""
        select o from Order o 
        join fetch o.customer c
        join fetch o.employee e
        where e.employeeId = :empId
        """)
    List<Order> findByEmployeeWithDetails(@Param("empId") Integer empId);
}
