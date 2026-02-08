package com.example.mailInterface.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.mailInterface.repository.MailRepository;
import com.example.mailInterface.service.MailService;
@RestController
@RequestMapping("/api")
public class mailInterfaceController {

    @Autowired
    private MailService mailService;

    @Autowired
    private MailRepository mailRepository;

    @GetMapping("/Test")
    public String mailInterface() {
        return "mailInterface Active Now";
    }


    @GetMapping("/mails")
    public ResponseEntity<List<String>> getAllMails() {
        List<String> emails = mailService.getAllMails();
        return ResponseEntity.ok(emails);
    }


    @PostMapping("/mails")
    public ResponseEntity<String> addMail(@RequestParam String email) {
        int rows = mailService.addMail(email);
        return ResponseEntity.ok("Added. Rows affected: " + rows);
    }

    @DeleteMapping("/mails")
    public ResponseEntity<String> deleteMailByEmail(@RequestParam String email) {
        int rows = mailService.deleteMailByEmail(email);
        return ResponseEntity.ok("Deleted. Rows affected: " + rows);
    }


}


