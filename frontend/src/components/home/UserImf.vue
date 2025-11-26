<template>
  <el-dialog
    :model-value="userImfVisiable"
    title="个人信息"
    width="520"
    destroy-on-close
    @close="close"
    @open="load"
  >
    <div style="display: flex; justify-content: center;">
      <el-upload
        class="avatar-uploader"
        action="http://localhost:9090/files/upload"
        :headers="data.uploadHeader"
        :show-file-list="false"
        :on-success="handleAvatarSuccess"
      >
        <img
          v-if="data.form.avatar"
          :src="data.form.avatar"
          class="avatar"
        />
        <el-icon
          v-else
          class="avatar-uploader-icon"
        >
          <Plus />头像
        </el-icon>
      </el-upload>
    </div>

    <el-form
      :model="data.form"
      :rules="data.rules"
      :label-width="90"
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
        label="姓名"
        prop="userName"
      >
        <el-input
          v-model="data.form.userName"
          autocomplete="off"
          placeholder="请输入姓名"
        />
      </el-form-item>
      <el-form-item
        label="邮箱"
        prop="email"
      >
        <el-input
          v-model="data.form.email"
          autocomplete="off"
          placeholder="请输入邮箱"
        />
      </el-form-item>
      <el-form-item
        label="身份"
        prop="role"
      >
        <el-input
          v-model="data.roleOption[data.form.role]"
          autocomplete="off"
          disabled
        />
      </el-form-item>
      <el-form-item
        label="部门号"
        prop="sectorId"
      >
        <el-input
          v-model="data.form.sectorId"
          autocomplete="off"
          disabled
        />
      </el-form-item>
    </el-form>

    <template #footer>
      <div class="dialog-footer">
        <el-button
          type="info"
          @click="emits('update:userImfVisiable', false)"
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
const props = defineProps({
  userImfVisiable: {
    type: Boolean,
    required: true,
    default: false,
  },
});
const emits = defineEmits(["update:userImfVisiable", "userImfChange"]);
const close = () => {
  emits("update:userImfVisiable", false);
  data.form = [];
};

const data = reactive({
  form: {},
  roleOption: { COM: "企业", REG: "管理部门", VIS: "群众" },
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
  },
  uploadHeader: { token: JSON.parse(localStorage.getItem("code_user")).token },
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

const handleAvatarSuccess = async (res) => {
  data.form.avatar = res.data;
  const imf = await updateUserAvatar(data.form.userId, res.data);
  if (res.code === "200") {
    // 更新localStorage
    let code_user = JSON.parse(localStorage.getItem("code_user"));
    code_user.avatar = res.data;
    localStorage.setItem("code_user", JSON.stringify(code_user));
    // 触发兄弟更新
    const userImf = {
      userName: data.form.userName,
      avatar: data.form.avatar,
    };
    emits("userImfChange", userImf);
    ElMessage.success("头像上传成功");
  } else {
    ElMessage.error("上传失败");
  }
};

const saveUserImf = async () => {
  const imf = await updateUserImf(data.form);
  if (imf.code === "200") {
    // 触发兄弟更新
    const userImf = {
      userName: data.form.userName,
      avatar: data.form.avatar,
    };
    emits("userImfChange", userImf);
    ElMessage.success("修改成功");
    emits("update:userImfVisiable", false);
  } else {
    ElMessage.error("修改失败");
  }
};
</script>

<style scoped>
el-form {
  padding-right: 40px;
  padding-top: 20px;
}

.avatar-uploader .avatar {
  width: 178px;
  height: 178px;
  display: block;
  border-radius: 50%;
}
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
}
</style>