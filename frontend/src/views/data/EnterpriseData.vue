<template>
  <div class="enterprise-data">
    <el-card class="selector">
      <el-form class="form-box">
        <el-input
          v-model="data.companyId"
          placeholder="请输入企业ID"
          prefix-icon="House"
          class="company-search-box"
          size="large"
          :disabled="data.isComUser"></el-input>
        <DataRangePicker
          v-model="data.time"
          :panelSeparate="data.isScreenVertical"
          type="daterange"
          range-separator="至"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
          size="large"
          width="200"
          class="data-search-box" />
      </el-form>
      <div class="buttons">
        <el-button type="primary" size="large" @click="load">查询</el-button>
        <el-button
          type="success"
          size="large"
          style="margin-left: 20px"
          @click="data.emissionDialogVisiable = true">
          新增
        </el-button>
      </div>
    </el-card>

    <div class="charts">
      <el-card class="bar-chart">
        <Panel>
          <EquipmentEmission :eqEmissionData="data.eqEmissionData" />
        </Panel>
      </el-card>
      <el-card class="pie-chart">
        <Panel>
          <EquipmentNum :eqCount="data.eqCount" />
        </Panel>
      </el-card>
    </div>

    <el-card class="data-container">
      <el-table :data="data.emissionData" style="width: 100%" height="100%">
        <el-table-column prop="equipmentName" label="设备名" min-width="58px" />
        <el-table-column prop="equipmentId" label="设备id" min-width="39px" />
        <el-table-column
          prop="emissionData"
          label="排放量(Mt)"
          min-width="66px" />
        <el-table-column prop="dataSource" label="数据来源" min-width="49px" />
        <el-table-column prop="createdAt" label="查表时间" />
      </el-table>
    </el-card>

    <EmissionDialog
      v-model:emissionDialogVisiable="data.emissionDialogVisiable"
      :companyId="data.isComUser ? data.companyId : null"></EmissionDialog>
  </div>
</template>

<script setup>
import { ref, reactive } from "vue";
import { EmissionDialog } from "@/components/data-dialogs";
import { Panel } from "@/components/dataScreen/";
import { EquipmentEmission, EquipmentNum } from "@/components/data";
import {
  selectComEmission,
  selectEqEmission,
} from "@/services/emission.service";
import { selectEqCount } from "@/services/equipment.service";
import { getUserImf } from "@/services/userImf.service";
import { batchRequest } from "../../utils/request";
import { ElMessage } from "element-plus";
import DataRangePicker from "@/components/common/DataRangePicker.vue";

const data = reactive({
  companyId: "C001",
  time: [],
  emissionData: [],
  eqEmissionData: [],
  eqCount: [],
  emissionDialogVisiable: false,
  isComUser: false,
  // 是否竖屏
  isScreenVertical: false,
});

const load = async () => {
  const getEmissionImf = async () =>
    await selectComEmission(data.companyId, data.time[0], data.time[1]);
  const getEqEmissionImf = async () =>
    await selectEqEmission(data.companyId, data.time[0], data.time[1]);
  const getEqCountImf = async () => await selectEqCount(data.companyId);

  const { emissionImf, eqEmissionImf, eqCountImf } = await batchRequest([
    { key: "emissionImf", fn: getEmissionImf },
    { key: "eqEmissionImf", fn: getEqEmissionImf },
    { key: "eqCountImf", fn: getEqCountImf },
  ]);

  data.emissionData = emissionImf;
  data.eqEmissionData = eqEmissionImf;
  data.eqCount = eqCountImf;
};

const Initialization = async () => {
  const user = JSON.parse(localStorage.getItem("code_user"));
  const userImf = await getUserImf(user.userId);
  if (userImf.code == "200") {
    if (userImf.data.role == "COM") {
      data.isComUser = true;
      data.companyId = userImf.data.sectorId;
    }
    load();
  } else {
    ElMessage.error(userImf.msg);
  }
  resizeHandler();
};
Initialization();

// 页面变化时
const resizeHandler = () => {
  const width = document.documentElement.clientWidth;
  const height = document.documentElement.clientHeight;

  if (width / height < 1) {
    data.isScreenVertical = true;
  } else {
    data.isScreenVertical = false;
  }
};
window.addEventListener("resize", resizeHandler);
</script>

<style scoped>
.enterprise-data {
  width: 100%;
  height: 100%;
  padding: 5px;
  display: flex;
  flex-wrap: wrap;
}

.selector {
  width: 100%;
  min-height: 10%;
  padding: 3px 6px;
}

:deep(.selector .el-card__body) {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 5px;
}
.form-box {
  height: 55px;
  padding: 5px;
  display: flex;
  align-items: center;
  gap: 5px;
  flex-shrink: 0;
}
.company-search-box {
  width: 200px;
  min-width: 50%;
}
:deep(.data-search-box) {
  width: 200px;
  min-width: 50%;
}

.buttons {
  flex-shrink: 0;
  display: flex;
  flex-wrap: nowrap;
}

.charts {
  width: 100%;
  height: 41%;
  margin-top: 5px;
  display: flex;
  justify-content: space-between;
  gap: 5px;
}

.bar-chart {
  width: 54%;
  height: 100%;
}

.pie-chart {
  width: 46%;
  height: 100%;
}

.data-container {
  height: calc(100% - 41% - 75px);
  /* max-height: 600px; */
  width: 100%;
  margin-top: 5px;
  overflow: hidden;
}

@media (aspect-ratio<1) and (max-width: 760px) {
  .enterprise-data {
    height: auto;
  }
  .selector {
    box-sizing: content-box;
    height: 150px;
  }

  :deep(.selector .el-card__body) {
    box-sizing: content-box;
    flex-wrap: wrap;
  }

  .form-box {
    width: 100%;
    height: 100px;
    flex-wrap: wrap;
  }

  .company-search-box,
  :deep(.data-search-box) {
    width: 100%;
  }
  .charts {
    flex-wrap: wrap;
  }
  .bar-chart,
  .pie-chart {
    height: 300px;
    width: 100%;
  }
  .data-container {
    height: 500px;
  }
}
</style>
