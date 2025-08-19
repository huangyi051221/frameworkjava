# 本次提交更新内容总结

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
