# 碳排放监测系统

​	碳排放系统平台

## 项目描述

​	采用前后端分离架构，集成碳排放监测、设备管理、碳足迹分析、政策通知、预警发放等等功能模块，实现对碳排放数据的处理、分析和可视化，提供数据支持，辅助减排决策。

## 技术栈

Vue3、Pinia、Typescript、Capacity

## 技术要点

- 使用Pinia管理用户状态，通过惰性加载与持久化策略，减少冗余API请求。
- 封装通用组件（弹窗/状态栏/图表/选择器等）并适配响应式布局，提升复用性与拓展性。
- 使用自定义指令对图片进行懒加载；使用节流控制图表缩放，优化页面渲染性能。
- 封装Axios，配置基准URL与超时，统一请求与错误处理，扩展批量请求与请求重试能力。
- 使用Vue-Router进行路由嵌套、路由守卫以及按需加载。

## 项目页面演示（部分）

### 登录页面

<img src=".\images\登录（竖屏）.png" alt="登录（竖屏）" style="zoom:50%;" /><img src=".\images\登录.png" alt="登录" style="zoom: 33%;" />

### 注册页面

<img src=".\images\注册.png" alt="注册" style="zoom:67%;" />

### 碳排放数据

<img src=".\images\碳排放数据（竖屏）.png" alt="碳排放数据（竖屏）" style="zoom:50%;" /><img src=".\images\碳排放数据（竖屏1）.png" alt="碳排放数据（竖屏1）" style="zoom: 50%;" /><img src=".\images\碳排放数据.png" alt="碳排放数据" style="zoom: 40%;" />

### 政策通知

<img src=".\images\QQ_1766588921028.png" alt="QQ_1766588921028" style="zoom:50%;" /><img src=".\images\通知公告（竖屏）.png" alt="通知公告（竖屏）" style="zoom:50%;" />

