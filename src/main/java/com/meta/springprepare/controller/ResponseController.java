package com.meta.springprepare.controller;

import com.meta.springprepare.entity.Star;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ResponseController {
    @GetMapping("response/json/string")
    @ResponseBody
    public String helloStringJson() {
        return "{\"name\":\"Meta\",\"age\":95}";
    }

    @GetMapping("response/json/class")
    @ResponseBody
    public Star helloClassJson() {
        return new Star("Meta", 30);
    }
}
