package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/")
public class DemoController {
    
    @GetMapping
    public Map<String, Object> home() {
        return Map.of(k1:"message", v1:"Hello, World!");
    }

}
