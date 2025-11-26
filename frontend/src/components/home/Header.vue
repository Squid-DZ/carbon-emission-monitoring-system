<template>
  <div class="headerContainer">
    <div class="logo-box">
      <img src="@/assets/image/CEMS_logo.png" alt="" class="logo">
    </div>
    <div class="title-box">
      <span class="title">数 字 化 碳 排 放 监 控 系 统<br>Carbon emission monitor system</span>
    </div>
    <div style="flex: 1"></div>
    <div class="user-box">
      <el-dropdown @command="handleCommand">
        <span class="el-dropdown-link">
          <img :src="data.user.avatar || defaultAvatar" alt="" class="avatar" />
          {{ data.user.userName }}
          <el-icon class="el-icon--right"><arrow-down /></el-icon>
        </span>
        <template #dropdown>
          <el-dropdown-menu style="width:130px">
            <el-dropdown-item command="userImf">个人信息</el-dropdown-item>
            <el-dropdown-item command="userPsw">修改密码</el-dropdown-item>
            <el-dropdown-item command="userOut">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref, defineEmits, watch } from "vue";
import router from "@/router/index.js";
import defaultAvatar from "@/assets/image/default_avatar.png";

const props = defineProps({
  userImf: {
    type: Object,
  },
});

watch(
  () => props.userImf,
  () => {
    data.user.userName = props.userImf.userName;
    data.user.avatar = props.userImf.avatar;
  },
  { deep: true }
);
const emit = defineEmits(["clickUserImf", "clickUserPsw"]);

const data = reactive({
  user: JSON.parse(localStorage.getItem("code_user")),
});

const handleCommand = (command) => {
  switch (command) {
    case "userImf": {
      emit("clickUserImf");
      break;
    }
    case "userPsw": {
      emit("clickUserPsw");
      break;
    }
    case "userOut": {
      localStorage.removeItem("code_user");
      router.replace("/");
      break;
    }
  }
};
</script>

<style scoped>
.headerContainer {
  height: 75px;
  width: 100%;
  background: #4875c5;

  display: flex;
  align-items: center;
}

.logo-box {
  width: 7%;
  min-width: 70px;
  height: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
}

.logo {
  height: 60%;
}

.title-box {
  height: 100%;

  display: flex;
  align-items: center;
}

.title {
  font-size: 130%;
  font-family: "华文隶书", serif;
  color: aliceblue;
}

.user-box {
  height: 100%;
  margin-right: 4%;
  display: flex;
  align-items: center;
}

.user-box::before {
  content: '|';
  color: white;
  font-weight: 100;
  font-size: 45px;
  height: 100%;
  margin-right: 5px;
}

.avatar {
  height: 44px;
  width: 44px;
  border-radius: 50%;
  margin-right: 12%;
}

.el-dropdown-link {
  cursor: pointer;
  color: var(--el-color-primary);
  display: flex;
  align-items: center;
  color: azure;
  font-weight: 600;
  font-size: 15px;
}

.el-dropdown-link:focus {
  outline: none !important;
}

@media(aspect-ratio < 1) {
  .title {
    font-size: 1rem;
  }
}

@media(width < 500px) {
  .avatar {
    display: none;
  }
}
</style>