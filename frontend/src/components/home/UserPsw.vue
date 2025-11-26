<template>
  <el-dialog
    :model-value="userPswVisiable"
    title="修改密码"
    width="500"
    destroy-on-close
    @close="close"
    @open="load"
  >
    <el-form
      :model="data.form"
      :rules="data.rules"
      :label-width="80"
    >
      <el-form-item
        label="账号"
        prop="userId"
      >
        <el-input
          v-model="data.form.userId"
          autocomplete="off"
          disabled
        />
      </el-form-item>
      <el-form-item
        label="密码"
        prop="password"
      >
        <el-input
          v-model="data.form.password"
          autocomplete="off"
          placeholder="请输入密码"
        />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button
          type="info"
          @click="emits('update:userPswVisiable', false)"
        >
          取消
        </el-button>
        <el-button
          type="primary"
          @click="saveUserImf"
        >
          确认修改
        </el-button>
      </div>
    </template>

  </el-dialog>
</template>

<script setup>
import { reactive, ref, watch, defineProps, computed, defineEmits } from "vue";
import {
  getUserImf,
  updateUserAvatar,
  updateUserImf,
} from "@/services/userImf.service.js";
import { ElMessage } from "element-plus";
import router from "@/router/index.js";

const props = defineProps({
  userPswVisiable: {
    type: Boolean,
    required: true,
    default: false,
  },
});
const emits = defineEmits(["update:userPswVisiable"]);
const close = () => {
  emits("update:userPswVisiable", false);
};

const data = reactive({
  form: {},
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
  },
});

const load = async () => {
  const code_user = JSON.parse(localStorage.getItem("code_user"));
  const imf = await getUserImf(code_user.userId);
  if (imf.code == "200") {
    data.form = imf.data;
  } else {
    ElMessage.error("系统错误");
  }
};
const saveUserImf = async () => {
  const imf = await updateUserImf(data.form);
  if (imf.code === "200") {
    ElMessage.success("修改成功,请重新登录");
    setTimeout(() => {
      localStorage.removeItem("code_user");
      router.replace("/");
    }, 3000);
  } else {
    ElMessage.error("修改失败");
  }
};
</script>

<style>
</style>