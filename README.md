# RBAC 文件权限管理系统

## 项目结构

本项目采用前后端分离架构，分为前端和后端两部分：

```
RBACManager/
├── frontend/          # 前端代码目录（Vue + Element UI）
└── backend/           # 后端代码目录（Spring Boot + Spring Security + JWT + MyBatis）
    ├── src/           # 后端源代码
    ├── database.sql   # 数据库初始化脚本
    └── pom.xml        # Maven 配置文件
```

## 技术栈

### 后端
- **框架**：Spring Boot 3.x
- **安全**：Spring Security 6.x
- **认证**：JWT
- **ORM**：MyBatis
- **数据库**：MySQL
- **缓存**：Redis

### 前端
- **框架**：Vue 3
- **UI 组件库**：Element Plus
- **构建工具**：Vite

## 功能说明

### 后端功能
1. **用户认证**：基于 JWT 的无状态认证
2. **RBAC 权限控制**：
   - 接口级权限控制（基于角色）
   - 对象级文件权限控制（基于用户/角色）
3. **文件管理**：
   - 文件上传/下载
   - 文件删除
   - 文件夹结构管理
4. **权限管理**：
   - 用户-角色关系管理
   - 角色-权限关系管理
   - 文件权限管理

### 前端功能
（待实现）

## 快速开始

### 后端启动
1. 初始化数据库：执行 `backend/database.sql` 脚本
2. 配置数据库连接：修改 `backend/src/main/resources/application.yml` 中的数据库配置
3. 启动应用：运行 `backend/src/main/java/com/rbacmanager/RbacManagerApplication.java` 或使用 Maven 命令 `mvn spring-boot:run`

### 前端启动
（待实现）

## 接口文档

### 认证相关
- `POST /auth/login` - 用户登录
- `GET /auth/test` - 测试登录状态
- `GET /test/auth` - 测试登录状态（需要认证）

### 文件管理
- `POST /files/upload` - 文件上传
- `GET /files/download/{fileId}` - 文件下载
- `DELETE /files/{fileId}` - 删除文件
- `POST /files/folder` - 创建文件夹
- `GET /files` - 获取文件列表
- `GET /files/folders` - 获取文件夹列表
- `GET /files/{fileId}` - 根据文件ID获取文件信息

### 角色管理
- `GET /roles` - 获取所有角色
- `GET /roles/{id}` - 根据角色ID获取角色
- `GET /roles/code/{roleCode}` - 根据角色编码获取角色
- `GET /roles/user/{userId}` - 查询用户的所有角色

### 权限管理
- `GET /permissions` - 获取所有权限
- `GET /permissions/{id}` - 根据权限ID获取权限
- `GET /permissions/code/{permCode}` - 根据权限编码获取权限
- `GET /permissions/role/{roleId}` - 查询角色的所有权限
- `GET /permissions/user/{userId}` - 查询用户的所有权限

## 权限控制

### 接口级权限控制
使用 `@PreAuthorize` 注解进行接口级权限控制，例如：
```java
@PreAuthorize("hasAuthority('FILE_READ')")
@GetMapping("/{fileId}")
public ResponseEntity<File> getFile(@PathVariable Long fileId) {
    // 业务逻辑
}
```

### 对象级文件权限控制
使用 `@filePermission.hasPermission` 表达式进行对象级文件权限控制，例如：
```java
@PreAuthorize("@filePermission.hasPermission(#fileId, 'FILE_READ')")
@GetMapping("/{fileId}")
public ResponseEntity<File> getFile(@PathVariable Long fileId) {
    // 业务逻辑
}
```

## 开发说明

### 后端开发
1. 开发环境：JDK 17+
2. 构建工具：Maven 3.8.8+
3. IDE：IntelliJ IDEA 或 Eclipse

### 前端开发
（待实现）

## 版本控制

本项目使用 Git 进行版本控制，远程仓库位于 GitHub。

## 许可证

MIT License
