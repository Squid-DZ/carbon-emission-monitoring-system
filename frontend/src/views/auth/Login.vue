<template>
  <div class="container">
    <div class="header">
      <div class="logo-box">
        <img src="@/assets/image/CEMS_logo.png" alt="" class="logo" />
      </div>
      <div class="title-box">
        <span class="title">
          数 字 化 碳 排 放 监 控 系 统
          <br />
          Carbon emission monitor system
        </span>
      </div>
    </div>

    <div class="content">
      <div class="form-box">
        <div class="formbox-title"><span>欢迎登录</span></div>
        <div style="width: 80%; margin: 10% 10% 20% 10%">
          <el-form
            :model="data.form"
            ref="formRef"
            :rules="data.rules"
            destroy-on-close>
            <el-form-item prop="userId">
              <el-input
                size="large"
                v-model="data.form.userId"
                placeholder="请输入账号"
                prefix-icon="User"></el-input>
            </el-form-item>
            <el-form-item prop="password">
              <el-input
                size="large"
                v-model="data.form.password"
                placeholder="请输入密码"
                prefix-icon="Lock"
                type="password"
                show-password></el-input>
            </el-form-item>
            <el-form-item prop="role">
              <el-select
                v-model="data.form.role"
                placeholder="请选择身份"
                size="large">
                <el-option
                  v-for="(item, index) in data.roleOption"
                  :key="index"
                  :label="item.label"
                  :value="item.value"></el-option>
              </el-select>
            </el-form-item>
          </el-form>

          <el-button
            @click="login(data.form)"
            size="large"
            style="width: 100%"
            type="primary">
            登录
          </el-button>
          <div style="position: relative; margin-top: 15px; text-align: center">
            <a href="/register" style="text-decoration: none; color: #777777">
              注册新账号
            </a>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import { ElMessage } from "element-plus";
import { useAuthStore } from "@/store/auth";

const data = reactive({
  form: {
    userId: "",
    password: "",
    role: "",
  },
  roleOption: [
    { label: "企业", value: "COM" },
    { label: "管理部门", value: "REG" },
    { label: "群众", value: "VIS" },
  ],
  rules: {
    userId: [
      {
        required: true,
        message: "请输入账号",
        trigger: "blur",
      },
    ],
    password: [
      {
        required: true,
        message: "请输入密码",
        trigger: "blur",
      },
    ],
    role: [
      {
        required: true,
        message: "请选择身份",
        trigger: "change",
      },
    ],
  },
});
const formRef = ref();

const authStore = useAuthStore();
const login = (form) => {
  formRef.value.validate((valid) => {
    if (valid) {
      authStore.login(form);
    }
  });
};
</script>

<style scoped>
.container {
  position: absolute;
  width: 100vw;
  height: 100vh;

  background-image: url(@/assets/image/login_bg.jpg);
  background-size: cover;
  background-position: left bottom;
  background-repeat: no-repeat;

  overflow-y: auto;
  overflow-x: auto;
}

.header {
  width: 100%;
  height: 15%;

  display: flex;

  background-color: hsla(0, 100%, 100%, 0.8);
  box-shadow: 0 0 10px #788292;
}

.logo-box {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 10%;
  min-width: 80px;
  aspect-ratio: 1;
  flex-shrink: 0;
}

.logo {
  height: 60%;
  max-width: 80px;
}

.title-box {
  height: 100%;

  display: flex;
  align-items: center;
}

.title {
  font-size: 195%;
  font-family: "华文隶书", serif;
}

.content {
  width: 100%;
  height: 85%;
  overflow: hidden;
  box-sizing: border-box;
  position: relative;
}

.form-box {
  width: 52%;
  height: 69%;
  min-width: 300px;
  max-width: 360px;
  min-height: 390px;
  background-color: hsla(0, 100%, 100%, 0.8);

  border-radius: 6%;
  box-shadow: 1px 1px 20px #788292;

  position: absolute;
  left: 17%;
  top: 13%;
}

@media (aspect-ratio <1) {
  .form-box {
    left: 50%;
    top: 50%;
    transform: translate(-50%, -60%);
  }

  .header {
    justify-content: center;
  }

  .title {
    font-size: 140%;
  }
}

.formbox-title {
  padding: 15% 0 0;
  color: #141414;
  font-size: 27px;
  line-height: 32px;
  text-align: center;
}
</style>
