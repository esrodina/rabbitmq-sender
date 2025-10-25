package com.example.rabbitmq.rabbitmq_sender.controller;

import com.example.rabbitmq.rabbitmq_sender.service.MessageSender;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@org.springframework.stereotype.Controller
@RequestMapping("/")
@RestController
@Slf4j
public class Controller {

    @Autowired
    private MessageSender messageSender;

    @PostMapping("/send")
    public ResponseEntity<?> send(@RequestBody String text) {
        if (text.isBlank()) return  new ResponseEntity<>(HttpStatusCode.valueOf(400));
        messageSender.send(text);
        return new ResponseEntity<>(HttpStatusCode.valueOf(200));
    }
}
