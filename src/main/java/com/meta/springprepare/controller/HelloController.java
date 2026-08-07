package com.meta.springmvc.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
    @GetMapping("api/hello")
    public String hello() {
        return "Hello World!";
    }

    @GetMapping("api/get")
    public String get() {
        return "Get Method 요청";
    }

    @PostMapping("api/post")
    public String post() {
        return "Post Method 요청";
    }

    @PutMapping("api/put")
    public String put() {
        return "Put Method 요청";
    }

    @DeleteMapping("api/delete")
    public String delete() {
        return "Delete Method 요청";
    }
}
