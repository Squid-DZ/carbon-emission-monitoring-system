import { defineStore } from "pinia";
import request from "../utils/request";
import { ref } from "vue";
import { ElMessage } from "element-plus";
import router from "@/router";

export const useAuthStore = defineStore(
  "auth",
  () => {
    // 声明数据
    const userId = ref();
    const userName = ref();
    const avatar = ref();
    const token = ref();
    // 声明操作数据方法
    const login = async (form) => {
      const imf = await request.post("/auth/login", form);
      if (imf.code === "200") {
        userId.value = imf.data.userId;
        userName.value = imf.data.userName;
        avatar.value = imf.data.avatar;
        token.value = imf.data.token;
        ElMessage.success("登录成功");
        setTimeout(() => {
          router.push("/system");
        }, 500);
      } else {
        ElMessage.error(imf.msg);
      }
    };
    // 返回用户id
    const register = async (form, code) => {
      console.log(form, code);
      const imf = await request.post("/auth/register?code=" + code, form);
      if (imf.code === "200") {
        return imf.data.userId;
      } else {
        ElMessage.error(imf.msg);
        return null;
      }
    };

    const sendVertifyCode = async (email) => {
      const imf = await request.post("/auth/sendVerifyCode?email=" + email);
      console.dir(imf);
      if (imf.code === "200") {
        ElMessage.success("验证码已发送");
      } else {
        ElMessage.error(imf.msg);
      }
    };
    // 声明getters相关

    return {
      userId,
      userName,
      avatar,
      token,
      login,
      sendVertifyCode,
      register,
    };
  },
  {
    persist: {
      key: "code_user",
      pick: ["userId", "userName", "token", "avatar"],
    },
  }
);
