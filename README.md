# 📡 IoT Sensor System

> 物联网分布式传感器采集系统 · Spring Boot 后端

## 简介

基于 Spring Boot + MyBatis + Redis 实现的分布式传感器数据采集后端，支持多节点数据上报、Redis 缓存、心跳检测、状态统计。

## 技术栈

- Java 17 + Spring Boot 3.2.5
- MyBatis 3.0.3 + H2（可换 MySQL）
- Spring Data Redis（缓存最新读数 + 接口幂等）
- Spring Scheduling（心跳监测）
- JUnit5（单元测试）

## 核心亮点

- ✅ 多节点分布式采集架构
- ✅ Redis 缓存最新读数（60s TTL）
- ✅ 心跳检测 + 定时任务（30s）
- ✅ MyBatis 一级/二级缓存
- ✅ 全局异常处理
- ✅ 单元测试覆盖核心 Service

## 快速开始

`ash
# 1. 启动 Redis（可选，没装也不会崩，会自动降级）
docker run -d -p 6379:6379 redis:7-alpine

# 2. 编译运行
mvn spring-boot:run

# 3. 访问 H2 控制台（看数据）
# 浏览器打开 http://localhost:8080/h2-console
# JDBC URL: jdbc:h2:mem:iot
`

## API 速览

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| POST | /api/sensors | 上报一条传感器读数 |
| GET  | /api/sensors | 列出全部读数 |
| GET  | /api/sensors/node/{nodeId} | 按节点查询 |
| GET  | /api/sensors/stats | 统计数据（WARNING 数等） |

## 示例

`ash
# 上报一条 CO 读数
curl -X POST http://localhost:8080/api/sensors \
  -H "Content-Type: application/json" \
  -d "{\"nodeId\":\"N001\",\"gasType\":\"CO\",\"value\":12.5,\"status\":\"NORMAL\"}"

# 查 stats
curl http://localhost:8080/api/sensors/stats
# {"warningCount":1,"totalNodes":2}
`

## 目录结构

`
src/main/java/com/ustccb/iot/
├── IotSensorApplication.java    # 启动类
├── controller/                  # REST 控制器
├── service/                     # 业务层
├── mapper/                      # MyBatis 映射
├── entity/                      # 数据模型
└── scheduler/                   # 定时任务（心跳）
`

## 演进方向

- [ ] 接入真实 MySQL + 索引优化
- [ ] WebSocket 推送告警
- [ ] Spring Security + JWT 鉴权
- [ ] Prometheus + Grafana 监控
- [ ] Docker Compose 一键启动
