# Parking Management System

基于 **Vue 3 + Spring Boot + MySQL** 的停车管理系统（前后端分离）。提供车场/车位管理、车主与车辆管理、停车记录、计费与支付等功能，含示例数据。

## 目录结构

```
backend/   # Spring Boot 应用
frontend/  # Vue 3 + Vite 前端
docs/      # 需求与架构文档（parking-management-system-spec.md）
```

## 环境依赖

- Java 17+、Maven 3.9+
- Node.js 18+/20+、npm
- MySQL 8+（本地账户：root / 123123，数据库：parking_mgmt）

## 快速开始

### 1) 数据库

```bash
mysql -uroot -p123123 -e "CREATE DATABASE IF NOT EXISTS parking_mgmt CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
```

项目已包含示例数据（utf8mb4），若需重置可清库后重新运行后端以 `ddl-auto=update` 重建。

### 2) 后端

```bash
cd backend
mvn spring-boot:run "-Dspring-boot.run.profiles=dev"
# 运行后接口：http://localhost:8080/api/...
# Swagger: http://localhost:8080/swagger-ui.html
```

### 3) 前端

```bash
cd frontend
npm install
npm run dev -- --host --port 5173
# 访问：http://localhost:5173
# 登录页随便输入用户名即可进入（演示用本地 auth store）
```

### 示例账号/说明

- 登录：前端本地假登录，任意用户名（无后端鉴权）。
- 数据：已预置多条车场、车位、车主/车辆、月卡、停车记录、订单与支付示例。

## 主要功能点

- 车场/区域/车位：增删改查，车位状态展示（空闲/占用/预留/充电等）。
- 车主与车辆：基础档案管理，支持月卡绑定。
- 收费规则：按时长计费，基础时长免费、单位计费、封顶价。
- 停车记录：入场登记、出场计费、自动生成订单；支持部分支付、月卡优惠。
- 计费与支付：订单列表、支付登记（现金/微信/支付宝/刷卡/其他）。
- Swagger/OpenAPI：`/swagger-ui.html`

## 配置说明

- 数据源等配置：`backend/src/main/resources/application-dev.yml`
- 全局响应格式：`ApiResponse { code, message, data }`
- 跨域：后端已放开 CORS（WebConfig）

## 常用命令

```bash
# 后端构建
cd backend && mvn -DskipTests package

# 前端构建
cd frontend && npm run build
```

## 后续改进

- 接入真实鉴权（Spring Security + JWT），替换前端本地假登录。
- 完善异常处理与操作日志展示。
- 增加更多统计报表与导出能力。
