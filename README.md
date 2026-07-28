# 🚉 基于 SpringBoot 的火车站失物招领信息管理系统

<h2 style="color: #e57373;">获取方式---本文件是项目的部分文件，有需要可看【煮页】</h2>

<br>

如需部署，请按“后端启动方式”完成数据库导入、配置修改和项目启动。


🚄 场景聚焦：面向火车站失物招领业务，覆盖物品拾获、旅客遗失申报、在线查询、认领申请、审核发放等完整流程。

🔐 角色权限：系统内置管理员、工作人员、旅客三类角色，不同角色进入对应工作台并拥有独立功能菜单。

🔎 快速检索：支持按物品类别、名称、地点、状态等信息进行招领查询，方便旅客快速定位疑似遗失物品。

🧾 认领闭环：旅客提交认领申请，工作人员审核认领信息并确认发放，形成可追踪的失物招领处理记录。

📊 数据统计：后台提供用户、捡拾物品、遗失申报、认领记录等统计数据，辅助车站管理人员掌握业务情况。

📢 公告管理：管理员可发布、编辑、上下架招领公告和服务通知，便于向旅客同步失物招领相关信息。

#### 安装环境

JAVA 环境：JDK 1.8

Maven 环境：建议 Maven 3.6+

MySQL 数据库：建议 MySQL 5.7 或 MySQL 8.0，请提前记住数据库账号和密码

IDEA 编译器：推荐使用 IntelliJ IDEA 导入后端项目

浏览器：Chrome、Edge 等现代浏览器均可

#### 采用技术及功能

后端：SpringBoot 2.7.18、Spring MVC、MyBatis、MySQL、Druid、Lombok、Fastjson、Commons FileUpload

前端：Thymeleaf 模板引擎、HTML、CSS、JavaScript

数据库：MySQL，项目 SQL 脚本为 `火车站失物招领.sql`

平台前端：Thymeleaf(服务端模板) + 原生 JavaScript(交互请求) + CSS(页面样式)

平台后台：SpringBoot(核心框架) + MyBatis(持久层) + Druid(数据库连接池) + MySQL(数据库) + Session(登录状态)

开发环境：Windows10/Windows11、IntelliJ IDEA、Maven、JDK 1.8

1、实现用户登录、注册、退出、个人信息维护、修改密码等基础功能；

2、实现三类用户角色管理，包括管理员、工作人员、旅客，并根据角色跳转到不同后台页面；

3、实现捡拾物品登记管理，包括物品编号、类别、名称、描述、拾获地点、拾获时间、存放位置、图片上传、状态维护等；

4、实现旅客遗失物品申报，包括遗失类别、名称、描述、遗失地点、遗失时间、联系人、联系电话、图片信息等；

5、实现失物招领查询，旅客可在线浏览招领物品、查看物品详情并提交认领申请；

6、实现认领审核管理，工作人员可查看认领申请、审核通过或驳回，并完成物品发放确认；

7、实现地点管理，管理员可维护候车厅、站台、安检口、出站口、售票厅、行李寄存处等站内地点信息；

8、实现公告管理，管理员可新增、编辑、删除、发布或下架公告内容；

9、实现数据统计，后台可统计用户数量、捡拾物品数量、遗失申报数量、认领记录数量等核心业务数据。

#### 后端启动方式

1. 创建数据库 `lost_found_db`。

2. 导入项目根目录下的 `火车站失物招领.sql`。

3. 修改 `src/main/resources/application.yml` 中的 MySQL 连接配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/lost_found_db?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: root
    password: 123456
```

4. 使用 IDEA 打开项目，等待 Maven 依赖下载完成。

5. 启动 `src/main/java/com/station/lostfound/LostFoundApplication.java`。

6. 浏览器访问：`http://localhost:8080/`

也可以在项目根目录使用 Maven 命令启动：

```bash
mvn spring-boot:run
```

#### 默认后台账户密码

[管理员]

账号：`admin`

密码：`admin123`

[工作人员]

账号：`staff`

密码：`staff123`

账号：`staff2`

密码：`staff123`

[旅客]

账号：`user1`

密码：`123456`

账号：`user2`

密码：`123456`

#### 主要访问地址

| 地址 | 说明 |
|:---|:---|
| `/` 或 `/index` | 系统首页，根据登录角色跳转 |
| `/login` | 用户登录 |
| `/register` | 旅客注册 |
| `/admin/index` | 管理员控制台 |
| `/staff/index` | 工作人员工作台 |
| `/public/index` | 旅客首页 |
| `/public/search` | 失物招领查询 |
| `/public/notices` | 招领公告列表 |

#### 核心模块

| 模块 | 功能说明 |
|:---|:---|
| 用户管理 | 用户新增、编辑、删除、密码重置、启用禁用 |
| 地点管理 | 维护车站地点、排序、状态 |
| 捡拾物品管理 | 登记、编辑、删除、详情查看、状态更新、图片上传 |
| 遗失申报管理 | 旅客申报、申报列表、详情查看、关闭申报、匹配处理 |
| 认领审核管理 | 认领申请、审核处理、发放确认、我的认领 |
| 公告管理 | 公告新增、编辑、删除、发布状态维护 |
| 数据统计 | 统计用户、物品、申报、认领等数据 |

#### 项目结构

```text
RailwayLostProperty
├── src/main/java/com/station/lostfound
│   ├── common/                 # 通用常量与返回结果
│   ├── config/                 # Web MVC 配置
│   ├── controller/             # 控制器
│   ├── entity/                 # 实体类
│   ├── interceptor/            # 登录与角色拦截器
│   ├── mapper/                 # MyBatis Mapper 接口
│   ├── service/                # 业务接口与实现
│   ├── util/                   # 工具类
│   └── LostFoundApplication.java
├── src/main/resources
│   ├── mapper/                 # MyBatis XML 映射文件
│   ├── static/                 # 静态资源
│   ├── templates/              # Thymeleaf 页面模板
│   └── application.yml         # 项目配置文件
├── pom.xml                     # Maven 配置
├── 火车站失物招领.sql           # 数据库脚本
└── README.md                   # 项目说明
```

#### 项目截图

项目运行后可查看以下页面效果：

![img_1.png](images/img_1.png)![img_2.png](images/img_2.png)
![img_3.png](images/img_3.png)![img_4.png](images/img_4.png)
![img_5.png](images/img_5.png)![img_6.png](images/img_6.png)
![img_7.png](images/img_7.png)![img_8.png](images/img_8.png)
![img_9.png](images/img_9.png)

#### 常见问题

1、数据库连接失败：检查 MySQL 是否启动，确认 `application.yml` 中数据库名、账号、密码是否正确。

2、SQL 导入失败：请先创建 `lost_found_db` 数据库，并确认数据库字符集支持中文，建议使用 `utf8mb4`。

3、图片上传失败：检查 `app.upload-path` 配置的目录是否存在，默认目录为 `src/main/resources/static/images/`。

4、登录后无法访问页面：确认使用的账号角色是否正确，管理员、工作人员、旅客分别对应不同功能入口。
