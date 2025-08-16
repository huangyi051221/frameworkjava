# framework

#### 介绍
Javaframework 是基于 Spring Cloud Alibaba 的微服务框架

#### 软件架构
软件架构说明

#### 安装教程


## 模块说明
- **common-core**: 公共工具类、通用依赖
- **common-domain**: 公共领域模型、DTO/VO 定义
- **gateway**: Spring Cloud Gateway 网关，统一入口

# 项目依赖说明

##  正确依赖版本（当前已修复）
- **Spring Boot**: 2.7.18
- **MySQL 驱动**: `mysql:mysql-connector-java` （旧坐标，兼容 Boot 2.x）
- **Druid 数据源**: `com.alibaba:druid-spring-boot-starter:1.2.16`
- **MyBatis-Plus**: 3.5.2

原因：
- Boot 2.x 依赖 JEE (javax.*)，兼容老的 MySQL 驱动和 Druid 版本。
- MySQL 驱动在 8.x 之后更换过坐标，Boot 2.x 只能用 `mysql:mysql-connector-java`。
- Druid 必须固定版本，否则会拉取不兼容 Jakarta 规范的版本。

---

##  错误依赖版本（导致冲突）
- **Spring Boot**: 3.2.0
- **MySQL 驱动**: `com.mysql:mysql-connector-j` （新坐标，仅兼容 Boot 3.x）
- **Druid 数据源**: 未指定版本（Maven 会解析到最新，可能不兼容）
- **MyBatis-Plus**: 3.5.3.2

问题：
- Boot 3.x 使用 Jakarta (jakarta.*)，不再兼容 javax.*，导致 MySQL 驱动 + Druid 旧版本冲突。
- MySQL 驱动坐标切换，如果和 Boot 版本不匹配会报 `Failed to determine a suitable driver class`。
- Druid 没有锁定版本，可能下载了不支持 Boot 3.x 的版本，造成 `Datasource` 初始化失败。

---

##  知识点总结
1. **Spring Boot 版本和依赖要匹配**
    - Boot 2.x → javax.*
    - Boot 3.x → jakarta.*

2. **MySQL 驱动依赖坐标变化**
    - Boot 2.x 用：`mysql:mysql-connector-java`
    - Boot 3.x 用：`com.mysql:mysql-connector-j`

3. **数据库连接池要固定版本**
    - Druid 必须显式指定兼容版本，例如 `1.2.16`

4. **MyBatis-Plus 也要和 Boot 匹配**
    - Boot 2.x → 3.5.2
    - Boot 3.x → 3.5.3.2

---

##  经验教训
- 不能盲目升级 Spring Boot 大版本（2.x → 3.x），需要同步升级相关依赖。
- 如果不清楚依赖冲突，可以用：
  ```bash
  mvn dependency:tree



#### 特技

1.  使用 Readme\_XXX.md 来支持不同的语言，例如 Readme\_en.md, Readme\_zh.md
2.  Gitee 官方博客 [blog.gitee.com](https://blog.gitee.com)
3.  你可以 [https://gitee.com/explore](https://gitee.com/explore) 这个地址来了解 Gitee 上的优秀开源项目
4.  [GVP](https://gitee.com/gvp) 全称是 Gitee 最有价值开源项目，是综合评定出的优秀开源项目
5.  Gitee 官方提供的使用手册 [https://gitee.com/help](https://gitee.com/help)
6.  Gitee 封面人物是一档用来展示 Gitee 会员风采的栏目 [https://gitee.com/gitee-stars/](https://gitee.com/gitee-stars/)
