package com.jie.saas.controller;

import com.jie.saas.api.dto.UserDTO;
import com.jie.saas.common.exception.BizException;
import com.jie.saas.common.exception.ErrorCode;
import com.jie.saas.common.result.Result;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
public class HelloController {

    @GetMapping("/hello")
    public Result<String> hello() {
        UserDTO dto = new UserDTO("test", "test@example.com");
        log.info("dto: {}", dto);
        return Result.success("Hello SaaS Platform!");
    }

    @GetMapping("/biz-error")
    public Result<String> bizError() {
        throw new BizException(ErrorCode.USER_NOT_FOUND);
    }

    @PostMapping("/validate")
    public Result<String> validate(@Valid @RequestBody UserDTO dto) {
        return Result.success("验证通过: " + dto.getUsername());
    }

    @GetMapping("/system-error")
    public Result<String> systemError() {
        throw new RuntimeException("模拟系统异常");
    }
}