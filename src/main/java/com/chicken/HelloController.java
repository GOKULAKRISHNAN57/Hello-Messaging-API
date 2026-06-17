package com.chicken;

import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/hello/{name}")
    public String helloParam(@PathVariable String name) {
        return "Hello " + name + " !!!";
    }

    @PostMapping("/hello/post")
    public String helloPost(@RequestBody User_DTO user_DTO) {
        return "Hello " + user_DTO.getFirstName() + " from BridgeLabz";
    }
}
