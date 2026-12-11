package com.student.student.rest;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    public String print(){
        return "Hello World test";
    }
}
