package com.hcltech.weekly_assignment2;


import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.hcltech.weekly_assignment2.controller.OrderController;
import com.hcltech.weekly_assignment2.dto.OrderDTO;
import com.hcltech.weekly_assignment2.model.*;
import com.hcltech.weekly_assignment2.service.OrderService;

import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class WeeklyAssignment2ApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService service;

    @Autowired
    private ObjectMapper objectMapper;

    // 🔧 Common Test Data
    private Order getOrder() {
        User user = new User();
        user.setId(1L);
        user.setName("Ram");

        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");

        Order order = new Order();
        order.setId(1L);
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(2);

        return order;
    }

    private OrderDTO getDTO() {
        OrderDTO dto = new OrderDTO();
        dto.setUserId(1L);
        dto.setProductId(1L);
        dto.setQuantity(2);
        return dto;
    }

    // =========================
    // ✅ CRUD TESTS
    // =========================

    @Test
    void testCreateOrderSuccess() throws Exception {
        Mockito.when(service.createOrder(any())).thenReturn(getOrder());

        mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(getDTO())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testGetAllOrders() throws Exception {
        Mockito.when(service.getAllOrders()).thenReturn(List.of(getOrder()));

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void testGetOrderByIdSuccess() throws Exception {
        Mockito.when(service.getOrder(1L)).thenReturn(getOrder());

        mockMvc.perform(get("/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testGetOrderByIdNotFound() throws Exception {
        Mockito.when(service.getOrder(99L))
                .thenThrow(new RuntimeException("Order not found"));

        mockMvc.perform(get("/orders/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdateOrderSuccess() throws Exception {
        Mockito.when(service.updateOrder(eq(1L), any()))
                .thenReturn(getOrder());

        mockMvc.perform(put("/orders/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(getDTO())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testUpdateOrderNotFound() throws Exception {
        Mockito.when(service.updateOrder(eq(99L), any()))
                .thenThrow(new RuntimeException("Order not found"));

        mockMvc.perform(put("/orders/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(getDTO())))
                .andExpect(status().isNotFound());
    }

    @Test
    void testDeleteOrder() throws Exception {
        mockMvc.perform(delete("/orders/1"))
                .andExpect(status().isOk());
    }

    // =========================
    // ✅ VALIDATION TESTS
    // =========================

    @Test
    void testCreateOrderNullUser() throws Exception {
        OrderDTO dto = getDTO();
        dto.setUserId(null);

        mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testCreateOrderNullProduct() throws Exception {
        OrderDTO dto = getDTO();
        dto.setProductId(null);

        mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testCreateOrderInvalidQuantity() throws Exception {
        OrderDTO dto = getDTO();
        dto.setQuantity(0);

        mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testUpdateInvalidQuantity() throws Exception {
        OrderDTO dto = getDTO();
        dto.setQuantity(0);

        mockMvc.perform(put("/orders/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    // =========================
    // ✅ BUSINESS LOGIC TESTS
    // =========================

    @Test
    void testCreateOrderInvalidUser() throws Exception {
        Mockito.when(service.createOrder(any()))
                .thenThrow(new RuntimeException("User not found"));

        mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(getDTO())))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateOrderInvalidProduct() throws Exception {
        Mockito.when(service.createOrder(any()))
                .thenThrow(new RuntimeException("Product not found"));

        mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(getDTO())))
                .andExpect(status().isNotFound());
    }

    @Test
    void testGetOrdersByUser() throws Exception {
        Mockito.when(service.getAllOrders()).thenReturn(List.of(getOrder()));

        mockMvc.perform(get("/orders/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].user.id").value(1));
    }

    @Test
    void testGetOrdersByProduct() throws Exception {
        Mockito.when(service.getAllOrders()).thenReturn(List.of(getOrder()));

        mockMvc.perform(get("/orders/product/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].product.id").value(1));
    }
}