package com.examly.springapp.controller;

import com.examly.springapp.dto.RegistrationRequest;
import com.examly.springapp.model.Registration;
import com.examly.springapp.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping
    public ResponseEntity<?> register(@RequestBody RegistrationRequest request) {

        Registration registration = registrationService.registerStudent(
                request.getStudentId(),
                request.getEventId()
        );

        return new ResponseEntity<>(registration, HttpStatus.CREATED);
    }

    @GetMapping("/students/{studentId}")
    public ResponseEntity<List<Registration>> getStudentRegistrations(
            @PathVariable String studentId) {

        return ResponseEntity.ok(
                registrationService.getStudentRegistrations(studentId)
        );
    }
}