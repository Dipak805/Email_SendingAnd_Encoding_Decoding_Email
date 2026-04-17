package com.example.Email.controller;

import com.example.Email.dto.EmailRequestDTO;
import com.example.Email.services.EmailService;

import java.awt.PageAttributes.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "http://localhost:3000")
public class EmailController {

    @Autowired
    private EmailService emailService;

    // 1️⃣ Simple Text Email
    @PostMapping("/send-text")
    public String sendTextEmail(@RequestBody EmailRequestDTO dto) {
        emailService.sendSimpleEmail(dto);
        return "Text Email Sent Successfully";
    }

    // 2️⃣ Email with FILE attachment
    @PostMapping(value = "/send-file", consumes = {"multipart/form-data"})
    public String sendEmailWithFileAttachment(
            @ModelAttribute EmailRequestDTO dto,
            @RequestPart(value = "file", required = true) MultipartFile file) {

        emailService.sendEmailWithFileAttachment(dto, file);
        return "Email Sent Successfully with File Attachment";
    }

    // 3️⃣ Email with PLAIN TEXT as Base64 attachment
	/*
	 * @PostMapping("/send-text-attachment") public String
	 * sendEmailWithTextAttachment(@RequestBody EmailRequestDTO dto) {
	 * emailService.sendEmailWithTextAsBase64Attachment(dto); return
	 * "Email Sent Successfully with Text Attachment (Base64)"; }
	 */
	/*
	 * @PostMapping("/send-text-attachment") public String
	 * sendEmailWithTextAttachment(@RequestBody EmailRequestDTO dto) {
	 * emailService.sendEmailWithTextAsBase64Attachment(dto); return
	 * "Email Sent Successfully with Text Attachment"; } }
	 */
    @PostMapping(value = "/send-encoded-file", consumes = "multipart/form-data")
    public String sendEncodedFile(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String message,
            @RequestParam("file") String encodedContent
    ) {

        emailService.sendDecodedPdfAttachment(to, subject, message, encodedContent);

        return "PDF file sent successfully";
    }
}