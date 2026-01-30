package com.wit.rest.controller;

import com.wit.calculator.CalculatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;
import jakarta.servlet.ServletException;

@WebMvcTest(CalculatorController.class)
class CalculatorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CalculatorService calculatorService;

    @Test
    void testSumEndpoint() throws Exception {
        when(calculatorService.sum(new BigDecimal("2"), new BigDecimal("3")))
                .thenReturn(new BigDecimal("5"));

        mockMvc.perform(get("/calculator/sum")
                        .param("a", "2")
                        .param("b", "3"))
                .andExpect(status().isOk())
                .andExpect(content().string("5"));
    }

    @Test
    void testSubtractEndpoint() throws Exception {
        when(calculatorService.subtract(new BigDecimal("10"), new BigDecimal("4")))
                .thenReturn(new BigDecimal("6"));

        mockMvc.perform(get("/calculator/subtract")
                        .param("a", "10")
                        .param("b", "4"))
                .andExpect(status().isOk())
                .andExpect(content().string("6"));
    }

    @Test
    void testMultiplyEndpoint() throws Exception {
        when(calculatorService.multiply(new BigDecimal("6"), new BigDecimal("7")))
                .thenReturn(new BigDecimal("42"));

        mockMvc.perform(get("/calculator/multiply")
                        .param("a", "6")
                        .param("b", "7"))
                .andExpect(status().isOk())
                .andExpect(content().string("42"));
    }

    @Test
    void testDivideEndpoint() throws Exception {
        when(calculatorService.divide(new BigDecimal("20"), new BigDecimal("4")))
                .thenReturn(new BigDecimal("5"));

        mockMvc.perform(get("/calculator/divide")
                        .param("a", "20")
                        .param("b", "4"))
                .andExpect(status().isOk())
                .andExpect(content().string("5"));
    }

    @Test
    void testDivideByZero() throws Exception {
        doThrow(new IllegalArgumentException("Cannot divide by zero"))
                .when(calculatorService).divide(new BigDecimal("5"), BigDecimal.ZERO);
        
        assertThrows(ServletException.class, () -> {
        mockMvc.perform(get("/calculator/divide")
                        .param("a", "5")
                        .param("b", "0"))
                .andExpect(status().isInternalServerError());
        });
    }
}
