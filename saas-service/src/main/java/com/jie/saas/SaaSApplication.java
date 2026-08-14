package com.jie.saas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.jie.saas")  // 确保扫描所有子模块
public class SaaSApplication {
  public static void main(String[] args) {
    SpringApplication.run(SaaSApplication.class, args);
  }
}