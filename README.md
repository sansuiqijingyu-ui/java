# 校园可持续时尚交换平台

## 项目简介
这是一个面向大学生的**可持续时尚交换平台**。同学们可以发布闲置的衣服、鞋子、配饰，与其他同学进行交换，减少浪费，践行绿色校园理念。

主题新颖：结合环保与校园生活，区别于传统图书借阅、失物招领。

## 技术栈
- Spring Boot **4.1.1**
- Java **21**
- MySQL 8
- Maven
- Thymeleaf + Bootstrap 5
- Spring Data JPA

## 项目结构
```
src/main/java/com/campus/fashionswap/
├── controller/FashionItemController.java   # 控制层
├── entity/FashionItem.java                 # 实体类
├── repository/FashionItemRepository.java   # 数据访问层
├── service/FashionItemService.java         # 业务层
└── FashionSwapApplication.java             # 启动类
src/main/resources/
├── application.yml                         # 配置文件
├── templates/                              # Thymeleaf 页面
│   ├── index.html      # 首页
│   ├── list.html       # 列表 + 搜索
│   ├── add.html        # 新增
│   ├── edit.html       # 编辑
│   └── view.html       # 详情
└── static/css/style.css
```

## 核心功能（CRUD）
- **新增**：发布交换物品
- **查询**：列表展示 + 标题模糊搜索 + 详情查看
- **修改**：编辑物品信息、标记已交换
- **删除**：删除物品

所有操作通过页面完成，并与 MySQL 真实交互。

## 拓展功能
- 美观首页（绿色环保主题：平台统计、分类导航、交换流程介绍）
- 组合筛选：标题模糊搜索 + 分类 + 状态，可任意搭配
- 状态管理（可交换 / 已交换 / 已下架）
- 操作结果提示（Flash Message）
- 表单验证（前端 required + 后端 Bean Validation 双重校验）
- 统一 404 页面（@ControllerAdvice 全局异常处理）
- 响应式 Bootstrap 界面（桌面 / 手机自适应）

## 运行步骤
1. 创建数据库：
   ```sql
   CREATE DATABASE fashion_swap CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
2. 修改 `src/main/resources/application.yml` 中的数据库用户名和密码。
3. 运行 `FashionSwapApplication` 或执行：
   ```bash
   mvn spring-boot:run
   ```
4. 浏览器访问：http://localhost:8080

## 现场演示建议
1. 介绍项目主题与分层结构
2. 演示新增、查询（搜索）、修改、删除
3. 展示首页与详情页
4. 说明使用 AI 辅助生成代码后，本人进行了检查、调整字段、优化页面样式和验证逻辑

## AI 使用说明
本项目借助 AI 工具完成基础代码生成（实体、分层、页面），本人独立完成选题、需求梳理、数据库设计、页面细节优化、运行调试与功能验证。

---
**适合期中考核，功能完整、界面美观、主题新颖。**
