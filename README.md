# Javaframework

---

## 1. 项目总览

`Javaframework` 面向企业级微服务场景，基于 Spring Boot 2.7.18 与 Spring Cloud Alibaba。在服务治理、鉴权安全、缓存体系、消息队列、网关路由与通用工具层做了工程化增强，减少重复开发、提升可维护性与可观测性。

**关键能力**

* 注册与配置：**Nacos**（开启数据库持久化，保证注册与配置数据可靠性）
* 统一网关：**Spring Cloud Gateway**（路由拦截 + 动态鉴权 + 白名单）
* 数据访问：**MyBatis-Plus 3.5.2 + Druid 1.2.16**
* 缓存体系：**Caffeine 一级缓存 + Redis 二级缓存**（本地热数据 + 分布式一致性）
* 消息中间件：**RabbitMQ**（Portal 侧 C 端用户相关异步事件）
* 工具集：**AESUtil**、**BeanCopyUtils**（支持队列/集合复制）、**StringUtil**、**VerifyUtil**（手机与验证码校验）、**JsonUtil**、**PageUtil**、**StreamUtil**、**DateTimeUtil**、**ServerLite/Servlet 工具类** 等
* 安全体系：Security 模块 **Token 发放/解析/验签**，上下文用户解析，接口级鉴权
* B/C 端用户域：B 端管理能力（参数配置、地图检索、B/C端用户注册查询等），C 端用户能力（注册/登录/短信验证码/查询等）

> 运行环境：JDK 1.8+、Maven 3.6+、MySQL 5.7/8.0、Nacos 2.x、Redis 6.x+、RabbitMQ 3.12+

---

## 2. 目录结构与模块

```
Javaframework
├─ admin                # 后台（B 端）聚合模块
│  ├─ admin-api         # B 端对外/内部 API、DTO/VO
│  └─ admin-service     # B 端业务实现（参数/字典/地图等）
├─ portal               # 前台（C 端）聚合模块
│  ├─ portal-api        # C 端 API、DTO/VO
│  └─ portal-service    # C 端业务实现（用户、短信、MQ、缓存）
├─ common               # 公共层
│  ├─ common-core       # 工具类、通用封装、异常、结果模型
│  └─ common-domain     # 公共领域模型（DTO/VO/枚举）
├─ gateway              # 统一网关（路由、鉴权、限流/白名单）
├─ mstemplate           # 模板/示例模块（按需）
├─ deploy / file        # 运维与静态资源（按需）
├─ README.md / update.md / dependency.md
└─ pom.xml
```

---

## 3. 业务域与服务清单

### 3.1 字典服务（Admin）

* **字典类型服务**：维护字典分类（如性别、状态、地区等）。

    * 常见接口：`/dict/type/add`、`/dict/type/edit`、`/dict/type/list`、`/dict/type/remove`
    * 约束：类型编码唯一；提供启用/禁用开关。
* **字典数据服务**：维护具体键值项。

    * 常见接口：`/dict/data/add`、`/dict/data/edit`、`/dict/data/list`、`/dict/data/remove`
    * 能力：按类型分页查询；本地 + Redis 缓存；热变更后缓存失效。

### 3.2 参数服务（Admin）

* 接口能力：`add`、`edit`、`list`、`getByConfigKey`、`getByConfigKeys`。
* 规则：键/名称唯一校验，存在性校验，统一异常（`ServiceException`）。
* 分页返回：`BasePageVO<ArgumentVO>`。
* 缓存：参数读走 **二级缓存**，配置变更触发缓存失效，保证一致性与性能。

### 3.3 地图服务（Admin）

* 能力：**地理编码/逆地理编码/关键字地点检索/范围搜索**。
* 策略：抽象接口，支持更换第三方地图提供商；集中封装签名、限流与重试。
* 典型接口：`/map/geocode`、`/map/reverse`、`/map/search`。

### 3.4 用户服务（B 端 + C 端）

* **B 端用户能力**：

    * B 端用户管理（增删改查、启禁用、角色/字典联动显示）。
    * 结合 **参数服务** 做运行时配置（如最大登录失败次数、页面尺寸等）。
    * 可对接 **地图服务** 用于门店/区域绑定与检索。
* **C 端用户能力（Portal）**：

    * 注册/登录：**短信验证码登录**、账号密码登录（可选）；手机号注册。
    * 查询 C 端用户：分页条件检索，手机号**加密入库/查询**（见 AESUtil）。
    * 事件：用户注册/登录事件通过 **RabbitMQ** 异步投递；
    * 状态：使用 **Redis** 存放验证码、登录态、限流计数等。

### 3.5 信息服务（Common）

* **短信**：统一短信发送与校验，抽象供应商接口；模板化发送；
* **风控**：验证码发送频控、单手机号次数限制、验证码 TTL（如 5 分钟）。

---

## 4. 安全与网关

### 4.1 Security 模块

* **Token**：生成、解析、验签、过期校验，支持从请求头提取（如 `Authorization`/自定义头）。
* **用户上下文**：`tokenService.getLoginUser()` 解析 `LoginUserDTO`，拦截器注入上下文。
* **常量**：`SecurityConstants` 统一声明字段名称与 Header Key，避免魔法字符串。

### 4.2 网关鉴权与路由

* **路由拦截**：按路径匹配决定是否需要校验 Token，支持登录、静态资源等白名单；
* **鉴权策略**：未携带或非法 Token 直接拒绝；携带合法 Token 透传用户上下文到下游；
* **扩展点**：限流（IP/用户/路径）、熔断、灰度发布（与 Nacos 标签结合）。

---

## 5. 缓存与数据一致性

### 5.1 二级缓存（Caffeine + Redis）

* **设计**：本地热点数据命中走 Caffeine，未命中降级 Redis，最终回源 DB；
* **收益**：降低 Redis/QPS 压力与网络开销，显著提升读性能；
* **一致性**：写操作与配置变更触发 **本地/远端缓存失效**；
* **防击穿/雪崩**：空对象缓存、TTL 抖动、互斥锁与逻辑过期策略。

### 5.2 RedisTemplate 二次封装

* 典型方法：`set/get/mSet/hSet/hGet/incr/expire/locking` 等，统一 JSON 序列化；
* 目标：避免各服务重复编写样板逻辑；集中 Key 约定、异常与指标打点；
* 支持：批量操作、超时与回退、分布式锁（场景适配）。

---

## 6. 通用工具层（common-core）

* **AESUtil**：手机号等敏感字段加密存储（如 `encryptHex/decryptHex`）。
* **BeanCopyUtils**：

    * 相比 Spring `BeanUtils` 新增 **队列/集合复制**、批量映射、忽略字段/类型转换；
    * 支持 `List/Queue<Page>` 场景的高效转换，减少 DTO/VO 样板代码。
* **StringUtil**：判空、驼蛇互转、占位替换、前后缀裁剪等。
* **VerifyUtil**：统一 **手机号/验证码** 正则与校验逻辑；
* **JsonUtil**：基于 Jackson 的序列化/反序列化封装，统一日期格式与空值策略；
* **PageUtil**：分页请求与响应模型的装配，`BasePageDTO/VO` 标准输出；
* **StreamUtil**：集合分组、去重、并行流封装，避免复杂 `stream` 链式噪声；
* **DateTimeUtil**：时间计算、格式化、区间判断；
* **ServerLite/Servlet 工具类**：提取客户端 IP、Header、User-Agent 等。

---

## 7. 数据与消息

* **数据库**：MySQL（MyBatis-Plus 统一实体/Mapper，乐观锁/逻辑删除按需启用）。
* **Nacos（DB 持久化）**：注册表与配置持久化，重启无丢失，利于多环境灰度；
* **RabbitMQ（Portal）**：用户注册/登录等事件异步化，耦合度降低；
* **Redis**：验证码、登录态、热点配置、消息幂等标记等。

---

## 8. 依赖与版本

* **Spring Boot**：2.7.18
* **MySQL 驱动**：`mysql:mysql-connector-java`
* **Spring Cloud Alibaba**：2.x 兼容 Boot 2.7.x 的版本
* **Druid**：`com.alibaba:druid-spring-boot-starter:1.2.16`
* **MyBatis-Plus**：3.5.2

> 详见 `dependency.md`：记录了历史依赖冲突与移除 `spring-boot-starter-data-jdbc/jpa` 出现在公共模块导致的强依赖问题的治理方案。

---

## 9. 启动与本地运行

1. 启动 **MySQL/Redis/RabbitMQ**。
2. 启动 **Nacos**（开启 DB 模式）。
3. 导入 SQL（如有初始化脚本）。
4. 启动 `gateway` → `admin-service` → `portal-service`。
5. 通过 Postman/Apifox 验证：登录、参数查询、字典查询、地图检索、短信验证码等。

---

## 10. API 约定

* **认证**：`Authorization: Bearer <token>` 或项目自定义 Header（见 `SecurityConstants`）。
* **返回模型**：统一 `code/message/data`，分页统一 `BasePageVO<T>`。
* **错误码**：按模块分段，网关与鉴权错误独立分配。

---

## 11. 技术亮点与设计思路

1. **Nacos 开启数据库存储**：注册/配置持久化，避免内嵌存储丢失风险，支持多环境切换与回滚。
2. **二级缓存架构**：Caffeine 命中热点、Redis 托底分布式一致性，避免缓存击穿/雪崩。
3. **RedisTemplate 封装**：沉淀通用 Key 规范与 JSON 序列化，收敛重复代码与线上故障面。
4. **BeanCopyUtils 增强**：批量/队列复制替代手写循环与多次 BeanUtils 调用，性能与可读性兼顾。
5. **安全闭环**：Token 发放/解析/验签 + 网关路径策略拦截 + 下游用户上下文透传。
6. **参数/字典中心化**：运维与前端展现的关键枚举同源，读走缓存，写触发失效，减少发布频率。
7. **异步解耦（RabbitMQ）**：用户行为事件化，便于扩展积分、通知、审计等侧向能力。
8. **工具集工程化**：手机号校验、加密、分页、流式处理、时间处理统一口径，降低心智负担。

---

## 12. 大版本更新（节选）

### v1.0.0 · 2025-08-19

* **参数服务**：新增 `ISysArgumentService` 与实现，提供 `add/edit/list/getByConfigKey/getByConfigKeys`；唯一性与存在性校验；分页返回 `BasePageVO<ArgumentVO>`；控制器对外开放接口。
* **C 端用户**：手机号加密入库/查询；新增验证码登录流；
* **短信**：发送与校验统一封装；验证码写入 Redis，TTL（如 5 分钟）与频控；
* **缓存**：参数/字典读走二级缓存，写触发缓存失效；
* **代码质量**：异常与错误信息统一化，结构与注释梳理。


---

## 13. 常见问题

* **Boot 升级注意**：2.x 使用**javax.* **，3.x 使用**jakarta.* **，依赖不可混用。；
* **驱动不匹配**：`Failed to determine a suitable driver class` 多因驱动坐标/版本错误；
* **公共模块禁 DB 强依赖**：避免 `starter-data-jdbc/jpa` 出现在 `common-*`。

---

## 14. 未来规划

* 可观测性：接入链路追踪与指标（Micrometer + Prometheus/Grafana）。
* 分布式事务：接入 Seata（按需）。
* 网关治理：灰度、金丝雀、黑白名单控制面与控制台。
* 旁路缓存与一致性：引入 CDC 或订阅 Binlog 做精准失效。

---

## 15. 错误依赖版本（导致冲突）
- **Spring Boot**: 3.2.0
- **MySQL 驱动**: `com.mysql:mysql-connector-j` （新坐标，仅兼容 Boot 3.x）
- **Druid 数据源**: 未指定版本（Maven 默认解析为最新，不兼容）
- **MyBatis-Plus**: 3.5.3.2

问题：
- Boot 3.x 使用 **jakarta.\***，与 MySQL 驱动旧版本、Druid 老版本冲突。
- 驱动坐标切换，版本不匹配会报：`Failed to determine a suitable driver class`。
- Druid 未锁定版本，可能导致 `Datasource` 初始化失败。


### 经验教训
1. **Spring Boot 版本和依赖要匹配**
    - Boot 2.x → javax.*
    - Boot 3.x → jakarta.*

2. **MySQL 驱动依赖坐标变化**
    - Boot 2.x 用：`mysql:mysql-connector-java`
    - Boot 3.x 用：`com.mysql:mysql-connector-j`

3. **数据库连接池要固定版本**
    - Druid 推荐固定为 `1.2.16`，避免不兼容

4. **MyBatis-Plus 也要和 Boot 匹配**
    - Boot 2.x → 3.5.2
    - Boot 3.x → 3.5.3.2

- 不能盲目升级 Spring Boot 大版本（2.x → 3.x），必须同步升级相关依赖。
- 如果遇到依赖冲突，可以用：
  ```bash
  mvn dependency:tree

---

## 16. API文档
https://ld5gtew2pu.apifox.cn 密码可以找我咨询

---

## 17. 快速开始
1.git clone https://gitee.com/Miraitowa_20051221/framework.git

2.cd framework

3.mvn clean install

4.cd gateway

5.mvn spring-boot:run

