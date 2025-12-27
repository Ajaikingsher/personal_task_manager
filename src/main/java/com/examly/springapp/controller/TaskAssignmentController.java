package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<String> getAssignmentsByUserId(@PathVariable Long userId) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
            .body("No assignments found for user id: " + userId);
    }
}
