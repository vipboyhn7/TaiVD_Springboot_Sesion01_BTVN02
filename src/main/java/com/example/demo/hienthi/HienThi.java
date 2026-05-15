package com.example.demo.hienthi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HienThi {
    @GetMapping("/sayhello")
    public String sayHello() {
        return "hello world";
    }

    @GetMapping("/student")
    public Student getStudent() {
        Student student = new Student("Nam", 23, "Hà Nội");
        return student;
    }
}
