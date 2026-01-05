# 博客系统后端

这是一个基于 Spring Boot 的博客系统后端，提供了完整的博客管理功能，包括用户管理、文章管理、分类管理、标签管理、评论管理、点赞和收藏功能。

## 目录结构

- [系统架构](#系统架构)
- [技术栈](#技术栈)
- [项目结构](#项目结构)
- [主要功能](#主要功能)
- [快速开始](#快速开始)
- [API文档与测试](#api文档与测试)
- [核心配置](#核心配置)
- [部署说明](#部署说明)
- [许可证](#许可证)

## 系统架构

### 架构图

```mermaid
flowchart TD
    A[客户端] -->|HTTP/HTTPS| B[Nginx 反向代理]
    B -->|负载均衡| C[Spring Boot 应用]
    C -->|ORM| D[MyBatis-Plus]
    D -->|操作数据库| E[MySQL 数据库]
    C -->|缓存| F[Redis 缓存]
    C -->|文件存储| G[MinIO/OSS]
    
    subgraph 应用层
        C1[控制器层 Controller]
        C2[服务层 Service]
        C3[数据访问层 Mapper]
        C --> C1
        C1 --> C2
        C2 --> C3
    end
    
    subgraph 数据层
        E1[用户表] E2[文章表] E3[分类表]
        E4[标签表] E5[评论表] E6[点赞表]
        E7[收藏表] E8[角色表] E9[权限表]
        D --> E1-E9
    end
```

### 核心流程

#### 用户登录流程
```mermaid
sequenceDiagram
    participant Client as 客户端
    participant Controller as 控制器层
    participant Service as 服务层
    participant DB as 数据库
    participant Redis as Redis缓存
    
    Client->>Controller: POST /api/user/login (username, password)
    Controller->>Service: login(username, password)
    Service->>DB: 查询用户信息
    DB-->>Service: 返回用户数据
    Service->>Service: 验证密码
    Service->>Redis: 生成并存储Token
    Service-->>Controller: 返回用户信息和Token
    Controller-->>Client: 200 OK { "token": "...", "user": {...} }
```

#### 文章创建流程
```mermaid
sequenceDiagram
    participant Client as 客户端
    participant Controller as 控制器层
    participant Service as 服务层
    participant DB as 数据库
    
    Client->>Controller: POST /api/article (articleData, Token)
    Controller->>Controller: 验证Token
    Controller->>Service: createArticle(articleData)
    Service->>DB: 插入文章数据
    DB-->>Service: 返回插入结果
    Service->>DB: 查询文章详情
    DB-->>Service: 返回文章数据
    Service-->>Controller: 返回文章信息
    Controller-->>Client: 200 OK { "article": {...} }
```

## 技术栈

- **框架**: Spring Boot 2.7.17
- **ORM 框架**: MyBatis-Plus
- **数据库**: MySQL
- **API 文档**: Swagger/OpenAPI 3.0
- **构建工具**: Maven
- **Java 版本**: 8+

## 项目结构

```
blog-backend/
├── src/
│   ├── main/
│   │   ├── java/com/blog/          # 主代码目录
│   │   │   ├── BlogApplication.java # 项目启动类
│   │   │   ├── config/             # 配置类
│   │   │   ├── controller/         # 控制器层
│   │   │   ├── dto/                # 数据传输对象
│   │   │   ├── entity/             # 实体类
│   │   │   ├── exception/          # 异常处理
│   │   │   ├── mapper/             # Mapper 接口
│   │   │   ├── service/            # 服务层
│   │   │   ├── utils/              # 工具类
│   │   │   └── vo/                 # 视图对象
│   │   └── resources/              # 资源目录
│   │       ├── application.properties # 应用配置
│   │       ├── mapper/             # MyBatis XML 文件
│   │       └── sql/                # SQL 脚本
│   └── test/                       # 测试类
└── pom.xml                         # Maven 配置
```

## 主要功能

- **用户管理**: 注册、登录、信息管理
- **文章管理**: 创建、更新、删除、列表、详情、分类查询
- **分类管理**: 创建、更新、删除、列表
- **标签管理**: 创建、更新、删除、列表
- **评论管理**: 添加、更新、删除、列表
- **点赞功能**: 点赞/取消点赞、状态检查
- **收藏功能**: 收藏/取消收藏、状态检查

## 快速开始

### 数据库配置

1. 创建数据库
```sql
CREATE DATABASE blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 导入 SQL 脚本
```bash
# 执行 src/main/resources/sql/create_tables.sql 文件
```

3. 配置数据库连接
在 `application.properties` 文件中配置：
```properties
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/blog?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=123456
```

### 运行项目

1. 开发环境：运行 `BlogApplication.java`
2. 命令行：`mvn spring-boot:run`

## API文档与测试

### Swagger文档
- 访问地址：`http://localhost:8080/swagger-ui.html`
- API规范：`http://localhost:8080/v3/api-docs`

### 默认账号

- **管理员账号**：用户名 `admin`，密码 `admin123`
- **测试账号**：用户名 `testuser`，密码 `test123`

### 主要API端点

| 功能模块 | 主要端点 |
|---------|---------|
| 用户管理 | POST /api/user/register<br>POST /api/user/login<br>GET /api/user/info |
| 文章管理 | POST /api/article<br>GET /api/article/list<br>GET /api/article/{id} |
| 分类管理 | POST /api/category<br>GET /api/category/list |
| 标签管理 | POST /api/tag<br>GET /api/tag/list |
| 评论管理 | POST /api/comment<br>GET /api/comment/list/article/{articleId} |
| 点赞管理 | POST /api/like<br>DELETE /api/like<br>GET /api/like/check |
| 收藏管理 | POST /api/collection<br>DELETE /api/collection<br>GET /api/collection/check |

### 统一响应格式

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

## 核心配置

```properties
# 应用基本配置
spring.application.name=blog-backend
server.port=8080

# 数据库配置
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/blog?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=123456

# MyBatis-Plus 配置
mybatis-plus.mapper-locations=classpath:mapper/*.xml
mybatis-plus.type-aliases-package=com.blog.entity
```

## 部署说明

### 开发环境
1. 克隆项目
2. 配置数据库连接
3. 导入 SQL 脚本
4. 运行 `BlogApplication.java`

### 生产环境
1. 构建项目：`mvn clean package -DskipTests`
2. 启动服务：`java -jar blog-backend.jar`
3. 推荐：使用 Nginx 配置反向代理和 SSL 证书

## 注意事项

1. 确保 MySQL 服务已启动
2. 首次运行前请先导入 SQL 脚本
3. JDK 版本需要 8 或以上
4. 生产环境请务必修改默认账号密码

## 许可证

MIT