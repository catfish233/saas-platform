package com.jie.saas.infrastructure.persistence.entity;

import com.jie.saas.common.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "sys_user",
       uniqueConstraints = @UniqueConstraint(columnNames = {"tenant_id", "username"}))
public class UserEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false)
    private Long tenantId;

    @Column(nullable = false, length = 64)
    private String username;

    @Column(nullable = false, length = 128)
    private String password;

    @Column(length = 64)
    private String nickname;

    @Column(length = 128)
    private String email;

    @Column(length = 32)
    private String phone;

    @Column(length = 256)
    private String avatar;

    @Column(nullable = false, columnDefinition = "TINYINT")
    private Integer status = 1;
}