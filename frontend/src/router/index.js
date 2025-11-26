import component from "element-plus/es/components/tree-select/src/tree-select-option.mjs";
import { createWebHistory, createRouter } from "vue-router";

const routes = [
  { path: "/", redirect: "/login" },
  {
    path: "/login",
    name: "login",
    meta: { title: "登录" },
    component: () => import("../views/auth/Login.vue"),
  },
  {
    path: "/register",
    name: "register",
    meta: { title: "注册" },
    component: () => import("../views/auth/Register.vue"),
  },
  {
    path: "/system",
    name: "system",
    meta: { title: "首页", requiresAuth: true },
    component: () => import("../views/home/home.vue"),
    children: [
      {
        path: "national-data-screen",
        name: "NationalDataScreen",
        meta: { title: "全国数据大屏" },
        component: () => import("../views/dataScreen/NationalDataScreen.vue"),
      },
      {
        path: "enterprise-data-screen",
        name: "EnterpriseDataScreen",
        meta: { title: "企业数据大屏" },
        component: () => import("../views/dataScreen/EnterpriseDataScreen.vue"),
      },
      {
        path: "key-equipment",
        name: "KeyEquipment",
        meta: { title: "重点设备碳排数据" },
        component: () => import("../views/data/KeyEquipment.vue"),
      },
      {
        path: "enterprise-data",
        name: "EnterpriseData",
        meta: { title: "企业碳排数据" },
        component: () => import("../views/data/EnterpriseData.vue"),
      },
      {
        path: "footprint",
        name: "Footprint",
        meta: { title: "碳足迹" },
        component: () => import("../views/footprint/Footprint.vue"),
      },
      {
        path: "equipment",
        name: "Equipment",
        meta: { title: "设备管理" },
        component: () => import("../views/equipment/Equipment.vue"),
      },
      {
        path: "user",
        name: "User",
        meta: { title: "用户管理" },
        component: () => import("../views/user/User.vue"),
      },
      {
        path: "notice",
        name: "Notice",
        meta: { title: "政策通知" },
        component: () => import("../views/notice/Notice.vue"),
      },
      {
        path: "warning",
        name: "Warning",
        meta: { title: "监测预警" },
        component: () => import("../views/warning/Warning.vue"),
      },
    ],
  },
  {
    path: "/test",
    name: "test",
    component: () => import("../components/common/DataRangePicker.vue"),
  },
  {
    path: "/404",
    name: "NotFound",
    meta: { title: "404找不到页面" },
    component: () => import("../views/404.vue"),
  },
  { path: "/:pathMatch(.*)", redirect: "/404" },
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
});
router.beforeEach((to, from, next) => {
  const user = localStorage.getItem("code_user"); // 从 localStorage 中获取用户信息
  const isLoggedIn = !!user; // 判断用户是否登录

  if (to.meta.requiresAuth && !isLoggedIn) {
    next("/login");
  } else {
    document.title = to.meta.title + " · 碳排放监控系统";
    next();
  }
});
export default router;
