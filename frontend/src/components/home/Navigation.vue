<template>
  <div class="NavigationContainer">
    <!--   router属性设置重定向，index设置网址,default-active可以设置激活项，
       保证刷新页面时默认激活当前路径的选项（高亮）,default-openeds可以设置默认打开的项     -->
    <el-menu
      style="border: 0"
      router
      :collapse="isCollapse"
      :default-active="router.currentRoute.value.path"
      :default-openeds="['1', '2']">
      <el-sub-menu index="2">
        <template #title>
          <el-icon>
            <DocumentCopy />
          </el-icon>
          <span>碳排数据</span>
        </template>
        <el-menu-item index="/system/enterprise-data">
          <el-icon>
            <School />
          </el-icon>
          企业数据
        </el-menu-item>
        <el-menu-item index="/system/key-equipment">
          <el-icon>
            <Place />
          </el-icon>
          重点设备
        </el-menu-item>
      </el-sub-menu>
      <el-menu-item index="/system/equipment">
        <el-icon>
          <Odometer />
        </el-icon>
        <template #title>设备管理</template>
      </el-menu-item>
      <el-menu-item index="/system/footprint">
        <el-icon>
          <Promotion />
        </el-icon>
        <template #title>碳足迹</template>
      </el-menu-item>
      <el-menu-item index="/system/user">
        <el-icon>
          <User />
        </el-icon>
        <template #title>用户管理</template>
      </el-menu-item>
      <el-menu-item index="/system/notice">
        <el-icon>
          <View />
        </el-icon>
        <template #title>政策通知</template>
      </el-menu-item>
      <el-menu-item index="/system/warning">
        <el-icon>
          <Bell />
        </el-icon>
        <template #title>监测预警</template>
      </el-menu-item>
    </el-menu>
  </div>
</template>

<script setup>
import router from "@/router";
import { onUnmounted, ref } from "vue";
const isCollapse = ref(false);
// 根据页面大小改变导航栏
const navigationCollapse = () => {
  const width = document.documentElement.clientWidth;
  const height = document.documentElement.clientHeight;
  if (width / height < 1) {
    isCollapse.value = true;
  } else {
    isCollapse.value = false;
  }
};
navigationCollapse();
window.addEventListener("resize", navigationCollapse);

onUnmounted(() => {
  window.removeEventListener("resize", navigationCollapse);
});
</script>

<style scoped>
.NavigationContainer {
  height: auto;
  border: 1px solid #ddd;
  height: calc(100vh - 75px);
  background-color: white;
}
</style>
