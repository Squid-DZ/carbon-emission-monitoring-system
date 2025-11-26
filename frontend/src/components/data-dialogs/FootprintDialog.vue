<template>
  <el-dialog
    :model-value="footprintDialogVisiable"
    title="碳足迹信息"
    width="520"
    destroy-on-close
    @close="emits('update:footprintDialogVisiable', false);"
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
        label="产品编号"
        prop="productId"
      >
        <el-input
          v-model="data.form.productId"
          autocomplete="off"
          placeholder="请输入产品编号"
        />
      </el-form-item>
      <el-form-item
        label="产品名称"
        prop="productName"
      >
        <el-input
          v-model="data.form.productName"
          autocomplete="off"
          placeholder="请输入产品名称"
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
        label="始末时间"
        prop="datetimerange"
      >
        <div class="block">
          <el-date-picker
            v-model="data.form.datetimerange"
            type="datetimerange"
            start-placeholder="开始时间"
            end-placeholder="结束时间"
            format="YYYY-MM-DD HH:mm:ss"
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
          添加
        </el-button>
        <el-button
          type="info"
          @click="emits('update:footprintDialogVisiable',false)"
        >
          取消
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>
    
  <script setup>
import { ref, reactive, watch, toRef } from "vue";
import { addFootprint, updateFootprint } from "@/services/footprint.service";
import { ElMessage } from "element-plus";
import { defineProps, defineEmits } from "vue";

const props = defineProps({
  footprintDialogVisiable: { type: Boolean, required: true },
  companyId: { type: String, default: "" },
  //没有传入rowFootprint（即为null）则代表是新增，否则为更新
  rowFootprint: { type: Object, default: null },
});
const emits = defineEmits(["update:footprintDialogVisiable"]);

const data = reactive({
  form: {
    datetimerange: [],
  },
});
const addData = async () => {
  let imf;
  if (props.rowFootprint == null) {
    data.form.createdAt = data.form.datetimerange[0];
    data.form.endAt = data.form.datetimerange[1];
    imf = await addFootprint(data.form);
  } else if (
    Object.prototype.toString.call(props.rowFootprint) === "[object Object]"
  ) {
    imf = await updateFootprint(data.form);
  }
  if (imf.code === "200") {
    ElMessage.success("操作成功");
    emits("update:footprintDialogVisiable", false);
  } else {
    ElMessage.error(imf.msg);
  }
};
const open = () => {
  console.log(props.rowFootprint);
  if (props.rowFootprint == null) {
    data.form = {
      datetimerange: [],
      companyId: props.companyId,
    };
  } else if (
    Object.prototype.toString.call(props.rowFootprint) === "[object Object]"
  ) {
    data.form = props.rowFootprint;
    data.form.datetimerange = [data.form.createdAt, data.form.endAt];
    console.log(data.datetimerange);
  }
};
</script>
    
<style scoped>
</style>