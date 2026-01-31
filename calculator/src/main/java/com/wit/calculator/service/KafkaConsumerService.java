package com.wit.calculator.service;

import com.wit.calculator.CalculatorService;
import com.wit.calculator.dto.CalculatorRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class KafkaConsumerService {

    @Autowired
    private CalculatorService calculatorService;

    @KafkaListener(topics = "calculator-topic", groupId = "calculator-group")
    public void consume(CalculatorRequestDTO request) {
        BigDecimal result = BigDecimal.ZERO;

        switch (request.getOperation()) {
            case "sum":
                result = calculatorService.sum(request.getA(), request.getB());
                break;
            case "sub":
                result = calculatorService.subtract(request.getA(), request.getB());
                break;
            case "mul":
                result = calculatorService.multiply(request.getA(), request.getB());
                break;
            case "div":
                result = calculatorService.divide(request.getA(), request.getB());
                break;
        }

        System.out.println("Cálculo recebido via Kafka: " + request.getOperation() + 
                           " de " + request.getA() + " e " + request.getB() + 
                           " | Resultado: " + result);
    }
}