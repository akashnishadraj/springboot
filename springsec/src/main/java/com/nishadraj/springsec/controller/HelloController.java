package com.nishadraj.springsec.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public ResponseEntity<String>greet(HttpServletRequest request){
        return new ResponseEntity<>("Hello, How are you"+ request.getSession().getId(), HttpStatus.OK);
    }
    @GetMapping("/about")
    public ResponseEntity<String>about(HttpServletRequest request){
        return new ResponseEntity<>("This is about section."+ request.getSession().getId(),HttpStatus.OK);
    }
}
