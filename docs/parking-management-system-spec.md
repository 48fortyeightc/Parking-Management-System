# 停车管理系统 Parking Management System 需求与架构文档

> 技术栈：前端 Vue3，后端 Spring Boot，数据库 MySQL  
> 数据库账号：`root`，密码：`123123`（仅限本地开发环境）

---

## 一、需求文档（草稿）

### 1. 项目概述

- 项目名称：Parking Management System 停车管理系统  
- 技术栈：前端 Vue3，后端 Spring Boot，数据库 MySQL  
- 使用场景：小区 / 写字楼 / 商业停车场的车位管理、车辆进出管理、收费及统计。

### 2. 角色与权限

- 系统管理员（Admin）  
  - 管理用户与角色、基础参数（收费规则、车场信息等）。  
  - 查看全局运营数据报表。

- 停车场管理员 / 运营人员（Operator）  
  - 管理车位、车位分区、长期车 / 月卡用户。  
  - 处理车辆进出、费用结算、异常订单。

- 车主用户（Car Owner，后期可扩展为小程序 / APP）  
  - 查询车位状态、查看自己的停车记录和账单。  
  - 预定车位（如有预定功能）、在线支付（后续扩展）。

### 3. 功能需求

#### 3.1 登录与账号管理

- 支持用户名 + 密码登录，后续可扩展验证码 / 短信登录。  
- 基于角色的权限控制（RBAC），不同角色看到不同菜单。  
- 管理员可创建、编辑、停用用户账号，分配角色。

#### 3.2 停车场与车位管理

- 停车场信息管理：  
  - 车场名称、地址、总车位数、楼层 / 区域信息等。  
- 车位管理：  
  - 按楼层 / 区域划分车位，设置车位编号、类型（普通、VIP、充电车位等）。  
  - 车位状态：空闲、已占用、预留、维修中等。  
  - 支持批量导入车位（后期可做 Excel 导入）。

#### 3.3 车辆与车主管理

- 车主档案管理：  
  - 车主姓名、联系方式、车牌号（支持一车多牌 / 多车多牌）。  
- 长期车 / 月卡管理：  
  - 绑定车主与车位或车场，设置生效时间、到期时间。  
  - 月卡到期提醒，支持续费。

#### 3.4 车辆进出场管理

- 入口 / 出口登记（先做「人工登记」版本，后续可扩展摄像头识别）：  
  - 入口登记：记录车牌号、入场时间、入场通道、操作人。  
  - 出口登记：根据车牌 / 车牌 + 流水号查找入场记录，计算应收费用。  
- 支持异常处理：  
  - 无入场记录但出场（补录入场信息）。  
  - 临时修改车牌、车牌识别错误纠正（后期扩展）。

#### 3.5 收费与支付管理

- 收费规则配置：  
  - 不同车场 / 不同时段收费（如首小时多少，之后按每小时计费，封顶价）。  
  - 区分临时车、月卡车（临时车收费，月卡车免或优惠）。  
- 计费功能：  
  - 根据入场时间、出场时间和收费规则自动计算应收费用。  
  - 支持手动调整费用（需记录调整原因与操作人）。  
- 支付记录：  
  - 记录支付方式（现金、微信、支付宝、刷卡、其他）。  
  - 支付时间、操作人、对应停车记录。  
  - 支持退款 / 作废（需记录操作日志）。

#### 3.6 查询与报表统计

- 停车记录查询：  
  - 按车牌号、时间区间、车主、收费状态等条件查询。  
- 收入统计：  
  - 按日 / 周 / 月统计停车收入。  
  - 按车场 / 区域 / 收费类型统计收入。  
- 车位使用率分析：  
  - 按车场 / 区域统计车位使用率、峰值时段。

#### 3.7 系统配置与日志

- 系统参数：  
  - 时间格式、货币单位、分页大小、系统名称 / logo 等。  
- 操作日志：  
  - 记录用户登录、主要数据增删改、收费调整等关键操作。  
- 安全策略：  
  - 登录失败锁定（简单版本可以先留为配置项 / 后期扩展）。

### 4. 非功能需求

- 性能：  
  - 支持至少 1–2 个停车场、合计 5,000–10,000 车位规模的数据量。  
  - 查询列表分页响应时间（常规条件）控制在 3 秒以内。  
- 安全：  
  - 密码加密存储（如 BCrypt）。  
  - 后端接口统一鉴权、校验权限。  
- 可用性：  
  - Web 管理端支持主流 PC 浏览器（Chrome / Edge 等）。  
- 可扩展性：  
  - 预留对接第三方车牌识别、线上支付（微信 / 支付宝）的接口能力。  
- 可维护性：  
  - 前后端分离，规范 API 文档（Swagger / OpenAPI）。

---

## 二、架构设计文档（草稿）

### 1. 整体架构设计

- 架构模式：前后端分离的三层架构。  
- 前端：Vue3 + Vue Router + 状态管理（Pinia 或 Vuex），使用 Axios 调用 REST API。  
- 后端：Spring Boot（Spring Web、Spring Security、Spring Data JPA / MyBatis），提供 RESTful API。  
- 数据库：MySQL，使用 InnoDB 引擎，UTF-8 编码。  
- 部署：  
  - 前端打包为静态资源，部署在 Nginx 或 Spring Boot 静态目录。  
  - 后端 Spring Boot 独立服务。  
  - MySQL 单机（初期），后期可扩展主从 / 读写分离。

### 2. 后端模块划分（按包划分）

> 实际项目中可以先使用一个 Spring Boot 工程，在 `src/main/java` 中按 package 划分模块。

- `auth` 认证与权限模块  
  - 用户、角色、权限（菜单 / 接口粒度）。  
  - 登录认证、JWT 令牌、权限校验。

- `parkinglot` 停车场与车位模块  
  - 停车场信息、区域、车位管理。

- `vehicle` 车辆与车主管理模块  
  - 车主信息、车牌信息、月卡 / 长期车管理。

- `record` 车辆进出与停车记录模块  
  - 入场记录、出场记录、停车订单。

- `billing` 计费与支付模块  
  - 收费规则、计费算法、支付记录。

- `report` 统计报表模块  
  - 收入统计、车位使用率分析。

- `system` 系统配置与操作日志模块。

### 3. 数据库设计（核心表草案）

> 建议数据库名：`parking_mgmt`（开发环境），账号：`root`，密码：`123123`。

#### 3.1 用户与权限相关

- `sys_user` 用户信息  
  - 字段示例：`id`，`username`，`password`，`nickname`，`status`，`create_time`，`update_time` 等。

- `sys_role` 角色信息  
  - 字段示例：`id`，`role_code`，`role_name`，`description`，`create_time`。

- `sys_user_role` 用户-角色关联  
  - 字段示例：`id`，`user_id`，`role_id`。

- `sys_menu` 菜单 / 权限点  
  - 字段示例：`id`，`name`，`path`，`component`，`icon`，`permission_code`，`type`，`parent_id`，`sort` 等。

- `sys_role_menu` 角色-菜单权限关联  
  - 字段示例：`id`，`role_id`，`menu_id`。

#### 3.2 停车场与车位

- `parking_lot` 停车场信息  
  - 字段示例：`id`，`name`，`code`，`address`，`total_spaces`，`status`，`remark`，`create_time`。

- `parking_area` 车场区域 / 楼层  
  - 字段示例：`id`，`lot_id`，`name`，`floor`，`remark`，`status`，`create_time`。

- `parking_space` 车位信息  
  - 字段示例：`id`，`area_id`，`space_code`，`type`（普通 / VIP / 充电等），`status`（空闲 / 已占用 / 预留 / 维修中），`remark`。

#### 3.3 车主与车辆

- `car_owner` 车主信息  
  - 字段示例：`id`，`name`，`phone`，`id_card`，`remark`，`create_time`。

- `vehicle` 车辆信息  
  - 字段示例：`id`，`owner_id`，`plate_number`，`vehicle_type`，`color`，`remark`，`create_time`。

- `parking_pass` 月卡 / 长期车  
  - 字段示例：`id`，`owner_id`，`vehicle_id`，`lot_id`，`start_time`，`end_time`，`status`，`remark`，`create_time`。

#### 3.4 停车记录与计费

- `parking_record` 停车记录  
  - 字段示例：`id`，`lot_id`，`area_id`，`space_id`，`vehicle_id`，`plate_number`，`entry_time`，`exit_time`，`duration_minutes`，`status`（进行中 / 已完成 / 异常），`create_time`。

- `fee_rule` 收费规则  
  - 字段示例：`id`，`lot_id`，`rule_name`，`rule_type`（按时长 / 按次等），`config_json`（存放规则详情），`status`，`create_time`。

- `billing_order` 账单 / 订单  
  - 字段示例：`id`，`parking_record_id`，`order_no`，`amount_due`，`amount_paid`，`discount`，`status`（未支付 / 已支付 / 已退款），`create_time`，`pay_time`。

- `payment_record` 支付记录  
  - 字段示例：`id`，`order_id`，`pay_type`（现金 / 微信 / 支付宝 / 银行卡 / 其他），`amount`，`pay_time`，`operator_id`，`remark`。

#### 3.5 系统与日志

- `sys_config` 系统参数配置  
  - 字段示例：`id`，`config_key`，`config_value`，`remark`，`create_time`。

- `sys_operation_log` 操作日志  
  - 字段示例：`id`，`user_id`，`username`，`operation`，`biz_type`，`biz_id`，`ip`，`request_uri`，`method`，`params`，`create_time`。

---

### 4. 前端架构设计

- 技术栈：  
  - Vue3 + TypeScript（可选）；  
  - 构建工具：Vite 或 Vue CLI；  
  - UI 组件库：Element Plus 或 Ant Design Vue；  
  - HTTP：Axios 封装统一请求拦截 / 响应拦截。

- 主要模块 / 页面：  
  - 登录页：登录、记住账号、初始化权限路由。  
  - 首页仪表盘：车位使用率、当日收入、当前场内车辆数等概览。  
  - 用户与角色管理：用户列表、角色管理、菜单权限分配。  
  - 停车场与车位管理：车场列表、区域及车位管理页面。  
  - 车辆与车主管理：车主档案、车辆信息、月卡管理。  
  - 停车记录与收费管理：进出场记录列表、订单列表、收费详情。  
  - 统计报表：收入报表、车位使用率报表。  
  - 系统配置与日志：系统参数、操作日志查看。

- 前端状态管理：  
  - 用户信息、角色、权限菜单。  
  - 当前选中停车场 / 区域（方便切换上下文）。  
  - 全局字典数据（如车位状态、支付方式等）。

---

### 5. 接口设计原则

- RESTful 风格：  
  - 示例：  
    - `POST /api/auth/login`  
    - `GET /api/parking-lots`、`POST /api/parking-lots`  
    - `GET /api/parking-records`  
  - 返回统一响应格式：
    ```json
    {
      "code": 0,
      "message": "success",
      "data": { }
    }
    ```

- 认证与安全：  
  - 登录后发放 JWT，前端保存于 `localStorage` 或 `sessionStorage`。  
  - 所有需要登录的接口通过 HTTP Header：`Authorization: Bearer <token>` 访问。

---

### 6. 部署与环境

- 环境区分：  
  - 本地开发：  
    - Vue 开发服务器（使用 Vite / Vue CLI）；  
    - Spring Boot 本地运行；  
    - 本地 MySQL（账号：`root`，密码：`123123`，库名建议 `parking_mgmt`）。  
  - 测试 / 生产环境：  
    - 后端 jar 部署到服务器（如 Linux），使用 `systemd` 守护。  
    - 数据库 MySQL 单独部署。  
    - Nginx 反向代理前端静态资源与后端接口。

- 配置建议：  
  - 使用多环境配置文件：`application-dev.yml`、`application-prod.yml`。  
  - 数据源、日志级别、跨域等在配置文件中区分环境设置。

---

如需，我可以在此基础上继续细化：  
- 每张表的完整字段、类型、索引设计；  
- 后端包结构和类命名约定；  
- 前端路由与菜单的具体规划。

