package com.example.calculator.controller;

import com.example.calculator.service.CalculatorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculator")
public class CalculatorRestController {

    private final CalculatorService service;

    // Constructor Injection
    public CalculatorRestController(CalculatorService service) {
        this.service = service;
    }

    // ADD
    @GetMapping("/add")
    public double add(@RequestParam double num1,
                      @RequestParam double num2) {
        return service.add(num1, num2);
    }

    // SUBTRACT
    @GetMapping("/subtract")
    public double subtract(@RequestParam double num1,
                           @RequestParam double num2) {
        return service.subtract(num1, num2);
    }

    // MULTIPLY
    @GetMapping("/multiply")
    public double multiply(@RequestParam double num1,
                           @RequestParam double num2) {
        return service.multiply(num1, num2);
    }

    // DIVIDE
    @GetMapping("/divide")
    public double divide(@RequestParam double num1,
                         @RequestParam double num2) {
        return service.divide(num1, num2);
    }
}