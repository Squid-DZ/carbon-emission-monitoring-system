<template>
  <el-dialog
    :model-value="equipmentDialogVisiable"
    title="设备信息"
    width="520"
    destroy-on-close
    @close="emits('update:equipmentDialogVisiable', false);"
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
        label="设备名"
        prop="productId"
      >
        <el-input
          v-model="data.form.equipmentName"
          autocomplete="off"
          placeholder="请输入设备名称"
        />
      </el-form-item>
      <el-form-item>
        <el-select
          v-model="data.form.type"
          placeholder="请选择设备类型"
          size="large"
        >
          <el-option
            v-for="(item,index) in data.typeOption"
            :key="index"
            :label="item.label"
            :value="item.value"
          ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item
        label="型号"
        prop="model"
      >
        <el-input
          v-model="data.form.model"
          autocomplete="off"
          placeholder="请输入设备型号"
        />
      </el-form-item>
      <el-form-item>
        <el-select
          v-model="data.form.status"
          placeholder="请选择运行状态"
          size="large"
        >
          <el-option
            v-for="(item,index) in data.statusOption"
            :key="index"
            :label="item.label"
            :value="item.value"
          ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item
        label="安置时间"
        prop="createdAt"
      >
        <div class="block">
          <el-date-picker
            v-model="data.form.createdAt"
            type="datetime"
            placeholder="安置时间"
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
          @click="saveData"
        >
          保存
        </el-button>
        <el-button
          type="info"
          @click="emits('update:equipmentDialogVisiable',false)"
        >
          取消
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>
    
  <script setup>
import { ref, reactive } from "vue";
import { addEquipment, updateEquipment } from "@/services/equipment.service";
import { ElMessage } from "element-plus";
import { defineProps, defineEmits } from "vue";

const props = defineProps({
  equipmentDialogVisiable: { type: Boolean, required: true },
  companyId: { type: String, default: null },
  //没有传入rowEquipment（即为null）则代表是新增，否则为更新
  rowEquipment: { type: Object, default: null },
});
const emits = defineEmits([
  "update:equipmentDialogVisiable",
  "updateRowImf",
  "addRowImf",
]);

const data = reactive({
  form: {
    dataSource: "手动录入",
    datetimerange: [],
  },
  typeOption: [
    { label: "锅炉", value: "boiler" },
    { label: "发电机", value: "generator" },
    { label: "熔炉", value: "furnace" },
    { label: "压缩机", value: "compressor" },
    { label: "电动机", value: "motor" },
    { label: "暖通空调", value: "HVAC" },
    { label: "其他类型", value: "其他类型" },
  ],
  statusOption: [
    { label: "运行中", value: "active" },
    { label: "休息中", value: "inactive" },
    { label: "维修中", value: "maintenance" },
  ],
});

const saveData = async () => {
  let imf, flag;
  if (props.rowEquipment == null) {
    imf = await addEquipment(data.form);
    flag = 0;
  } else if (
    Object.prototype.toString.call(props.rowEquipment) === "[object Object]"
  ) {
    imf = await updateEquipment(data.form);
  }
  // 新增或更新成功
  if (imf.code === "200") {
    ElMessage.success("操作成功");
    if (flag === 0) {
      emits("addRowImf", imf.data);
    } else {
      emits("updateRowImf", data.form);
    }
    emits("update:equipmentDialogVisiable", false);
  } else {
    ElMessage.error(imf.msg);
  }
};
const open = () => {
  if (props.rowEquipment == null) {
    data.form = {
      dataSource: "手动录入",
      datetimerange: [],
      companyId: props.companyId,
    };
  } else if (
    Object.prototype.toString.call(props.rowEquipment) === "[object Object]"
  ) {
    data.form = props.rowEquipment;
  }
};
</script>
    
<style scoped>
</style>