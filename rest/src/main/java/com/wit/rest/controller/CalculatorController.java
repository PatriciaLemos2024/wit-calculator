package com.wit.rest.controller;


import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wit.calculator.CalculatorService;
import com.wit.calculator.dto.CalculatorRequestDTO;

@RestController
@RequestMapping("/calculator")
public class CalculatorController {

    private final CalculatorService calculatorService;
    
    @Autowired
    private KafkaTemplate<String, CalculatorRequestDTO> kafkaTemplate;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/sum")
    public BigDecimal sum(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
    	
    	CalculatorRequestDTO request = new CalculatorRequestDTO(a, b, "sum");
    	kafkaTemplate.send("calculator-topic", request);
       
    	return calculatorService.sum(a, b);
    }

    @GetMapping("/subtract")
    public BigDecimal subtract(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
    	
    	CalculatorRequestDTO request = new CalculatorRequestDTO(a, b, "subtract");
    	kafkaTemplate.send("calculator-topic", request);
       
    	return calculatorService.subtract(a, b);
    }

    @GetMapping("/multiply")
    public BigDecimal multiply(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
    	
    	CalculatorRequestDTO request = new CalculatorRequestDTO(a, b, "multiply");
    	kafkaTemplate.send("calculator-topic", request);
       
    	return calculatorService.multiply(a, b);
    }

    @GetMapping("/divide")
    public BigDecimal divide(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
    	
    	CalculatorRequestDTO request = new CalculatorRequestDTO(a, b, "divide");
    	kafkaTemplate.send("calculator-topic", request);
       
    	return calculatorService.divide(a, b);
    }
}
