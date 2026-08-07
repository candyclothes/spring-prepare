package com.meta.springprepare.controller;

import lombok.extern.flogger.Flogger;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("hello/requset")
public class DataRequestController {
    @GetMapping("form/html")
    public String helloForm() {
            return "hello-request-form";
    }

    @GetMapping("star/{name}/age/{age}")
    @ResponseBody
    public String helloRequestPath(
            @PathVariable String name,
            @PathVariable int age) {
        return String.format("Hello, @PathVariable. <br> name = %s, age = %d", name, age);
    }

}
