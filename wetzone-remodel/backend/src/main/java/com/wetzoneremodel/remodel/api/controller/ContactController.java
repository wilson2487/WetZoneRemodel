package com.wetzoneremodel.remodel.api.controller;

import com.wetzoneremodel.remodel.api.dto.ContactRequest;
import com.wetzoneremodel.remodel.api.dto.ContactResponse;
import com.wetzoneremodel.remodel.service.ResendEmailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final ResendEmailService resendEmailService;

    public ContactController(ResendEmailService resendEmailService) {
        this.resendEmailService = resendEmailService;
    }

    @PostMapping
    public ResponseEntity<ContactResponse> submitInquiry(@Valid @RequestBody ContactRequest request) {
        // The Vue form's hidden website field is a honeypot. Return success to bots without sending mail.
        if (request.isSpam()) {
            return ResponseEntity.ok(new ContactResponse(true, "聯絡需求已送出。"));
        }

        resendEmailService.sendInquiry(request);
        return ResponseEntity.ok(new ContactResponse(true, "聯絡需求已送出。"));
    }
}
