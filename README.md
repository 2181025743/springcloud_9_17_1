# springcloud_9_17 (8002 + 9002)

只包含两个可运行模块：
- 8002: 提供者（MyBatis-Plus + MySQL + Nacos 注册），服务名：provider-service-nacos
- 9002: 消费者（RestTemplate + LoadBalancer + Nacos 发现），调用 8002

## 快速开始
1) 启动 Nacos Server 并确保命名空间、账号密码与 application.yml 匹配
2) 确保 MySQL 库 test_cloud 存在且有 geocode 表
3) 分别启动 8002 和 9002

```bash
# 仅启动 8002
mvn -pl consume_nacos_8002 -am spring-boot:run

# 仅启动 9002
mvn -pl consume_nacos_9002 -am spring-boot:run
```

## geocode 建表示例
```sql
CREATE TABLE IF NOT EXISTS geocode (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100),
  road VARCHAR(100),
  number VARCHAR(50),
  remark VARCHAR(255)
);
```

## 接口示例
- 8002 提供：
  - GET http://localhost:8002/geocode
  - POST http://localhost:8002/geocode
  - PUT http://localhost:8002/geocode
  - DELETE http://localhost:8002/geocode/{id}
  - GET http://localhost:8002/geocode/{id}
- 9002 代理调用上述接口（服务发现）：
  - GET http://localhost:9002/webgis
  - POST http://localhost:9002/webgis
  - PUT http://localhost:9002/webgis
  - DELETE http://localhost:9002/webgis/{id}
  - GET http://localhost:9002/webgis/{id}

## 9002 请求示例
```bash
# 列表
curl http://localhost:9002/webgis

# 新增
curl -X POST http://localhost:9002/webgis \
  -H "Content-Type: application/json" \
  -d '{"name":"n1","road":"r","number":"no","remark":"rk"}'
```