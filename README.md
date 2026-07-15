# 学生管理系统 (Student Management System)

一个基于 Java Swing 的桌面学生管理系统，使用 MySQL 作为数据库后端，采用 MVC 分层架构。

## 功能特性

- **管理员登录** — 用户名密码验证，支持回车快捷键提交，最小化时显示系统托盘图标
- **学生成绩管理** — 支持增删改查操作，包含语文、数学、英语、物理、化学、生物六科成绩
- **分页浏览** — 每页 25 条记录，支持上一页/下一页翻页
- **搜索功能** — 按学号模糊查询学生信息
- **成绩排序** — 按平均分升序/降序排列
- **成绩统计** — 按等级分类统计学生人数和占比
  - 90-100 分：优秀
  - 75-89 分：良好
  - 60-74 分：一般
  - 60 分以下：不及格
- **表格样式** — 交替行颜色、自定义表头字体、多行选择

## 技术栈

| 层级 | 技术 |
|------|------|
| 语言 | Java |
| GUI 框架 | Java Swing |
| 数据库 | MySQL 8.0 |
| 数据库驱动 | mysql-connector-java 8.0.31 |
| 构建工具 | Maven |
| 架构模式 | MVC（Service 接口 + 实现类，Handler 事件处理） |

## 项目结构

```
src/main/java/org/roadjava/
├── App.java                          # 入口类
├── entity/
│   ├── AdminDO.java                  # 管理员实体
│   └── StudentDO.java                # 学生实体
├── Service/
│   ├── AdminService.java             # 管理员服务接口
│   ├── StudentService.java           # 学生服务接口
│   └── impl/
│       ├── AdminServiceImpl.java     # 管理员认证实现（JDBC）
│       └── StudentServiceImpl.java   # 学生 CRUD 实现（JDBC）
├── handler/
│   ├── LoginHandler.java             # 登录事件处理
│   ├── MainViewHandler.java          # 主界面事件处理
│   ├── AddStudentViewHandler.java    # 添加学生事件处理
│   └── UpdateStudentViewHandler.java # 修改学生事件处理
├── student/view/
│   ├── LoginView.java                # 登录窗口
│   ├── MainView.java                 # 主数据表格窗口
│   ├── AddStudentView.java           # 添加学生对话框
│   ├── UpdateStudentView.java        # 编辑学生对话框
│   ├── StatisticView.java            # 成绩统计对话框
│   └── ext/
│       ├── MainViewTable.java        # 自定义 JTable 样式
│       ├── MainViewTableModel.java   # 单例表格模型
│       └── MainViewCellRender.java   # 交替行颜色渲染器
├── req/
│   └── StudentRequest.java           # 分页/搜索请求 DTO
├── res/
│   └── TableDTO.java                 # 分页结果 DTO
└── util/
    └── DBUtil.java                   # JDBC 工具类
```

## 环境要求

- JDK 8 或以上
- Maven 3.x
- MySQL 8.0

## 快速开始

### 1. 克隆项目

```bash
git clone https://github.com/你的用户名/stu.git
cd stu
```

### 2. 初始化数据库

在 MySQL 中执行以下 SQL：

```sql
CREATE DATABASE student_manage DEFAULT CHARACTER SET utf8mb4;

USE student_manage;

-- 管理员表
CREATE TABLE manager (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_name VARCHAR(50) NOT NULL,
    pwd VARCHAR(50) NOT NULL
);

-- 插入默认管理员账号
INSERT INTO manager (user_name, pwd) VALUES ('admin', 'admin');

-- 学生成绩表
CREATE TABLE student_scores (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(50) NOT NULL,
    chinese DOUBLE DEFAULT 0,
    math DOUBLE DEFAULT 0,
    english DOUBLE DEFAULT 0,
    physics DOUBLE DEFAULT 0,
    chemistry DOUBLE DEFAULT 0,
    biology DOUBLE DEFAULT 0,
    avg_score DOUBLE DEFAULT 0
);
```

### 3. 修改数据库配置

编辑 `src/main/java/org/roadjava/util/DBUtil.java`，修改数据库连接信息：

```java
private static final String URL = "jdbc:mysql://localhost:3306/student_manage?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";
private static final String PWD = "你的密码";
```

### 4. 编译运行

```bash
mvn clean compile exec:java -Dexec.mainClass="org.roadjava.student.view.LoginView"
```

或者在 IDE 中直接运行 `LoginView.java` 的 `main` 方法。

## 使用说明

1. 启动程序后进入登录界面，默认账号 `admin`，密码 `admin`
2. 登录成功后进入主界面，可查看所有学生成绩
3. 通过工具栏按钮进行添加、修改、删除、搜索、排序、统计等操作
4. 添加/修改时，成绩范围为 0-100，系统自动计算平均分和等级

## 开源协议

MIT License
