
---

## `dependency.md`（详细依赖记录，供开发者参考）
```markdown
# 依赖管理说明

本项目在构建过程中出现过 **数据库相关依赖冲突**，已在 `framework-feature-base` 分支修复。此文档记录冲突原因与解决方案，方便后续维护。

---

## 1. 冲突问题

在 `Javaframework` 项目中，部分子模块依赖了 **spring-boot-starter-data-jpa** / **spring-boot-starter-jdbc**，导致：
- 启动时必须配置数据库（未配置时报错）。
- 内存占用明显增加。
- 部分 Spring Boot 依赖版本不一致，触发 ClassNotFoundException。

---

## 2. 对比结果

### 父 `pom.xml`
- **旧版 (Javaframework)**  
  - 引入了 Spring Data JPA / JDBC  
  - 未统一 Spring Cloud Alibaba 版本 → 依赖传递冲突  
- **新版 (framework-feature-base)**  
  - 移除了无用的数据库依赖  
  - 明确声明了 Spring Cloud & Spring Boot 版本 → 版本对齐  

### 子模块差异

| 模块 | Javaframework | framework-feature-base | 差异 |
|------|---------------|------------------------|------|
| common-core | 有 spring-boot-starter-data-jdbc | 无 | 移除了 DB 依赖 |
| common-domain | 有 spring-boot-starter-data-jpa | 无 | 移除了 DB 依赖 |
| gateway | 与新版一致 | 与旧版一致 | 无变化 |

---

## 3. 错误示例

**错误写法 (common-core/pom.xml)：**
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jdbc</artifactId>
</dependency>
