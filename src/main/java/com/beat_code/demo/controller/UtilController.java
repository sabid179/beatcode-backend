package com.beat_code.demo.controller;

import com.beat_code.demo.dto.UtilDTOs.SendEmailRequestDto;
import com.beat_code.demo.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/util")
@RequiredArgsConstructor
public class UtilController {

    private final EmailService emailService;

    @Value("${spring.mail.username}")
    private String supportEmail;

    @PostMapping("/send-email")
    public ResponseEntity<Map<String, Object>> sendEmailToAdmin(
            @RequestBody SendEmailRequestDto dto
            ) {
        emailService.send(
                supportEmail,
                "Got an Email from External",
                "Name: " + dto.getName() + ", Email: " + dto.getEmail() + ",\n"
                + "Message: " + dto.getMessage()
        );
        return ResponseEntity.ok(Map.of("status", "mail sent"));
    }
}
