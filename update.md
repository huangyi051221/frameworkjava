# 2025.8.19 提交更新内容总结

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


# 2025.8.21 提交更新内容总结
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
