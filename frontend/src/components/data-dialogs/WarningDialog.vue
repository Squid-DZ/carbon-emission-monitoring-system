<template>
  <el-dialog
    :model-value="warningDialogVisiable"
    :title="`发送预警信息-${props.companyId}`"
    width="520"
    destroy-on-close
    @open="onOpen">
    <el-form
      :model="data.formData"
      ref="form"
      :rules="rules"
      label-width="80px"
      :inline="false"
      size="default">
      <el-form-item label="收件人" prop="recipient">
        <el-input v-model="props.companyName" disabled></el-input>
      </el-form-item>
      <el-form-item label="主题" prop="subject">
        <el-input
          v-model="data.formData.subject"
          placeholder="请输入主题"></el-input>
      </el-form-item>
      <el-form-item label="正文" props="text">
        <el-input
          v-model="data.formData.text"
          type="textarea"
          placeholder="请输入正文"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="onSubmit">发送</el-button>
        <el-button @click="emits('update:warningDialogVisiable', false)">
          取消
        </el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
</template>

<script setup>
import { ref, reactive } from "vue";
import { ElMessage } from "element-plus";
import { defineProps, defineEmits } from "vue";
import { sendWarningEmail } from "@/services/warning.service";
const props = defineProps({
  warningDialogVisiable: {
    required: true,
    type: Boolean,
  },
  companyId: {
    required: true,
    type: String,
  },
  companyName: {
    required: true,
    type: String,
  },
});

const emits = defineEmits(["update:warningDialogVisiable"]);

const data = reactive({
  title: "",
  formData: {
    subject: "",
    text: "",
  },
});

const onOpen = () => {
  console.log(props);

  data.formData.subject = "";
  data.formData.text = "";
};

const onSubmit = async () => {
  data.formData.companyId = props.conpanyId;
  const res = await sendWarningEmail(
    props.companyId,
    data.formData.subject,
    data.formData.text
  );
  if (res.code === "200") {
    ElMessage.success("已发送");
  } else {
    ElMessage.error(res.msg);
  }
};
</script>

<style scoped></style>
