package com.psj.emailsender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("email")
public class EmailController {

    @Autowired
    private EmailServiceTest emailService;

    @PostMapping
    public ResponseEntity<String> sendEmail(@RequestBody Email email){

        return new ResponseEntity<>(
                emailService.sendEmail(email), HttpStatus.OK
        );

    }
}
