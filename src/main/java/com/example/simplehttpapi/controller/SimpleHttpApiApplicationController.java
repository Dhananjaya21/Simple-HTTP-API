package com.example.simplehttpapi.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
@RestController
public class SimpleHttpApiApplicationController {
    @GetMapping("/hello-world")
    public ResponseEntity<Map<String, String>> helloWorld(
            @RequestParam(required = false) String name) {

        if (name == null || name.trim().isEmpty()) {
            return invalidInput();
        }

        char firstChar = Character.toLowerCase(name.charAt(0));

        if (firstChar < 'a' || firstChar > 'z') {
            return invalidInput();
        }

        if (firstChar <= 'm') {
            String capitalized =
                    Character.toUpperCase(name.charAt(0)) + name.substring(1);
            return ResponseEntity.ok(
                    Map.of("message", "Hello " + capitalized)
            );
        }

        return invalidInput();
    }

    private ResponseEntity<Map<String, String>> invalidInput() {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Invalid Input"));
    }
}
