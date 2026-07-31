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
import com.example.demo.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;
    private final EmployeeRepository employeeRepo;

    @Override
    public OrderResponse create(OrderRequest request){
        Customer c = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));
        Employee e = employeeRepo.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        Order o = new Order();
        o.setCustomer(c);
        o.setEmployee(e);
        o.setOrderDate(request.getOrderDate() != null ? request.getOrderDate() : LocalDateTime.now());
        return map(orderRepo.save(o));
    }

    @Override
    public OrderResponse update(Integer id,OrderRequest req){
        Order o =  orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order Not Found"));

        Customer c = customerRepo.findById(req.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer Not Found"+ req.getCustomerId()));

        Employee e = employeeRepo.findById(req.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee Not Found"+  req.getEmployeeId()));

        o.setCustomer(c);
        o.setEmployee(e);
        if (req.getOrderDate() != null) {
            o.setOrderDate(req.getOrderDate());
        }

        return map(orderRepo.save(o));
    }

    @Override
    public void delete(Integer id){
        if(!orderRepo.existsById(id)){
            throw new RuntimeException("Order Not Found");
        }
        orderRepo.deleteById(id);
    }
    @Override
    public OrderResponse getById(Integer id){
        Order o = orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order Not Found"));
        return map(o);
    }
    @Override
    public List<OrderResponse> getAll(){
        return orderRepo.findAll().stream().map(this::map).toList();
    }

    @Override
    public List<OrderResponse> getByEmployeeId(Integer emplId){
        return orderRepo.findByEmployeeWithDetails(emplId).stream().map(this::map).toList();
    }

    @Override
    public List<OrderResponse> getBetween(LocalDateTime start, LocalDateTime end){
        return orderRepo.findByOrdersWithDetailsBetween(start,end).stream().map(this::map).toList();
    }

    private OrderResponse map(Order o){
        String empName = (o.getEmployee() != null)
                ? o.getEmployee().getFirstName() + " "+o.getEmployee().getLastName()
                : null;
        return new OrderResponse(
                o.getOrderId(),
                o.getOrderDate(),
                o.getCustomer() != null ? o.getCustomer().getCustomerId(): null,
                o.getCustomer() != null ? o.getCustomer().getCustomerName() : null,
                o.getEmployee() != null ? o.getEmployee().getEmployeeId() : null,
                empName
        );
    }
}
