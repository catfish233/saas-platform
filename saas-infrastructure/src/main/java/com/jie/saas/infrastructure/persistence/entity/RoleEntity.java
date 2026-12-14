package com.jie.saas.infrastructure.persistence.entity;

import com.jie.saas.common.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "sys_role",
       uniqueConstraints = @UniqueConstraint(columnNames = {"tenant_id", "code"}))
public class RoleEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false)
    private Long tenantId;

    @Column(nullable = false, length = 64)
    private String name;

    @Column(nullable = false, length = 64)
    private String code;

    @Column(length = 256)
    private String description;

    @Column(nullable = false, columnDefinition = "TINYINT")
    private Integer status = 1;
}