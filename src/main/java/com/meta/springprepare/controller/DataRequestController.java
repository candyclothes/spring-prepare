package com.meta.springprepare.controller;

import com.meta.springprepare.entity.Star;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("hello/request")
public class DataRequestController {
    @GetMapping("form/html")
    public String helloForm() {
            return "hello-request-form";
    }

    // PathVariable 방식의 URL 데이터 사용 방법
    // http://localhost:8080/hello/request/star/meta/age/22
    @GetMapping("star/{name}/age/{age}")
    @ResponseBody   //localhost:8080/api/boards/{board_id}/articles/{article_id}
    public String helloRequestPath(
            @PathVariable String name,
            @PathVariable int age) {
        return String.format("Hello, @PathVariable. <br> name = %s, age = %d", name, age);
    }

    // QueryString 방식의 URL 데이터 사용 방법
    // http://localhost:8080/hello/request/form/param?name=Hello&age=11
    @GetMapping("form/param")
    @ResponseBody
    public String helloRequestParam(
            @RequestParam String name,
            @RequestParam int age) {
        return String.format("Hello, @RequestParam. <br> name = %s, age = %d", name, age);
    }

    //QueryString 방식 POST 요청 사용 방법
    @PostMapping("form/param")
    @ResponseBody
    public  String helloPostRequestParam(
            @RequestParam String name,
            @RequestParam int age) {
        return String.format("Hello, @RequsetParam, <br> name = %s, age = %d", name, age);
    }

    //Model을 활용한 POST 요청 사용 방법
    @PostMapping("form/model")
    @ResponseBody
    public String helloRequestBodyForm(@ModelAttribute Star star) {
        return  String.format("Hello, @RequestParam, <br> name=%s, age=%d", star.getName(), star.getAge());
    }

    //Model을 활용한 GET 요청 사용 방법
    @GetMapping("form/param/model")
    @ResponseBody
    public String helloGetRequestBodyForm(@ModelAttribute Star star) {
        return  String.format("Hello, @RequestParam, <br> name=%s, age=%d", star.getName(), star.getAge());
    }

    @PostMapping("form/json")
    @ResponseBody
    public String helloPostRequestJson(@RequestBody Star star) {
        return  String.format("Hello, @RequestParam, <br> name=%s, age=%d", star.getName(), star.getAge());
    }

}
