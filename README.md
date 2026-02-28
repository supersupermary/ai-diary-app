# AI 日记应用

一个基于 Spring Boot + Vue3 的 AI 日记应用，支持任务管理、心情记录和思路感悟功能。

## 技术栈

### 前端
- Vue 3
- Element Plus
- Vue Router
- Vite

### 后端
- Spring Boot
- Spring Data JPA
- H2 Database (文件模式，数据持久化)

## 功能特性

- **任务管理**：创建、编辑、删除任务，支持状态筛选（待办、进行中、已完成）
- **心情记录**：记录心情内容、情绪标签和建议
- **思路感悟**：记录和管理思路感悟
- **数据持久化**：使用 H2 文件数据库，重启后数据不丢失

## 项目结构

```
ai-diary-app/
├── ai-diary-backend/          # 后端项目
│   ├── src/
│   │   └── main/
│   │       ├── java/com/aidiary/
│   │       │   ├── controller/    # 控制器层
│   │       │   ├── service/       # 服务层
│   │       │   ├── repository/    # 数据访问层
│   │       │   └── entity/       # 实体类
│   │       └── resources/
│   │           └── application.properties
│   └── pom.xml
└── ai-diary-frontend/         # 前端项目
    ├── src/
    │   ├── components/        # Vue 组件
    │   ├── router/           # 路由配置
    │   ├── App.vue
    │   └── main.js
    ├── package.json
    └── vite.config.js
```

## 快速开始

### 前端启动

```bash
cd ai-diary-frontend
npm install
npm run dev
```

前端服务运行在 http://localhost:5174/

### 后端启动

```bash
cd ai-diary-backend
mvn spring-boot:run
```

后端服务运行在 http://localhost:8081/

## API 接口

### 任务管理
- `GET /api/tasks` - 获取所有任务
- `GET /api/tasks/status/{status}` - 按状态获取任务
- `GET /api/tasks/{id}` - 获取指定任务
- `POST /api/tasks` - 创建任务
- `PUT /api/tasks/{id}` - 更新任务
- `DELETE /api/tasks/{id}` - 删除任务

### 心情记录
- `GET /api/moods` - 获取所有心情记录
- `POST /api/moods` - 创建心情记录
- `DELETE /api/moods/{id}` - 删除心情记录

### 思路感悟
- `GET /api/thoughts` - 获取所有感悟
- `GET /api/thoughts/{id}` - 获取指定感悟
- `POST /api/thoughts` - 创建感悟
- `PUT /api/thoughts/{id}` - 更新感悟
- `DELETE /api/thoughts/{id}` - 删除感悟

## 数据库

项目使用 H2 文件数据库，数据库文件位于 `ai-diary-backend/ai_diary_db.mv.db`。

数据库控制台：http://localhost:8081/h2-console

## 开发说明

### 前端开发
- 前端使用 Vite 作为构建工具
- 组件化开发，每个功能模块对应一个 Vue 组件
- 使用 Element Plus UI 组件库

### 后端开发
- 采用标准的 Spring Boot 分层架构
- Controller 层处理 HTTP 请求
- Service 层处理业务逻辑
- Repository 层操作数据库
- 使用 JPA 进行对象关系映射

## 许可证

MIT License