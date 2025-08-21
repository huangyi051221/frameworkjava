## [版本 1.0.8] - 2025-08-19 提交更新内容总结

## 1. 参数服务模块

-   新增 `ISysArgumentService` 接口，提供参数管理能力：
    -   `add`：新增参数（业务主键、名称唯一性校验）
    -   `list`：分页查询参数列表（支持条件查询）
    -   `edit`：编辑参数（名称唯一性校验）
    -   `getByConfigKey`：根据参数键查询参数
    -   `getByConfigKeys`：根据多个参数键批量查询参数
-   新增 `SysArgumentServiceImpl` 实现类：
    -   封装参数校验逻辑（唯一性约束、存在性检查）
    -   统一异常处理（`ServiceException`）
    -   分页查询返回 `BasePageVO<ArgumentVO>`
-   新增 `ArgumentController`：
    -   对外提供参数管理接口（`/argument/add`, `/argument/list`,
        `/argument/edit`）
    -   实现 `ArgumentFeignClient`，支持远程调用

------------------------------------------------------------------------

## 2. 字典服务模块

-   新增查询方法：
    -   `selectDictDataByType(String typeKey)`：查询某个字典类型下所有数据
    -   `selectDictDataByTypes(List<String> typeKeys)`：查询多个字典类型下所有数据（返回
        Map）
    -   `getDicDataByKey(String dataKey)`：根据业务主键查询单个字典数据
    -   `getDicDataByKeys(List<String> dataKeys)`：批量查询多个字典数据对象

------------------------------------------------------------------------

## 3. 通用工具类

-   **`ServletUtil`**
    -   新增 `webFluxResponseWriter`，支持 WebFlux 响应统一封装
    -   增加 `urlEncode` 方法
    -   提供获取 `HttpServletRequest` 与 `RequestAttributes` 方法
-   **`AESUtil`**
    -   AES 加密解密工具类（固定密钥 `12345678abcdefgh`）
    -   `encryptHex` / `decryptHex` 方法
-   **`SecurityUtil`**
    -   封装 token 获取逻辑（支持裁剪前缀）
    -   `getToken(HttpServletRequest)`、`replaceTokenPrefix`
-   **`JwtUtil`**
    -   封装 JWT 的创建与解析逻辑
    -   `createToken` / `parseToken`
    -   提供获取用户信息的方法（`getUserKey`、`getUserId`、`getUserName`、`getUserFrom`）

------------------------------------------------------------------------

## 4. 测试文件

-   新增单元测试类：
    -   `ArgumentControllerTest`
    -   `DictionaryControllerTest`
    -   `TokenTest`
    -   `AESTest`

------------------------------------------------------------------------

## 5. 其它修改

-   `pom.xml` 部分依赖与配置调整
-   `TokenVO`, `TokenDTO`, `LoginUserDTO` 等 DTO/VO 新增或更新
-   常量类补充：`CacheConstants`、`TokenConstants`、`SecurityConstants`

------------------------------------------------------------------------

 **总体价值**：\
- 完成 **参数管理** 与 **字典查询** 两大模块的功能闭环\
- 新增 **通用加解密、JWT、安全工具类**，提升安全性和通用性\
- 增强 **单元测试覆盖率**，保证核心逻辑稳定性


 ## [版本 1.0.9] - 2025-08-21 提交更新内容总结
## 1. 功能增强

### 1.1 完善C端用户管理功能
- **新增 AppUserDTO**：封装C端用户数据传输，支持微信注册（openId）。
- **新增 UserEditReqDTO**：用于用户信息编辑，包含用户信息修改字段。
- **新增 AppUserListReqDTO**：支持查询C端用户的分页查询请求DTO，包含分页参数与筛选条件。
- **新增 AppUserVo**：视图对象，用于展示给前端的用户数据格式。
- **新增 BasePageDTO/VO**：用于分页查询的通用DTO与VO，适用于返回分页的用户数据。

### 1.2 用户信息操作
- **AppUserController**：
    - 支持通过微信 `openId` 注册和查询C端用户信息。
    - 提供用户信息编辑功能，允许修改用户的基本信息。
    - 支持用户列表的分页查询，提供查询功能以获取用户的相关数据。

- **新增用户编辑功能**：通过 `UserEditReqDTO` 实现C端用户的信息更新，校验和处理相应的用户数据。

### 1.3 批量查询与分页功能
- **AppUserController**：新增了批量查询用户信息的接口，允许根据用户ID批量获取用户信息，返回分页结果，封装为 `BasePageVO<AppUserVo>`。

### 1.4 消息队列配置
- **新增 RabbitMQ 配置**：
    - 配置了一个广播交换机 (`FanoutExchange`)，用于广播用户编辑事件。

## 2. 数据层增强

### 2.1 Mapper 层的改动
- **新增 AppUserMapper**：
    - `selectByOpenId`：通过微信 `openId` 查询用户信息。
    - `selectByPhoneNumber`：通过手机号查询用户信息。
    - `selectPage`：分页查询C端用户。
    - `selectCount`：查询符合条件的用户总数，支持分页查询。

### 2.2 Feign 客户端
- **AppUserFeignClient**：
    - 提供了用户注册、查询、编辑等操作的远程调用接口。
    - 新增支持根据用户ID批量查询用户的接口。

## 3. 其他改动

### 3.1 DTO/VO 调整
- 调整了 `AppUserDTO`、`UserEditReqDTO`、`AppUserListReqDTO` 和 `AppUserVo`，以适应新的功能需求。
- 调整了分页相关的 DTO 和 VO 格式，以支持统一的分页查询结果。

### 3.2 代码优化
- 优化了数据传输层的逻辑，使得 DTO 与 VO 之间的转换更加清晰，减少了冗余代码。
- 优化了分页功能的实现，确保用户数据的查询效率。

## 4. 相关配置与依赖

### 4.1 RabbitMQ 配置
- 配置了广播交换机 (`FanoutExchange`)，并为用户编辑事件创建了相关消息队列，增强了事件驱动架构。

### 4.2 依赖变更
- 无新增的第三方依赖。






## [版本 1.1.0] - 2025-08-21

### 新增功能

- **验证码登录功能**  
  用户可以通过短信验证码进行登录，免去传统密码的输入方式，提升了登录的便捷性与安全性。
    - 新增 `UserController` 中的 `/login/code` 接口，支持通过验证码登录。
    - 新增 `MessageService` 类中的 `sendCode` 和 `checkCode` 方法，用于发送验证码和校验验证码。
    - 用户注册时，新增通过手机号进行注册的功能。

- **短信验证码发送与校验**  
  实现了短信验证码的发送、存储和校验机制，支持限制每日验证码发送次数和频繁发送的保护。
    - 新增 `sendCode` 接口，发送验证码并存储到 Redis 中，设置验证码有效期为 5 分钟。
    - 新增验证码发送限制，防止同一手机号频繁请求验证码。

### 优化内容

- **验证码存储机制优化**  
  优化了验证码的存储策略，支持 Redis 存储与 Map 存储的双重备份机制，确保验证码在多种场景下的可用性。

- **手机号格式校验改进**  
  增强了手机号格式校验功能，确保只有合法手机号才能参与登录和注册。

- **用户注册流程优化**  
  在用户首次通过验证码登录时，若未注册，系统将自动进行注册流程，避免用户操作上的困扰。

### 修复问题

- **修复验证码校验逻辑**  
  修复了验证码校验时，部分情况验证码未正确清除的问题。用户在登录成功后，验证码会被及时清除，避免下次登录时出现冲突。

- **修复验证码过期处理**  
  修复了在验证码过期情况下，仍允许用户继续登录的漏洞。现在验证码一旦过期，用户必须重新请求验证码。

### 其他改进

- **代码结构优化**  
  重构了部分功能代码，使得逻辑更加清晰，并对代码进行了适当的注释和格式化。

- **增加了更多异常处理机制**  
  增强了错误处理逻辑，用户遇到问题时能够收到更详细的错误信息，提升了系统的易用性。

---

## [版本 1.0.0] - 2025-08-20

- 初始版本发布，包含用户登录、注册、验证码发送与校验等基础功能。

