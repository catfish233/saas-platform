package com.jie.saas.controller;

import com.jie.saas.api.dto.UserDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        UserDTO dto = new UserDTO("test", "test@example.com");
        log.info("dto: {}", dto);
        return "Hello SaaS Platform!";
    }
}