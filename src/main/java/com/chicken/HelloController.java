package com.chicken;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {

        return "Hello EveryOne!!!";
    }

    @GetMapping("/hello/request-query")
    public String helloQuery(@RequestParam String name) {
        return "Hello " + name + " you are welcome to my page!!!";
    }
}
