---
name: "saas-context"
description: "Provides the full context of the saas-platform project including module structure, dependencies, current progress, and learning roadmap. Invoke when user asks about project status, wants to continue development, or needs a refresher on what has been built so far."
---

# SaaS Platform 项目上下文

## 项目基本信息

- **项目路径**: `D:\Coding\saas-platform`
- **技术栈**: Spring Boot 3.2.5, Java 17, Maven
- **项目类型**: 企业级多租户 SaaS 平台

## 多模块结构

```
saas-platform/
├── pom.xml                          # 父POM (继承 spring-boot-starter-parent 3.2.5)
├── saas-common/                     # 公共基础模块：实体基类、工具类、常量
│   ├── src/main/java/com/jie/saas/common/model/BaseEntity.java
│   └── pom.xml
├── saas-api/                        # API契约模块：DTO、VO、枚举定义
│   ├── src/main/java/com/jie/saas/api/dto/UserDTO.java
│   └── pom.xml
├── saas-infrastructure/             # 基础设施模块：第三方集成、中间件封装
│   ├── src/main/java/com/jie/saas/infrastructure/config/InfrastructureAutoConfiguration.java
│   └── pom.xml
└── saas-service/                    # SaaS核心业务服务模块（启动入口）
    ├── src/main/java/com/jie/saas/SaaSApplication.java
    ├── src/main/java/com/jie/saas/controller/HelloController.java
    ├── src/main/resources/application.yaml
    ├── src/main/resources/saas-service.yaml
    └── pom.xml
```

## 当前模块依赖关系

- **父 POM**: `saas-platform` 继承 `spring-boot-starter-parent:3.2.5`
- **saas-common**: 无内部依赖，提供 `BaseEntity` (JPA `@MappedSuperclass`)、工具类
- **saas-api**: 依赖 `saas-common`，提供 `UserDTO` (含 `@NotBlank` 校验)
- **saas-infrastructure**: 依赖 `saas-common`，含 `InfrastructureAutoConfiguration`
- **saas-service**: 依赖 `saas-api`，间接依赖 `saas-common`；包含 `spring-boot-starter-web`, `validation`, `aop`, `actuator`, `data-jpa`

> ⚠️ **注意**: 父 POM 中 `saas-common`/`saas-api`/`saas-infrastructure` 的模块声明当前被注释掉了，只有 `saas-service` 被激活。`saas-service/pom.xml` 中通过直接依赖 `saas-api` 引用了 api 模块。

## 关键修复历史

1. **父 POM 缺少 modelVersion** → 已修复，添加了 `<modelVersion>4.0.0</modelVersion>`
2. **数据源自动配置失败** → 已临时排除 `DataSourceAutoConfiguration` 和 `HibernateJpaAutoConfiguration`，应用可正常启动
3. **应用启动成功** → `SaaSApplication` 在 8080 端口运行，context-path 为 `/api`

## 当前运行状态

- **服务地址**: `http://localhost:8080/api`
- **健康检查**: `http://localhost:8080/api/actuator/health`
- **可用接口**:
  - `GET /api/hello` → `Hello SaaS Platform!` (Status 200)

## application.yaml 关键配置

```yaml
spring:
  application:
    name: saas-service
  autoconfigure:
    exclude:
      - org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
      - org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration
  jackson:
    date-format: yyyy-MM-dd HH:mm:ss
    time-zone: Asia/Shanghai
    default-property-inclusion: non_null

server:
  port: ${SERVER_PORT:8080}
  servlet:
    context-path: /api

logging:
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] [%X{traceId}] %-5level %logger{36} - %msg%n"
```

## 6阶段学习计划（待执行）

### 阶段1: 基础设施加固（4-5天）
- [ ] 恢复父 POM 模块声明 + 打通子模块依赖
- [ ] 实现统一响应体 `Result<T>`
- [ ] 实现全局异常处理 `GlobalExceptionHandler`
- [ ] 实现业务异常 `BizException` + 错误码枚举
- [ ] 实现 traceId 过滤器 + MDC 日志
- [ ] 实现日志切面 `@OperationLog`
- [ ] 改造 `HelloController` 使用统一响应体

### 阶段2: 数据层实战（7-8天）
- [ ] 启用 MySQL 连接 + 配置数据源
- [ ] Flyway/Liquibase 数据库版本管理
- [ ] 多租户数据模型设计（共享库 + tenant_id）
- [ ] JPA Repository 分页/条件查询
- [ ] MapStruct DO ↔ DTO 转换
- [ ] Redis 缓存层（Cache Aside）
- [ ] 多租户拦截器
- [ ] Repository 单元测试

### 阶段3: 核心业务开发（7-8天）
- [ ] 用户注册/登录（BCrypt + DTO 校验分组）
- [ ] JWT Token 生成与验证
- [ ] Sa-Token 集成（会话管理 + 权限注解）
- [ ] RBAC 权限模型
- [ ] 自定义权限注解 `@RequirePermission`
- [ ] 租户管理 CRUD
- [ ] Service 层单元测试

### 阶段4: 微服务与云原生（7-8天）
- [ ] 拆分微服务：user-service / order-service / notification-service
- [ ] Nacos 注册中心 + 配置中心
- [ ] Spring Cloud Gateway 网关
- [ ] OpenFeign + 熔断降级
- [ ] 网关鉴权
- [ ] Dockerfile 多阶段构建
- [ ] docker-compose 一键编排

### 阶段5: 分布式与进阶特性（7-8天）
- [ ] RabbitMQ 异步消息
- [ ] Redisson 分布式锁
- [ ] Prometheus + Grafana 监控
- [ ] SkyWalking 链路追踪
- [ ] Seata 分布式事务
- [ ] Sentinel 接口限流

### 阶段6: 实战打磨（5-6天）
- [ ] 单元测试覆盖率 > 80%
- [ ] SpringDoc/Swagger 接口文档
- [ ] GitHub Actions CI/CD
- [ ] JMeter/k6 性能压测
- [ ] 架构文档撰写
- [ ] Code Review 自我审查

## 关键文件路径速查

| 文件 | 路径 |
|------|------|
| 启动类 | `saas-service/src/main/java/com/jie/saas/SaaSApplication.java` |
| 父 POM | `pom.xml` |
| Service POM | `saas-service/pom.xml` |
| 主配置 | `saas-service/src/main/resources/application.yaml` |
| 自定义配置 | `saas-service/src/main/resources/saas-service.yaml` |
| BaseEntity | `saas-common/src/main/java/com/jie/saas/common/model/BaseEntity.java` |
| UserDTO | `saas-api/src/main/java/com/jie/saas/api/dto/UserDTO.java` |
| HelloController | `saas-service/src/main/java/com/jie/saas/controller/HelloController.java` |