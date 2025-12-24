<template>
  <div class="key-equipment">
    <el-card class="selector">
      <el-form class="form-box">
        <el-input
          v-model="data.form.companyName"
          placeholder="请输入公司名称"
          prefix-icon="House"
          size="large"
          :disabled="data.isComUser"
          class="company-search-box"></el-input>
        <el-input
          v-model="data.form.equipmentName"
          placeholder="请输入设备名称"
          size="large"
          class="equipment-search-box"></el-input>
        <DataRangePicker
          v-model="data.form.data"
          :panelSeparate="data.isScreenVertical"
          type="daterange"
          range-separator="至"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
          size="large"
          width="200"
          class="data-search-box" />
      </el-form>
      <div>
        <el-button type="primary" size="large" @click="load">查询</el-button>
        <el-button
          type="info"
          size="large"
          style="margin-left: 20px"
          @click="reset">
          重置
        </el-button>
        <el-button
          type="success"
          size="large"
          style="margin-left: 20px"
          @click="data.keyEmissionDialogVisiable = true">
          新增
        </el-button>
      </div>
    </el-card>

    <el-card class="key-equipment-content">
      <div
        style="
          width: 100%;
          height: 100%;
          display: flex;
          justify-content: center;
          flex-wrap: wrap;
        ">
        <div class="key-equipment-list">
          <div
            class="key-equipment-item"
            v-for="(item, index) in data.keyEquipmentData"
            :key="index">
            <h3 style="text-align: center">{{ item.equipmentName }}</h3>
            <span style="font-weight: bold">设备编号: &ensp;</span>
            {{ item.equipmentId }}
            <br />
            <span style="font-weight: bold">所属企业: &ensp;</span>
            {{ item.companyName }}
            <br />
            <span style="font-weight: bold">排放量(Mt): &ensp;</span>
            {{ item.emissionData }}
            <br />
            <span style="font-weight: bold">数据来源: &ensp;</span>
            {{ item.dataSource }}
            <br />
            <span style="font-weight: bold">创建时间: &ensp;</span>
            {{ item.createdAt }}
            <br />
          </div>
        </div>
        <div style="width: 100%; height: 8%; padding: 1% 5%">
          <el-pagination
            v-model:current-page="data.pageNum"
            v-model:page-size="data.pageSize"
            :page-sizes="[6, 12, 18, 24]"
            :layout="data.paginationLayout"
            :total="data.total"
            @current-change="load"
            @size-change="load"
            style="width: 100%" />
        </div>
      </div>
    </el-card>
    <KeyEmissionDialog
      v-model:keyEmissionDialogVisiable="data.keyEmissionDialogVisiable"
      :companyId="
        data.isComUser ? data.form.companyId : null
      "></KeyEmissionDialog>
  </div>
</template>

<script setup>
import { ref, reactive } from "vue";
import { selectKeyEmissionPage } from "@/services/emission.service";
import { KeyEmissionDialog } from "@/components/data-dialogs";
import { getUserImf } from "@/services/userImf.service";
import DataRangePicker from "@/components/common/DataRangePicker.vue";
const data = reactive({
  form: { companyName: null, companyId: null, data: [], equipmentName: null },
  keyEquipmentData: [],
  pageNum: 1,
  total: 0,
  pageSize: 6,
  keyEmissionDialogVisiable: false,
  // 是否是企业用户
  isComUser: false,
  // pagination选项
  paginationLayout: "total, sizes, prev, pager, next, jumper",
  // 是否竖屏
  isScreenVertical: false,
});

const load = async () => {
  const keyEmissionImf = await selectKeyEmissionPage(
    data.form,
    data.form.data[0],
    data.form.data[1],
    data.pageNum,
    data.pageSize
  );
  if (keyEmissionImf.code == "200") {
    data.total = keyEmissionImf.data.total;
    data.keyEquipmentData = keyEmissionImf.data.list;
  } else {
    ElMessage.error(keyEmissionImf.msg);
  }
};

const reset = () => {
  if (data.isComUser) {
    data.form.equipmentName = null;
    data.form.data = [];
    load();
  } else {
    data.form = { data: [] };
    load();
  }
};

const Initialization = async () => {
  const user = JSON.parse(localStorage.getItem("code_user"));
  const userImf = await getUserImf(user.userId);
  if (userImf.code == "200") {
    if (userImf.data.role == "COM") {
      data.isComUser = true;
      data.form.companyName = userImf.data.sector;
      data.form.companyId = userImf.data.companyId;
    }
  } else {
    ElMessage.error(userImf.msg);
  }
  load();
  resizeHandler();
};
Initialization();

// 页面变化时
const resizeHandler = () => {
  // 调整pagination
  if (document.documentElement.clientWidth < 550) {
    data.paginationLayout = "total, pager, jumper";
  } else {
    data.paginationLayout = "total, sizes, prev, pager, next, jumper";
  }
  // 调整竖屏指示标识
  if (
    document.documentElement.clientWidth /
      document.documentElement.clientHeight <
    1
  ) {
    data.isScreenVertical = true;
  } else {
    data.isScreenVertical = false;
  }
};
window.addEventListener("resize", resizeHandler);
</script>

<style scoped>
.key-equipment {
  width: 100%;
  height: 100%;
  overflow: auto;
  display: flex;
  justify-content: center;
  flex-wrap: wrap;
}

.selector {
  width: 100%;
  height: auto;
  margin: 5px 0.9% 0;
  padding: 6px;
  box-sizing: content-box;
}

:deep(.selector .el-card__body) {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  justify-content: space-between;
  gap: 5px;
}

.form-box {
  display: flex;
  flex-wrap: nowrap;
  align-items: center;
  gap: 5px;
}

.company-search-box {
  max-width: 200px;
  min-width: 30%;
  margin: 0 8px;
}

:deep(.data-search-box) {
  max-width: 200px;
  min-width: 30%;
  margin: 0 8px;
}

.equipment-search-box {
  max-width: 200px;
  min-width: 30%;
  margin: 0 8px;
}

.key-equipment-content {
  width: 100%;
  margin: 1%;
  box-sizing: content-box;
}

.key-equipment-list {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-evenly;
}

.key-equipment-item {
  width: 30%;
  min-width: 260px;
  height: 200px;
  padding: 20px;
  margin: 8px;
  border: 2px solid rgba(5, 40, 100, 0.034);
  background-color: rgba(174, 195, 233, 0.166);
  border-radius: 10%;
  box-shadow: 2px 2px 10px rgba(0, 0, 0, 0.289);
  flex-grow: 1;
}

@media (max-width: 800px) {
  .company-search-box {
    min-width: 90%;
  }

  .equipment-search-box {
    min-width: 90%;
  }

  :deep(.data-search-box) {
    min-width: 90%;
  }

  .form-box {
    flex-wrap: wrap;
  }
}
</style>
