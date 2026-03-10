# 通用 Spring Boot 脚手架

基于 DDD（领域驱动设计）思想的通用 Spring Boot 2.x 多模块脚手架，快速构建企业级后端应用。

## 特性

- **DDD 分层架构**：bootstrap / web / application / facade / domain / infrastructure
- **插件化设计**：各功能模块独立封装，按需引入
- **内置权限体系**：认证、角色、数据权限一体化
- **通用 CRUD 支持**：减少重复代码
- **统一异常处理**：全局异常拦截与标准化响应
- **审计日志**：操作日志自动记录
- **中间件集成**：Redis、MyBatis、MQ、文件存储等

## 技术栈

- **框架**：Spring Boot 2.1.12.RELEASE
- **Java 版本**：Java 8
- **ORM**：MyBatis + MyBatis Spring Boot Starter
- **认证**：Spring Security + Token
- **缓存**：Redis（可选）
- **API 文档**：SpringDoc OpenAPI (Swagger)
- **数据库**：H2（示例）/ MySQL（生产）

## 模块说明

```
common-springboot-scaffold
├── common-scaffold-parent         # 父 POM，统一插件管理
├── common-scaffold-bom            # 版本仲裁，统一依赖版本
├── common-scaffold-common         # 通用模块：响应、异常、工具类
├── common-scaffold-core           # 核心模块：SPI、注解、上下文
├── common-scaffold-starter-web    # Web 封装：异常处理、统一响应
├── common-scaffold-starter-auth   # 认证授权：登录、权限、Token
├── common-scaffold-starter-log    # 日志：操作日志、审计日志
├── common-scaffold-starter-dataperm  # 数据权限：行级/列级权限
├── common-scaffold-starter-mybatis   # MyBatis 增强：通用 CRUD
├── common-scaffold-starter-redis     # Redis 封装：缓存操作
├── common-scaffold-starter-mq        # MQ 抽象：消息发布/订阅
├── common-scaffold-starter-io        # 文件存储：本地/OSS/七牛
├── common-scaffold-starter-threadpool # 线程池管理
├── common-scaffold-starter-monitor    # 监控指标
├── common-scaffold-starter-gateway    # 网关扩展
└── common-scaffold-samples            # 示例项目
```

## 快速开始

### 环境要求

- JDK 8+
- Maven 3.6.3+

### 编译安装

```bash
# 先编译安装到本地 Maven 仓库
mvn clean install
```

### 运行示例项目

```bash
cd common-scaffold-samples
mvn spring-boot:run
```

### 访问示例

启动成功后，访问以下地址：

| 资源 | 地址 |
|------|------|
| API 文档 | http://localhost:8080/swagger-ui.html |
| H2 控制台 | http://localhost:8080/h2-console |
| 示例接口 | http://localhost:8080/samples/user/listUsers |

**H2 控制台配置：**
- JDBC URL: `jdbc:h2:mem:scaffolddb`
- 用户名: `sa`
- 密码: (留空)

## 使用指南

### 1. 新建项目依赖

创建新的 Maven 项目，继承 `common-scaffold-parent`：

```xml
<parent>
    <groupId>com.common.scaffold</groupId>
    <artifactId>common-scaffold-parent</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</parent>
```

引入需要的 starter：

```xml
<dependencies>
    <!-- Web 基础 -->
    <dependency>
        <groupId>com.common.scaffold</groupId>
        <artifactId>common-scaffold-starter-web</artifactId>
    </dependency>

    <!-- 认证授权 -->
    <dependency>
        <groupId>com.common.scaffold</groupId>
        <artifactId>common-scaffold-starter-auth</artifactId>
    </dependency>

    <!-- MyBatis -->
    <dependency>
        <groupId>com.common.scaffold</groupId>
        <artifactId>common-scaffold-starter-mybatis</artifactId>
    </dependency>
</dependencies>
```

### 2. 配置文件

创建 `application.properties`：

```properties
# 应用配置
spring.application.name=my-app
server.port=8080

# 数据源配置
spring.datasource.url=jdbc:mysql://localhost:3306/my_db?useUnicode=true&characterEncoding=utf8
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=123456

# MyBatis 配置
mybatis.mapper-locations=classpath:mapper/*.xml
mybatis.type-aliases-package=com.myapp.model

# 认证配置
common.auth.enabled=true
common.auth.store-type=redis
common.auth.token-header=Authorization

# Redis 配置
spring.redis.host=localhost
spring.redis.port=6379
```

### 3. 创建业务代码

按标准分层创建代码：

| 层级 | 说明 | 示例 |
|------|------|------|
| Controller | Web 接口 | `UserController` |
| Service | 业务逻辑 | `UserService` |
| Mapper | 数据访问 | `UserMapper` |
| Model/DO | 数据对象 | `UserDO` |
| VO | 视图对象 | `UserVO` |
| Request | 请求对象 | `CreateUserHttpReq` |

**Controller 示例：**

```java
@Tag(name = "USER_MANAGE", description = "用户管理")
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Operation(summary = "user_get")
    @GetMapping("/getUser")
    public CommonResponse<UserVO> getUser(@RequestParam Long id) {
        UserVO user = userService.getUser(id);
        return CommonResponse.success(user);
    }

    @Operation(summary = "user_insert")
    @PostMapping("/createUser")
    public CommonResponse<UserVO> createUser(@RequestBody CreateUserHttpReq req) {
        UserVO user = userService.createUser(req);
        return CommonResponse.success(user);
    }
}
```

### 4. 使用注解

#### 权限注解

```java
@RequireLogin              // 要求登录
@RequireRole("ADMIN")      // 要求角色
@RequirePerm("user:add")   // 要求权限
@GetMapping("/admin")
public CommonResponse<Void> adminOnly() {
    return CommonResponse.success(null);
}
```

#### 访问限流

```java
@AccessRateLimit(limit = 10, windowSeconds = 60)
@GetMapping("/limited")
public CommonResponse<String> limited() {
    return CommonResponse.success("ok");
}
```

### 5. 统一响应

所有接口返回统一格式：

```json
{
    "success": true,
    "errorCode": null,
    "errorMessage": null,
    "data": { ... },
    "requestId": "...",
    "traceId": "..."
}
```

**成功响应：**
```java
return CommonResponse.success(data);
```

**失败响应：**
```java
throw new CommonException(ErrorCodeEnum.PARAM_ERROR, "参数错误");
```

## 配置说明

### 认证配置 (common.auth.*)

| 配置项 | 说明 | 默认值 |
|--------|------|--------|
| enabled | 是否启用认证 | true |
| enable-global-check | 是否全局检查 | false |
| store-type | Token 存储类型 (memory/redis/hybrid) | memory |
| token-header | Token 请求头 | Authorization |
| token-prefix | Token 前缀 | Bearer |
| token-expire-seconds | Token 过期时间(秒) | 7200 |
| exclude-paths | 排除路径列表 | - |

### 日志配置 (common.log.*)

| 配置项 | 说明 | 默认值 |
|--------|------|--------|
| enabled | 是否启用日志 | true |
| audit-enabled | 是否启用审计日志 | true |

### 数据权限配置 (common.dataperm.*)

| 配置项 | 说明 | 默认值 |
|--------|------|--------|
| enabled | 是否启用数据权限 | true |

## 示例项目说明

`common-scaffold-samples` 提供了完整的示例代码：

- `SamplePingController` - 简单的 Ping 接口
- `UserController` - 用户管理 CRUD 接口
- `UserService` - 用户业务逻辑
- `UserMapper` - 数据访问层
- 数据库初始化脚本 `schema.sql`

### 测试用户管理接口

```bash
# 获取用户列表
curl http://localhost:8080/samples/user/listUsers

# 获取指定用户
curl http://localhost:8080/samples/user/getUser?id=1

# 创建用户
curl -X POST http://localhost:8080/samples/user/createUser \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"123456","nickname":"测试用户"}'

# 更新用户
curl -X POST http://localhost:8080/samples/user/updateUser \
  -H "Content-Type: application/json" \
  -d '{"id":1,"nickname":"新昵称"}'

# 删除用户
curl -X POST "http://localhost:8080/samples/user/deleteUser?id=3"
```

## 开发规范

### 代码分层

| 模块 | 依赖 | 职责 |
|------|------|------|
| bootstrap | web, application | 启动入口、配置 |
| web | domain, infrastructure | Controller、VO、HttpRequest |
| application | facade, infrastructure | Facade 实现、事务编排 |
| facade | domain | RPC 接口、DTO |
| domain | - | 业务逻辑、CoreService、Manager 接口 |
| infrastructure | domain | Mapper、Manager 实现、外部集成 |

### 命名规范

| 类型 | 格式 | 示例 |
|------|------|------|
| Controller | 资源 + Controller | `UserController` |
| Service | 资源 + Service | `UserService` |
| Mapper | 资源 + Mapper | `UserMapper` |
| DO | 资源 + DO | `UserDO` |
| VO | 资源 + VO | `UserVO` |
| Request | 动作 + 资源 + HttpReq | `CreateUserHttpReq` |

### API 路径规范

```
/bossApi/{app}/{domain}/v1/{action}  # 后台管理
/wanApi/{app}/{domain}/v1/{action}   # 外网用户
/lanApi/{app}/{domain}/v1/{action}   # 内部调用
```

## 迁移到生产环境

1. **替换数据库**：H2 → MySQL，配置正确的数据源
2. **启用 Redis**：配置 Redis 连接，设置 `common.auth.store-type=redis`
3. **配置权限**：实现 `PermissionProvider` 接口
4. **添加监控**：引入 `starter-monitor`，配置 Prometheus
5. **配置日志**：配置 logback 或 log4j2
6. **设置环境**：区分 dev/test/prod 配置文件

## 常见问题

### 如何自定义全局异常处理？

```java
@RestControllerAdvice
public class CustomExceptionHandler extends GlobalExceptionHandler {
    // 覆盖或添加自定义异常处理
}
```

### 如何关闭某些 starter？

```properties
common.auth.enabled=false
common.dataperm.enabled=false
```

### 如何扩展 Token 存储？

实现 `TokenStore` 接口，注册为 Bean 即可覆盖默认实现。

## 许可证

Apache License 2.0

## 联系方式

如有问题或建议，请提交 Issue 或 Pull Request。
