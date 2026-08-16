# SaaS Platform

企业级多租户 SaaS 平台后端服务，基于 Spring Boot 3.x + Java 17 构建，采用 Maven 多模块架构。

---

## 技术栈

| 层级 | 技术 |
|------|------|
| 基础框架 | Spring Boot 3.2.5 |
| JDK | Java 17 |
| 构建工具 | Maven |
| 数据访问 | Spring Data JPA（待启用） |
| 缓存 | Redis（待集成） |
| 消息队列 | RabbitMQ（待集成） |
| 注册中心 | Nacos（待集成） |
| 网关 | Spring Cloud Gateway（待集成） |
| 监控 | Prometheus + Grafana（待集成） |
| 链路追踪 | SkyWalking（待集成） |

---

## 项目结构

```
saas-platform/
├── pom.xml                          # 父 POM，统一管理依赖版本
├── saas-common/                     # 公共基础模块
│   ├── model/BaseEntity.java        # JPA 实体基类
│   ├── result/Result.java           # 统一响应体
│   ├── exception/                   # 异常体系
│   │   ├── BizException.java
│   │   └── ErrorCode.java
│   └── constant/CommonConstant.java # 全局常量
├── saas-api/                        # API 契约模块
│   └── dto/UserDTO.java             # 用户 DTO
├── saas-infrastructure/             # 基础设施模块
│   ├── config/                      # 自动配置类
│   └── aspect/OperationLogAspect.java # AOP 操作日志
└── saas-service/                    # 核心业务服务（启动入口）
    ├── SaaSApplication.java
    ├── controller/HelloController.java
    ├── exception/GlobalExceptionHandler.java
    ├── filter/TraceIdFilter.java
    └── resources/application.yaml
```

### 模块依赖关系

```
saas-service
    ├── saas-api
    │   └── saas-common
    ├── saas-infrastructure
    │   └── saas-common
    └── saas-common（间接）
```

---

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0（阶段 2 启用）

### 编译运行

```bash
# 编译全部模块
./mvnw clean install -DskipTests

# 启动服务
./mvnw spring-boot:run -pl saas-service
```

服务启动后访问：
- 健康检查：`http://localhost:8080/api/actuator/health`
- Hello 接口：`http://localhost:8080/api/hello`

---

## 已实现功能

### 阶段 1：基础设施加固 ✅

| 功能 | 说明 |
|------|------|
| 统一响应体 | `Result<T>` 泛型封装，支持 `success`/`error` 工厂方法 |
| 业务异常体系 | `BizException` + `ErrorCode` 枚举，模块化管理错误码 |
| 全局异常处理 | 覆盖业务异常、参数校验、404/405、系统异常 6 种场景 |
| TraceId 链路追踪 | `TraceIdFilter` + MDC，请求全链路自动注入 traceId |
| AOP 操作日志 | `OperationLogAspect` 自动记录 Controller 方法调用、耗时 |
| 多模块 Maven | 4 模块分层，依赖清晰，版本统一管理 |

### 接口清单

| 方法 | 路径 | 用途 |
|------|------|------|
| GET | `/api/hello` | 正常请求测试 |
| GET | `/api/biz-error` | 业务异常测试 |
| POST | `/api/validate` | 参数校验测试 |
| GET | `/api/system-error` | 系统异常测试 |

### 响应示例

```json
{
  "code": 200,
  "msg": "success",
  "data": "Hello SaaS Platform!",
  "timestamp": "2026-08-15T00:19:57.2124446"
}
```

---

## 开发路线图

- [x] 阶段 1：基础设施加固（统一响应、异常、日志、AOP）
- [ ] 阶段 2：数据层实战（MySQL、Flyway、多租户、JPA、Redis）
- [ ] 阶段 3：核心业务开发（认证、JWT、RBAC、租户管理）
- [ ] 阶段 4：微服务与云原生（Nacos、Gateway、Feign、Docker）
- [ ] 阶段 5：分布式进阶（MQ、分布式锁、监控、链路追踪）
- [ ] 阶段 6：实战打磨（测试、文档、CI/CD、压测）

---

## 核心设计

### 错误码规范

| 区间 | 模块 |
|------|------|
| 200 | 成功 |
| 400-405 | HTTP 标准错误 |
| 500/503 | 系统错误 |
| 1001-1003 | 通用参数错误 |
| 2001-2004 | 用户模块 |
| 3001-3002 | 租户模块 |
| 4001-4002 | 限流/降级 |

### TraceId 传递

```
请求 → TraceIdFilter(生成/绑定) → Controller → Service → DAO
         ↓                              ↓
    响应头 X-Trace-Id              MDC 日志 [%X{traceId}]
```

---

## License

MIT