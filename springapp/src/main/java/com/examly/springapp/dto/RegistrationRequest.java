package com.examly.springapp.dto;

import lombok.Data;

@Data
public class RegistrationRequest {
    private String studentId;
    private Long eventId;
}