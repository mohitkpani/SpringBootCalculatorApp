package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CalculatorController {

    @Autowired
    private CalculatorService calculatorService;

    // Serve the calculator page
    @RequestMapping("/")
    public String home() {
        return "home";
    }

    // Process calculation
    @PostMapping("/calculate")
    public String calculate(@RequestParam("num1") double num1,
                            @RequestParam("num2") double num2,
                            @RequestParam("operation") String operation,
                            Model model) {

        double result = 0;

        switch (operation) {

            case "add":
                result = calculatorService.add(num1, num2);
                break;

            case "sub":
                result = calculatorService.subtract(num1, num2);
                break;

            case "mul":
                result = calculatorService.multiply(num1, num2);
                break;

            case "div":
                if (num2 != 0) {
                    result = calculatorService.divide(num1, num2);
                } else {
                    model.addAttribute("error", "Division by zero is not allowed.");
                    model.addAttribute("num1", num1);
                    model.addAttribute("num2", num2);
                    return "result";
                }
                break;

            default:
                model.addAttribute("error", "Invalid operation.");
                return "result";
        }

        model.addAttribute("num1", num1);
        model.addAttribute("num2", num2);
        model.addAttribute("operation", operation);
        model.addAttribute("result", result);

        return "result";
    }
}