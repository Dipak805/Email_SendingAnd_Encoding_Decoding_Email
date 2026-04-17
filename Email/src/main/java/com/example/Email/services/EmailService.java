package com.example.Email.services;

import com.example.Email.dto.EmailRequestDTO;
import com.example.Email.exception.EmailException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // 1️⃣ Send simple text email
    public void sendSimpleEmail(EmailRequestDTO dto) {
        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(dto.getTo());
            mail.setSubject(dto.getSubject());
            mail.setText(dto.getMessage());

            if (dto.getCc() != null && !dto.getCc().isEmpty()) {
                mail.setCc(dto.getCc());
            }
            if (dto.getBcc() != null && !dto.getBcc().isEmpty()) {
                mail.setBcc(dto.getBcc());
            }

            mailSender.send(mail);

        } catch (Exception e) {
            throw new EmailException("Failed to send simple email");
        }
    }

    // 2️⃣ Send email with FILE attachment
    public void sendEmailWithFileAttachment(EmailRequestDTO dto, MultipartFile file) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            helper.setTo(dto.getTo());
            helper.setSubject(dto.getSubject());
            helper.setText(dto.getMessage(), dto.isHtml());

            if (dto.getCc() != null && !dto.getCc().isEmpty()) {
                helper.setCc(dto.getCc());
            }
            if (dto.getBcc() != null && !dto.getBcc().isEmpty()) {
                helper.setBcc(dto.getBcc());
            }

            if (file != null && !file.isEmpty()) {
                helper.addAttachment(
                        file.getOriginalFilename(),
                        new ByteArrayResource(file.getBytes())
                );
            }

            mailSender.send(mimeMessage);

        } catch (MessagingException | java.io.IOException e) {
            throw new EmailException("Failed to send email with file attachment");
        }
    }

	/*
	 * // 3️⃣ Send email with PLAIN TEXT converted to Base64 file public void
	 * sendEmailWithTextAsBase64Attachment(EmailRequestDTO dto) { try { MimeMessage
	 * mimeMessage = mailSender.createMimeMessage(); MimeMessageHelper helper = new
	 * MimeMessageHelper(mimeMessage, true);
	 * 
	 * helper.setTo(dto.getTo()); helper.setSubject(dto.getSubject());
	 * helper.setText(dto.getMessage(), dto.isHtml());
	 * 
	 * if (dto.getCc() != null && !dto.getCc().isEmpty()) {
	 * helper.setCc(dto.getCc()); } if (dto.getBcc() != null &&
	 * !dto.getBcc().isEmpty()) { helper.setBcc(dto.getBcc()); }
	 * 
	 * // Encode plain text to Base64 String encodedText = Base64.getEncoder()
	 * .encodeToString(dto.getPlainTextAttachment().getBytes());
	 * 
	 * helper.addAttachment( "plain-text-base64.txt", new
	 * ByteArrayResource(encodedText.getBytes()) );
	 * 
	 * mailSender.send(mimeMessage);
	 * 
	 * } catch (MessagingException e) { throw new
	 * EmailException("Failed to send email with Base64 text attachment"); } }
	 */   
	/*
	 * public void sendEncodedTextAsFile(String to, String subject, String message,
	 * boolean html, String plainText) { try { MimeMessage mimeMessage =
	 * mailSender.createMimeMessage(); MimeMessageHelper helper = new
	 * MimeMessageHelper(mimeMessage, true);
	 * 
	 * helper.setTo(to); helper.setSubject(subject); helper.setText(message, html);
	 * 
	 * // 🔐 Encode text to Base64 String encodedText = Base64.getEncoder()
	 * .encodeToString(plainText.getBytes(StandardCharsets.UTF_8));
	 * 
	 * // Attach encoded data as TXT file helper.addAttachment( "encoded-data.txt",
	 * new ByteArrayResource(encodedText.getBytes(StandardCharsets.UTF_8)) );
	 * 
	 * // (Optional) If you want PDF instead of txt: //
	 * helper.addAttachment("encoded-data.pdf", // new
	 * ByteArrayResource(encodedText.getBytes(StandardCharsets.UTF_8)));
	 * 
	 * mailSender.send(mimeMessage);
	 * 
	 * } catch (Exception e) { throw new
	 * EmailException("Failed to send encoded text as file attachment"); } }
	 */    
	/*
	 * public void sendEncodedFileAsAttachment(String to, String subject, String
	 * message, String encodedContent) { try { MimeMessage mimeMessage =
	 * mailSender.createMimeMessage(); MimeMessageHelper helper = new
	 * MimeMessageHelper(mimeMessage, true);
	 * 
	 * helper.setTo(to); helper.setSubject(subject); helper.setText(message);
	 * 
	 * // 🚫 NO decoding — attach exactly as received helper.addAttachment(
	 * "encoded-file.pdf", // or encoded-file.txt new
	 * ByteArrayResource(encodedContent.getBytes(StandardCharsets.UTF_8)) );
	 * 
	 * mailSender.send(mimeMessage);
	 * 
	 * } catch (Exception e) { throw new
	 * EmailException("Failed to send encoded file"); } }
	 */
  
      public void sendDecodedPdfAttachment(String to,
                                             String subject,
                                             String message,
                                             String encodedContent) {
            try {
                MimeMessage mimeMessage = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

                helper.setTo(to);
                helper.setSubject(subject);
                helper.setText(message);

                // ✅ Decode Base64 string into real PDF bytes
                byte[] decodedBytes = Base64.getDecoder().decode(encodedContent);

                helper.addAttachment(
                        "file.pdf",
                        new ByteArrayResource(decodedBytes)
                );

                mailSender.send(mimeMessage);

            } catch (Exception e) {
                throw new RuntimeException("Failed to send decoded PDF file", e);
            }
        }
    }    
    


