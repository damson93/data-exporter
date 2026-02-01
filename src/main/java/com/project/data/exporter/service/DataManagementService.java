package com.project.data.exporter.service;

import com.project.data.exporter.endpoints.protocol.CustomerDto;
import com.project.data.exporter.endpoints.protocol.OrderDto;
import com.project.data.exporter.mapper.DataMapper;
import com.project.data.exporter.repository.CustomerRepository;
import com.project.data.exporter.repository.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DataManagementService {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public Long createCustomer(CustomerDto request) {
        var customer = DataMapper.INSTANCE.map(request);
        return customerRepository.save(customer).getId();
    }

    @Transactional
    public Long createOrder(OrderDto request) {
        var customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + request.getCustomerId()));

        var order = DataMapper.INSTANCE.map(request);
        order.setCustomer(customer); //
        return orderRepository.save(order).getId();
    }

    @Transactional(readOnly = true)
    public Page<CustomerDto> getCustomersPage(Pageable pageable) {
        return customerRepository.findAll(pageable).map(DataMapper.INSTANCE::map);
    }

    @Transactional(readOnly = true)
    public Page<OrderDto> getOrdersPage(Pageable pageable) {
        return orderRepository.findAll(pageable).map(DataMapper.INSTANCE::map);
    }
}