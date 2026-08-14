package com.jie.saas.api.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class UserDTO {
  private Long id;

  @NotBlank(message = "用户名不能为空")
  private String username;

  private String email;

  public UserDTO(String username, String email) {
    this.username = username;
    this.email = email;
  }
}