<template>
  <el-dialog
    :model-value="keyEmissionDialogVisiable"
    title="重点碳排放信息"
    width="520"
    destroy-on-close
    @close="emits('update:keyEmissionDialogVisiable', false);"
    @open="open"
  >
    <el-form
      :model="data.form"
      :rules="data.rules"
      :label-width="90"
    >
      <el-form-item
        label="企业编号"
        prop="companyId"
      >
        <el-input
          v-model="data.form.companyId"
          autocomplete="off"
          placeholder="请输入企业编号"
          :disabled="props.companyId != null"
        />
      </el-form-item>
      <el-form-item
        label="重点设备名"
        prop="equipmentName"
      >
        <el-input
          v-model="data.form.equipmentName"
          autocomplete="off"
          placeholder="请输入设备名称"
        />
      </el-form-item>
      <el-form-item
        label="排放量"
        prop="emissionData"
      >
        <el-input
          v-model="data.form.emissionData"
          autocomplete="off"
          placeholder="请输入排放量"
        />
      </el-form-item>
      <el-form-item
        label="数据来源"
        prop="dataSource"
      >
        <el-input
          v-model="data.form.dataSource"
          autocomplete="off"
          placeholder="请输入数据来源"
          disabled
        />
      </el-form-item>
      <el-form-item
        label="查表时间"
        prop="createdAt"
      >
        <div class="block">
          <el-date-picker
            v-model="data.form.createdAt"
            type="datetime"
            placeholder="请选择查表时间"
            format="YYYY-MM-DDTHH:mm:ss"
            value-format="YYYY-MM-DDTHH:mm:ss"
          />
        </div>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button
          type="primary"
          @click="addData"
        >
          保存
        </el-button>
        <el-button
          type="info"
          @click="emits('update:keyEmissionDialogVisiable',false)"
        >
          取消
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>
  
<script setup>
import { ref, reactive } from "vue";
import { addKeyEmission } from "@/services/emission.service";
import { ElMessage } from "element-plus";
import { defineProps, defineEmits } from "vue";

const props = defineProps({
  keyEmissionDialogVisiable: { type: Boolean, required: true },
  companyId: { type: String, default: null },
});
const emits = defineEmits(["update:keyEmissionDialogVisiable"]);

const data = reactive({
  form: {
    dataSource: "手动录入",
  },
});

const addData = async () => {
  const imf = await addKeyEmission(data.form);
  if (imf.code === "200") {
    ElMessage.success("保存成功");
    emits("update:keyEmissionDialogVisiable", false);
  } else {
    ElMessage.error(imf.msg);
  }
};
const open = () => {
  data.form = {
    dataSource: "手动录入",
    companyId: props.companyId,
  };
};
</script>
  
<style scoped>
</style>