# Rain图库 - 智能云图库管理平台

一个基于 Vue 3 + Spring Boot 构建的现代化图片管理系统，支持公共图库、私有空间和团队协作。

## 项目简介

Rain图库是一个功能完善的云端图片管理平台，为个人用户和企业团队提供高效的图片存储、检索和协作解决方案。

### 核心功能

**公共图库**
- 图片上传与分享
- 智能检索与分类
- 多维度筛选

**私有空间**
- 个人图片管理
- 批量操作
- 空间分析

**团队协作**
- 成员管理
- 权限控制
- 实时协同编辑

**管理后台**
- 内容审核
- 数据统计
- 系统配置

## 技术架构

### 后端技术栈

- **框架**: Spring Boot 3.x
- **数据库**: MySQL 8.0 + MyBatis-Plus
- **缓存**: Redis + Caffeine 多级缓存
- **存储**: 腾讯云 COS 对象存储
- **分库分表**: ShardingSphere
- **权限**: Sa-Token
- **实时通信**: WebSocket
- **并发**: Disruptor 无锁队列

### 前端技术栈

- **框架**: Vue 3 + TypeScript
- **构建工具**: Vite
- **UI 组件**: Ant Design Vue
- **状态管理**: Pinia
- **HTTP 客户端**: Axios
- **代码规范**: ESLint + Prettier

## 快速开始

### 环境要求

- JDK 17+
- Node.js 18+
- MySQL 8.0+
- Redis 7.0+

### 后端启动

```bash
cd zeyu-picture-backend
mvn clean install
mvn spring-boot:run
```

### 前端启动

```bash
cd zeyu-picture-frontend
npm install
npm run dev
```

访问 http://localhost:5173 查看应用

## 项目结构

```
zeyu-picture/
├── zeyu-picture-backend/     # 后端服务
│   ├── src/main/java/
│   │   └── com/zeyu/zeyupicturebackend/
│   │       ├── controller/   # 控制器层
│   │       ├── service/      # 业务逻辑层
│   │       ├── mapper/       # 数据访问层
│   │       ├── model/        # 数据模型
│   │       └── config/       # 配置类
│   └── src/main/resources/
│       ├── application.yml   # 应用配置
│       └── mapper/           # MyBatis XML
│
└── zeyu-picture-frontend/    # 前端应用
    ├── src/
    │   ├── views/            # 页面组件
    │   ├── components/       # 通用组件
    │   ├── api/              # API 接口
    │   ├── stores/           # 状态管理
    │   └── router/           # 路由配置
    └── public/               # 静态资源
```

## 核心特性

### 高性能缓存

采用 Redis + Caffeine 两级缓存架构，热点数据本地缓存命中率达 90%+，显著降低数据库压力。

### 分库分表

基于 ShardingSphere 实现水平分表，支持海量图片数据存储，单表数据量控制在千万级别。

### 实时协作

WebSocket 长连接 + Disruptor 队列，实现毫秒级的多人协同编辑，支持百人同时在线。

### 权限控制

基于 RBAC 模型的细粒度权限管理，支持空间级、资源级的灵活授权。

## 配置说明

### 数据库配置

修改 `application.yml` 中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/zeyu_picture
    username: your_username
    password: your_password
```

### 对象存储配置

配置腾讯云 COS 访问凭证：

```yaml
cos:
  secretId: your_secret_id
  secretKey: your_secret_key
  bucket: your_bucket_name
  region: your_region
```

### Redis 配置

```yaml
spring:
  redis:
    host: localhost
    port: 6379
    password: your_password
```

## 部署指南

### Docker 部署

```bash
# 构建镜像
docker build -t rain-picture-backend ./zeyu-picture-backend
docker build -t rain-picture-frontend ./zeyu-picture-frontend

# 启动容器
docker-compose up -d
```

### 传统部署

后端打包：
```bash
mvn clean package -DskipTests
java -jar target/zeyu-picture-backend.jar
```

前端构建：
```bash
npm run build
# 将 dist 目录部署到 Nginx
```

## 开发规范

- 遵循阿里巴巴 Java 开发手册
- 前端代码符合 Vue 3 官方风格指南
- Git 提交信息遵循 Conventional Commits 规范
- 接口文档使用 OpenAPI 3.0 标准

## 许可证

本项目采用 MIT 许可证，详见 LICENSE 文件。

## 联系方式

- 开发者：3135804887-ops
- 邮箱：3135804887@qq.com
- 项目地址：https://github.com/3135804887-ops/zeyu-picture

## 致谢

本项目基于开源项目 [yu-picture](https://github.com/liyupi/yu-picture) 进行二次开发，感谢原作者 [程序员鱼皮](https://yuyuanweb.feishu.cn/wiki/Abldw5WkjidySxkKxU2cQdAtnah) 的开源贡献。
