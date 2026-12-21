package com.euprava.fakultet_service.controller;

import com.euprava.fakultet_service.dto.ExamRegistrationRequest;
import com.euprava.fakultet_service.dto.ExamRegistrationResponse;
import com.euprava.fakultet_service.service.ExamRegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exam-registrations")
public class ExamRegistrationController {

    private final ExamRegistrationService examRegistrationService;

    public ExamRegistrationController(ExamRegistrationService examRegistrationService){
        this.examRegistrationService = examRegistrationService;
    }

    @PostMapping
    public ResponseEntity<ExamRegistrationResponse> registerExam(
            @RequestBody ExamRegistrationRequest request){
        ExamRegistrationResponse response =
                examRegistrationService.registarExam(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
