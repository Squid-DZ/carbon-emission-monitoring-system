<template>
  <el-dialog
    :modelValue="noticeDialogVisiable"
    title="公告信息"
    destroy-on-close
    @close="emits('update:noticeDialogVisiable', false)"
    @open="open">
    <el-form :model="data.form" :rules="data.rules" :label-width="40">
      <el-form-item label="标题" prop="title">
        <el-input v-model="data.form.title" autocomplete="off" placeholder="请输入标题" />
      </el-form-item>
      <el-form-item label="作者" prop="author">
        <el-input
          v-model="data.form.author"
          type="text"
          autocomplete="off"
          placeholder="请输入作者"
          disabled />
      </el-form-item>
      <el-form-item label="封面">
        <el-upload
          action="http://localhost:9090/files/upload"
          list-type="picture"
          :on-success="handleImageSuccess">
          <el-button type="primary">上传封面</el-button>
        </el-upload>
      </el-form-item>
      <el-form-item label="简介" prop="description">
        <el-input
          v-model="data.form.description"
          type="textarea"
          autocomplete="off"
          placeholder="请输入简介" />
      </el-form-item>
      <el-form-item label="内容" prop="content">
        <div style="border: 1px solid #ccc; width: 100%">
          <toolbar style="border-bottom: 1px solid #ccc" :editor="editorRef" :mode="mode" />
          <Editor
            style="height: 300px; overflow-y: hidden"
            v-model="data.form.content"
            :mode="mode"
            :default-config="editorConfig"
            @onCreated="handleCreated" />
        </div>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button type="primary" @click="saveData">发布</el-button>
        <el-button type="info" @click="emits('update:noticeDialogVisiable', false)">取消</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, reactive, onBeforeUnmount, shallowRef } from "vue";
import { addNotice, updateNotice } from "@/services/notice.service";
import { ElMessage } from "element-plus";
import { defineProps, defineEmits } from "vue";

import "@wangeditor/editor/dist/css/style.css";
import { Editor, Toolbar } from "@wangeditor/editor-for-vue";

const props = defineProps({
  noticeDialogVisiable: { type: Boolean, required: true },
  rowNotice: { type: Object, default: null },
});
const emits = defineEmits(["update:noticeDialogVisiable", "updateSuccess", "addSuccess"]);
const user = JSON.parse(localStorage.getItem("code_user"));
const data = reactive({
  form: { author: user.userName },
  isAdd: props.rowNotice == null,
  isUpdate: Object.prototype.toString.call(props.rowNotice) === "[object Object]",
});

const saveData = async () => {
  let imf;
  if (data.isAdd) {
    imf = await addNotice(data.form);
    if (imf.code === "200") {
      ElMessage.success("操作成功");
      emits("update:noticeDialogVisiable", false);
      emits("addSuccess", data.form);
    }
  } else if (data.isUpdate) {
    imf = await updateNotice(data.form);
    if (imf.code === "200") {
      ElMessage.success("操作成功");
      emits("update:noticeDialogVisiable", false);
      emits("updateSuccess", data.form);
    }
  } else {
    ElMessage.error(imf.msg);
  }
};

// wangEditor5 初始化
const baseUrl = "http://localhost:9090";
const editorRef = shallowRef(); //编辑器实例， 必须用shallRef
const mode = "default";
const editorConfig = { MENU_CONF: {} };
// 图片上传配置
editorConfig.MENU_CONF["uploadImage"] = {
  server: baseUrl + "/files/wang/upload", //服务器图片上传接口
  fileName: "file", //服务端图片上传接口参数
};
// 组件销毁时，及时销毁编辑器，否则会造成内存泄漏
onBeforeUnmount(() => {
  const editor = editorRef.value;
  if (editor == null) return;
  editor.destroy();
});
// 记录 editor 实例
const handleCreated = (editor) => {
  editorRef.value = editor;
};
// 初始化结束

const handleImageSuccess = (res) => {
  data.form.img = res.data;
};

const open = () => {
  if (data.isAdd) {
    // 新增时
    data.form = { author: user.userName };
  } else if (data.isUpdate) {
    // 更改时
    data.form = props.rowNotice;
  } else {
    data.form = {};
  }
};
open();
</script>

<style scoped></style>
