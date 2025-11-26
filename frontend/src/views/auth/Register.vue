<template>
  <div class="container">
    <div class="header">
      <div class="logo-box">
        <img src="@/assets/image/CEMS_logo.png" alt="" class="logo">
      </div>
      <div class="title-box">
        <span class="title">数 字 化 碳 排 放 监 控 系 统<br>Carbon emission monitor system</span>
      </div>
    </div>

    <div class="content">
      <div class="form-box">
        <div class="formbox-title"><span>欢迎注册</span></div>
        <div style="width: 80%;margin: 5% 10% 20% 10%">
          <el-form :model="data.form" ref="formRef" :rules="data.rules" destroy-on-close>
            <el-form-item prop="userName">
              <el-input size="large" v-model="data.form.userName" placeholder="请输入姓名"
                prefix-icon="UserFilled"></el-input>
            </el-form-item>
            <el-form-item prop="email">
              <el-input size="large" v-model="data.form.email" placeholder="请输入电子邮箱" prefix-icon="Message"></el-input>
            </el-form-item>
            <el-form-item prop="code">
              <el-input size="large" v-model="data.form.code" placeholder="请输入邮箱验证码" prefix-icon="CircleCheck">
                <template #append>
                  <el-button @click="sendCode(data.form.email)" :disabled="countdown > 0">{{ countdown > 0 ?
                    `${countdown}秒后重试` : '获取验证码' }}</el-button>
                </template>
              </el-input>
            </el-form-item>
            <el-form-item prop="role">
              <el-select v-model="data.form.role" placeholder="请选择身份" size="large">
                <template #prefix>
                  <el-icon>
                    <Key />
                  </el-icon>
                </template>
                <el-option v-for="(item, index) in data.roleOption" :key="index" :label="item.lable"
                  :value="item.value"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item prop="regulator_id" v-if="data.form.role == 'REG'">
              <el-input size="large" v-model="data.form.regulatorId" placeholder="请输入部门号"
                prefix-icon="OfficeBuilding"></el-input>
            </el-form-item>
            <el-form-item prop="computer_id" v-if="data.form.role == 'COM'">
              <el-input size="large" v-model="data.form.companyId" placeholder="请输入企业号"
                prefix-icon="OfficeBuilding"></el-input>
            </el-form-item>
            <el-form-item prop="password">
              <el-input size="large" v-model="data.form.password" placeholder="请输入密码" prefix-icon="Lock" type="password"
                show-password></el-input>
            </el-form-item>
            <el-form-item prop="confirmPassword">
              <el-input size="large" v-model="data.form.confirmPassword" placeholder="请确认密码" prefix-icon="Lock"
                type="password" show-password></el-input>
            </el-form-item>

          </el-form>

          <el-button @click="register(data.form, data.form.code)" size="large" style="width: 100%"
            type="primary">注册</el-button>
          <div style="position: relative;margin-top: 15px; text-align: center;">
            <a href="/login" style="text-decoration: none; color: #777777">返回登录页</a>
          </div>
        </div>
      </div>
    </div>
    <el-dialog v-model="dialogVisible" title="注册成功" width="500" :show-close="false" :close-on-click-modal="false">
      <span>注册成功 , 您的账号为：{{ userId }} , 请重新登录</span>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="dialogVisible = false, router.replace('/login')">
            确认
          </el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref, onBeforeUnmount } from "vue";
import { ElMessage } from "element-plus";
import { useAuthStore } from "@/store/auth";
import router from "@/router";

const validatePass = (rule, value, callback) => {
  if (value == null) {
    callback(new Error("请确认密码"));
  } else if (value !== data.form.password) {
    callback(new Error("两次输入的密码不一致"));
  } else {
    callback();
  }
};
const data = reactive({
  form: {},
  roleOption: [
    { lable: "企业", value: "COM" },
    { lable: "管理部门", value: "REG" },
    { lable: "群众", value: "VIS" },
  ],
  rules: {
    userName: [
      {
        required: true,
        message: "请输入姓名",
        trigger: "blur",
      },
    ],
    email: [
      {
        required: true,
        message: "请输入电子邮箱",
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
    companyId: [
      {
        required: true,
        message: "请输入企业号",
        trigger: "blur",
      },
    ],
    regulatorId: [
      {
        required: true,
        message: "请输入部门号",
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
    confirmPassword: [
      {
        validator: validatePass,
        trigger: "blur",
      },
    ],
  },
});

const formRef = ref();
const authStore = useAuthStore();
const dialogVisible = ref(false);
const userId = ref("");
const register = async (form, code) => {
  userId.value = "";
  formRef.value.validate(async (valid) => {
    if (valid) {
      userId.value = await authStore.register(form, code);
      if (userId.value !== "") {
        dialogVisible.value = true;
      }
    }
  });
};
const countdown = ref(0);
const countdownStart = () => {
  countdown.value = 30;
  const timer = setInterval(() => {
    countdown.value--;
    if (countdown.value <= 0) {
      clearInterval(timer);
    }
  }, 1000);
};

const sendCode = (email) => {
  authStore.sendVertifyCode(email);
  countdownStart();
};
</script>

<style scoped>
.container {
  position: absolute;
  width: 100vw;
  height: 100vh;


  background-image: url(@/assets/image/register_bg.jpg);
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
  margin-top: 0%;
  overflow: hidden;
  position: relative;
}

.form-box {
  width: 75%;
  height: 90%;
  max-width: 450px;
  background-color: hsla(0, 100%, 100%, 0.75);

  border-radius: 6%;
  box-shadow: 0 0 20px #788292;

  position: absolute;
  left: 50%;
  top: 50%;
  transform: translate(-50%, -50%);
}

.formbox-title {
  padding: 5% 0% 3%;
  color: #141414;
  font-size: 27px;
  line-height: 32px;
  text-align: center;
}

.form-box .el-form-item {
  margin-bottom: 18px;
}

@media(aspect-ratio <1) {
  .header {
    justify-content: center;
  }

  .title {
    font-size: 140%;
  }

}
</style>