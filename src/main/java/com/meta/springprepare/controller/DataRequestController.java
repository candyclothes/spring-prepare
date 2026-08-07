package com.meta.springprepare.controller;

import com.meta.springprepare.entity.Star;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("form/param/model")
    @ResponseBody
    public String helloRequestParam(@ModelAttribute Star star) {
        return String.format("Hello, @ModelAttribute. <br> name = %s, age = %d", star.getName(), star.getAge());
    }
}
