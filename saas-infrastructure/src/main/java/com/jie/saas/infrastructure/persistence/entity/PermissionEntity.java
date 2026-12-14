package com.jie.saas.infrastructure.persistence.entity;

import com.jie.saas.common.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "sys_permission")
public class PermissionEntity extends BaseEntity {

    @Column(nullable = false, length = 64)
    private String name;

    @Column(nullable = false, length = 64, unique = true)
    private String code;

    @Column(nullable = false, columnDefinition = "TINYINT")
    private Integer type = 1;

    @Column(name = "parent_id")
    private Long parentId = 0L;

    @Column
    private Integer sort = 0;

    @Column(length = 256)
    private String path;

    @Column(length = 16)
    private String method;

    @Column(length = 64)
    private String icon;
}