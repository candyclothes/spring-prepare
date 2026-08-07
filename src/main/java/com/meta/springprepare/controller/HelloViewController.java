package com.meta.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloViewController {
    private static long visitCount = 0;
    String name = "임준혁";

    @GetMapping("static-hello")
    public String hello() {
        return "hello.html";
    }

    @GetMapping("html/redirect")
    public String htmlStatic() {
        return "redirect:/hello.html";
    }

    @GetMapping("html/template")
    public String htmlTemplate() {
        return "hi";
    }

    @GetMapping("html/dynamic")
    public String htmlDynamic(Model model) {
        visitCount++;
        model.addAttribute("visits", visitCount);
        model.addAttribute("name", name);
        return "hello-visit";
    }
}
