<template>
  <el-dialog
    :model-value="userDialogVisiable"
    title="用户信息"
    width="520"
    destroy-on-close
    @close="emits('update:userDialogVisiable', false);"
    @open="open"
  >
    <el-form
      :model="data.form"
      :rules="data.rules"
      :label-width="90"
    >
      <el-form-item
        label="用户名"
        prop="userName"
      >
        <el-input
          v-model="data.form.userName"
          autocomplete="off"
          placeholder="请输入用户名"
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
        label="企业编号"
        prop="companyId"
      >
        <el-input
          v-model="data.form.companyId"
          autocomplete="off"
          placeholder="请输入企业编号"
        />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button
          type="primary"
          @click="addData"
        >
          添加
        </el-button>
        <el-button
          type="info"
          @click="emits('update:userDialogVisiable',false)"
        >
          取消
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>
      
<script setup>
import { ref, reactive } from "vue";
import { addComUser } from "@/services/userImf.service";
import { ElMessage } from "element-plus";
import { defineProps, defineEmits } from "vue";

const props = defineProps({
  userDialogVisiable: { type: Boolean, required: true },
});
const emits = defineEmits(["update:userDialogVisiable"]);

const data = reactive({
  form: {},
});

const addData = async () => {
  const imf = await addComUser(data.form);
  if (imf.code === "200") {
    ElMessage.success("添加成功");
    emits("update:userDialogVisiable", false);
  } else {
    ElMessage.error(imf.msg);
  }
};
const open = () => {
  data.form = {
    role: "COM",
  };
};
</script>
      
  <style scoped>
</style>