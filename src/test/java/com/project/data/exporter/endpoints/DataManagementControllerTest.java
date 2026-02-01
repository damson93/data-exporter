package com.project.data.exporter.endpoints;

import com.project.data.exporter.AbstractIntegrationTest;
import com.project.data.exporter.endpoints.protocol.CustomerDto;
import com.project.data.exporter.endpoints.protocol.OrderDto;
import com.project.data.exporter.repository.CustomerRepository;
import com.project.data.exporter.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class DataManagementControllerTest extends AbstractIntegrationTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Test
    void shouldCreateCustomer() throws Exception {
        // given
        var request = new CustomerDto();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setEmail("john.doe.test@example.com");
        request.setCity("London");
        request.setStreet("Baker Street");

        // when
        var response = mockMvc.perform(post("/api/v1/management/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        var customerId = Long.parseLong(response);

        // then
        var savedCustomer = customerRepository.findById(customerId);
        assertThat(savedCustomer).isPresent();
        assertThat(savedCustomer.get().getEmail()).isEqualTo("john.doe.test@example.com");
    }

    @Test
    void shouldCreateOrderForExistingCustomer() throws Exception {
        // given
        var existingCustomerId = 1L;

        var request = new OrderDto();
        request.setCustomerId(existingCustomerId);
        request.setCurrency("USD");
        request.setCustomerEmail("orders@example.com");
        request.setOrderCost(new BigDecimal("499.99"));
        request.setDeliveryCost(new BigDecimal("15.50"));
        request.setOrderStatus("PROCESSING");
        request.setCity("New York");

        // when
        var response = mockMvc.perform(post("/api/v1/management/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        var orderId = Long.parseLong(response);

        // then
        var savedOrder = orderRepository.findById(orderId);
        assertThat(savedOrder).isPresent();
        assertThat(savedOrder.get().getCustomer().getId()).isEqualTo(existingCustomerId);
        assertThat(savedOrder.get().getOrderCost()).isEqualByComparingTo("499.99");
    }
}