package pe.edu.upeu.api_orders.controller;


import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import pe.edu.upeu.api_orders.model.Order;
import pe.edu.upeu.api_orders.service.OrderService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService service;

    @Autowired
    private tools.jackson.databind.ObjectMapper objectMapper;

    @Test
    void createOrder() throws Exception {

        Order order = new Order();
        order.setId(1L);
        order.setCustomer("Juan");
        order.setAmount(1200.0);

        when(service.createOrder(order)).thenReturn(order);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(order)))
                .andExpect(status().isCreated());
    }

    @Test
    void getOrders() throws Exception {

        Order order = new Order();
        order.setId(1L);
        order.setCustomer("Juan");
        order.setAmount(1200.0);

        when(service.getAllOrders()).thenReturn(Arrays.asList(order));

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk());
    }
}