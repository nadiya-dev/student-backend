package com.student.student.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
   @GetMapping("/data")
    public String print(){
        return "Hello World test";
    }
}
