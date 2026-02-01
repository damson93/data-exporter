package com.project.data.exporter.endpoints;

import com.project.data.exporter.endpoints.protocol.CustomerDto;
import com.project.data.exporter.endpoints.protocol.OrderDto;
import com.project.data.exporter.service.DataManagementService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class DataManagementController {

    private final DataManagementService dataService;

    @PostMapping("/api/v1/management/customers")
    @Operation(summary = "Add a new customer and return its internal database ID")
    public ResponseEntity<Long> addCustomer(@Valid @RequestBody CustomerDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dataService.createCustomer(request));
    }

    @Operation(summary = "Add a new order and return its internal database ID")
    @PostMapping("/api/v1/management/orders")
    public ResponseEntity<Long> addOrder(@Valid @RequestBody OrderDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dataService.createOrder(request));
    }

    @GetMapping("/api/v1/management/customers")
    @Operation(summary = "Get paginated list of customers")
    public ResponseEntity<Page<CustomerDto>> getCustomers(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(dataService.getCustomersPage(pageable));
    }

    @GetMapping("/api/v1/management/orders")
    @Operation(summary = "Get paginated list of orders")
    public ResponseEntity<Page<OrderDto>> getOrders(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(dataService.getOrdersPage(pageable));
    }
}