# 让明科技实习项目代码库

## 项目概览

本目录包含在让明科技实习期间参与的所有项目代码，主要涉及交通运输行业的监管系统开发。

## 项目列表

### 1. rmchouqian - 抽签系统
- **技术栈**: RuoYi + Spring Boot + MyBatis + Vue
- **核心功能**: 加权随机抽签，支持按类别多轮抽取、补抽、权重配置
- **关键代码**: `ruoyi-chouqian/src/main/java/com/ruoyi/chouqian/`
- **部署方式**: Jenkins

### 2. rm-nrv-sp / rm-gs-nrv - 网约车监管信息服务系统
- **技术栈**: Spring Cloud + Nacos + MyBatis-Plus + 芋道(yudao)框架
- **核心功能**: 网约车许可数据管理、数据统计分析（从业人员/车辆/企业/订单/营收）、热力图、信息比对
- **关键代码**: `rm-nrv-sp/rangming-module-nrv/` 下的 `admin/controller/admin/stad/` 目录
- **数据库**: nrv_old(历史数据), rm_gs_nrv171(生产数据), rmedcloud

### 3. dtsp-monitor-plat-master - 驾培监管服务平台（长沙）
- **技术栈**: Spring Boot + Spring Cloud + Nacos + Shiro + RabbitMQ + Netty + MyBatis-Plus
- **核心功能**: 驾校/教练/学员/车辆管理、学时审核、电子教学日志、JT/T 808协议通信、实时监控
- **关键模块**:
  - `dtsp-server-socket`: JT/T 808 TCP协议服务（Netty）
  - `dtsp-server-web`: Web服务 + RabbitMQ消息处理
  - `dtsp-manager-admin`: 后台管理
  - `dtsp-data-system`: 数据层（核心业务逻辑）
  - `dtsp-gateway`: API网关（SM4加解密、Sentinel限流）

### 4. rm-dt-cloud-dt169 / dt168 / dt174 - 驾培云服务（新系统）
- **技术栈**: Spring Cloud + Nacos + MyBatis-Plus + 芋道框架 + Feign
- **核心功能**: 驾培基础信息管理（驾校/教练/学员/车辆/设备/区域）、对接计时平台部标接口
- **关键代码**: `rm-dt-cloud-dt169/rm-gs-dt169/rm-gs-dt169-biz/`

### 5. rm-gs-base / rm-gs-dtsp - 基础框架和驾培业务模块
- **技术栈**: 芋道框架基座
- **作用**: 提供公共模块（权限、安全、缓存、MQ等）

## 文档目录
- `文档/孙启航开发日志-让明科技.md` - 完整开发日志（2025.09.12 - 2025.11.06）
- `文档/dtsp-长沙驾培监管系统代码分析.md` - 长沙驾培系统架构分析
- `文档/nrv项目.md` - 网约车项目功能说明
- `文档/dtsp-驾培监管服务平台说明书.md` - 驾培平台操作手册

## 常用端口
| 服务 | 端口 |
|------|------|
| 驾培网关 | 6587 |
| 驾培管理后台 | 6586 |
| 文件服务 | 6584 |
| Socket服务(JT808) | 6585/6589 |
| 定时任务 | 6555 |
| NRV后端API | 48080 |
