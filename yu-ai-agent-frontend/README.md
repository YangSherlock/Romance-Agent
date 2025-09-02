# Yu AI Agent Frontend

一个基于 Vue3 的 AI 智能体前端应用，提供两个不同的 AI 应用：AI 恋爱大师和 AI 超级智能体。

## 功能特性

- 🏠 **主页**：应用选择界面，可以切换不同的 AI 应用
- 💕 **AI 恋爱大师**：专业的恋爱咨询助手，提供情感建议和恋爱技巧
- 🤖 **AI 超级智能体**：功能强大的 AI 助手，可以解决各种问题和任务
- ⚡ **实时对话**：基于 SSE (Server-Sent Events) 的实时流式对话
- 📱 **响应式设计**：支持桌面端和移动端
- 🎨 **现代化 UI**：美观的渐变背景和毛玻璃效果

## 技术栈

- **Vue 3** - 渐进式 JavaScript 框架
- **Vue Router** - 官方路由管理器
- **Axios** - HTTP 客户端
- **Vite** - 现代化构建工具
- **SSE** - 服务器发送事件，实现实时通信

## 项目结构

```
yu-ai-agent-frontend/
├── public/
├── src/
│   ├── api/
│   │   └── index.js          # API 接口封装
│   ├── router/
│   │   └── index.js          # 路由配置
│   ├── views/
│   │   ├── Home.vue          # 主页组件
│   │   ├── LoveApp.vue       # AI 恋爱大师页面
│   │   └── ManusApp.vue      # AI 超级智能体页面
│   ├── App.vue               # 根组件
│   ├── main.js               # 入口文件
│   └── style.css             # 全局样式
├── index.html                # HTML 模板
├── package.json              # 项目配置
├── vite.config.js            # Vite 配置
└── README.md                 # 项目说明
```

## 安装和运行

### 前提条件

- Node.js (版本 16 或更高)
- npm 或 yarn

### 安装依赖

```bash
npm install
```

### 启动开发服务器

```bash
npm run dev
```

应用将在 `http://localhost:3000` 启动。

### 构建生产版本

```bash
npm run build
```

### 预览生产版本

```bash
npm run preview
```

## 后端接口

本项目需要配合后端 API 使用，后端接口地址为：`http://localhost:8123/api`

### API 接口说明

1. **AI 恋爱大师 SSE 接口**
   - 路径：`/ai/love_app/chat/sse`
   - 方法：GET
   - 参数：
     - `message`: 用户消息
     - `chatId`: 聊天室 ID
   - 返回：SSE 流式数据

2. **AI 超级智能体接口**
   - 路径：`/ai/manus/chat`
   - 方法：GET
   - 参数：
     - `message`: 用户消息
   - 返回：SSE 流式数据

## 使用说明

1. **访问主页**：启动应用后，首先看到应用选择界面
2. **选择应用**：点击相应的卡片进入对应的 AI 应用
3. **开始对话**：在输入框中输入问题，按回车或点击发送按钮
4. **实时响应**：AI 会通过 SSE 实时流式返回回答
5. **返回主页**：点击左上角的返回按钮回到主页

## 特性说明

### AI 恋爱大师
- 自动生成唯一的聊天室 ID
- 专注于恋爱和情感咨询
- 粉色渐变主题设计
- 实时流式对话体验

### AI 超级智能体
- 通用 AI 助手功能
- 支持各种问题和任务
- 蓝紫色渐变主题设计
- 实时流式对话体验

### 响应式设计
- 桌面端：侧边布局，宽屏体验
- 移动端：垂直布局，触屏优化
- 自适应消息气泡宽度
- 优化的输入体验

## 开发说明

### 添加新的 AI 应用

1. 在 `src/views/` 目录下创建新的 Vue 组件
2. 在 `src/router/index.js` 中添加路由配置
3. 在 `src/views/Home.vue` 中添加应用卡片
4. 在 `src/api/index.js` 中添加对应的 API 接口

### 自定义样式

- 全局样式在 `src/style.css` 中定义
- 组件样式使用 scoped 样式
- 支持 CSS 变量和现代 CSS 特性

## 浏览器支持

- Chrome (推荐)
- Firefox
- Safari
- Edge

## 许可证

MIT License

## 作者

Yu