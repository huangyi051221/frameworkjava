# Security 历史笔记

## 版本信息
- 日期：2025-08-18
- 作者：黄燚
- 模块：安全服务
- 描述：JWT 学习笔记

## 笔记
```mermaid
【1. 前端登录】
前端提交：username + password
      
        |
        v
【2. 生成 Token】
后端：
  Map<String,Object> claims = new HashMap<>();
  claims.put(SecurityConstants.USER_ID, userId)     ← SecurityConstants.USER_ID
  claims.put(SecurityConstants.USER_KEY, token)     ← SecurityConstants.USER_KEY 用户唯一标识
  claims.put(SecurityConstants.USERNAME, username)  ← SecurityConstants.USERNAME
  claims.put(SecurityConstants.USER_FROM, userFrom) ←SecurityConstants.USER_FROM
  claims.put("exp", expireTime)

  accessToken = JwtUtil.createToken(claims, TokenConstants.SECRET)

  TokenDTO.accessToken ← accessToken
  TokenDTO.expires     ← expireTime
        |
        v
【3. 返回前端】
前端收到：
{
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6...",
  "expires": 1712345678901
}

前端存储 accessToken + expires
请求时：
  Header: Authorization: Bearer eyJhbGciOiJIUzI1Ni...

        |
        v
【4. 后端解析请求】
后端：
  String authHeader = request.getHeader(SecurityConstants.AUTHENTICATION)
  token = authHeader.replace(TokenConstants.PREFIX, "")
  Claims claims = JwtUtil.parseToken(token, TokenConstants.SECRET)

  LoginUserDTO.token     ← claims.get(SecurityConstants.USER_KEY)
  LoginUserDTO.userId    ← claims.get(SecurityConstants.USER_ID)
  LoginUserDTO.userName  ← claims.get(SecurityConstants.USERNAME)
  LoginUserDTO.userFrom  ← claims.get(SecurityConstants.USER_FROM)
  LoginUserDTO.expireTime← claims.getExpiration()
        |
        v
【5. 权限验证 & 业务处理】
后端：
  a）根据 LoginUserDTO.userId 生成缓存键：TokenConstants.LOGIN_TOKEN_KEY + userId
  b）查询缓存，检查Token是否存在且状态有效（如未标记为注销）
  c）如果缓存中无该键或值无效 (如已删除), 则直接拒绝请求(返回401), 无需等待JWT过期时间
  d）通过 LoginUserDTO.userId 查询数据库 → 执行业务逻辑
  

【6. Token过期处理】
  - 如果 expireTime 已过 → 返回 401 Unauthorized
    同时删除缓存中的键TokenConstants.LOGIN_TOKEN_KEY + userId，确保过期Token立即失效。
  - 前端需重新登录或刷新 Token

```

