<template>
  <div class="key-equipment">
    <el-card class="selector">
      <el-form style="display: flex; flex-wrap: wrap">
        <el-input
          v-model="data.form.companyName"
          placeholder="请输入公司名"
          prefix-icon="House"
          style="width: 200px; margin: 10px 30px"
          size="large"></el-input>
      </el-form>
      <el-button type="primary" size="large" @click="load">查询</el-button>
      <el-button
        type="info"
        size="large"
        style="margin-left: 20px"
        @click="reset">
        重置
      </el-button>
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
            <div style="line-height: 180%; width: 75%">
              企业编号：{{ item.companyId }}
              <br />
              企业名称：{{ item.companyName }}
            </div>
            <div style="width: 15%">
              <el-button
                type="danger"
                size="large"
                @click="warningSend(item.companyId, item.companyName)">
                发送警告
              </el-button>
            </div>
          </div>
        </div>
        <div style="width: 100%; margin: 20px">
          <el-pagination
            v-model:current-page="data.pageNum"
            v-model:page-size="data.pageSize"
            :page-sizes="[6, 12, 18, 24]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="data.total"
            @current-change="load"
            @size-change="load"
            style="width: 100%" />
        </div>
      </div>
    </el-card>

    <WarningDialog
      v-model:warningDialogVisiable="data.warningDialogVisiable"
      :companyId="data.dialogCompanyId"
      :companyName="data.dialogCompanyName"></WarningDialog>
  </div>
</template>

<script setup>
import { ref, reactive } from "vue";
import { selectCompanyPage } from "@/services/company.service";
import { WarningDialog } from "@/components/data-dialogs";
const data = reactive({
  form: { companyName: "" },
  companyData: [],
  pageNum: 1,
  total: 0,
  pageSize: 6,
  warningDialogVisiable: false,
  dialogCompanyId: "",
  dialogCompanyName: "",
});

const load = async () => {
  const keyEmissionImf = await selectCompanyPage(
    data.form,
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
load(data.form, data.pageNum, data.pageSize);

const reset = () => {
  data.form = {};
  load();
};

const warningSend = (companyId, companyName) => {
  data.dialogCompanyId = companyId;
  data.dialogCompanyName = companyName;
  data.warningDialogVisiable = true;
};
</script>

<style scoped>
.key-equipment {
  width: 100%;
  height: 100%;
  max-width: calc(100vw - 171px);
  display: flex;
  flex-wrap: wrap;
}
.selector {
  width: 100%;
  height: 10%;
  margin: 1%;

  display: flex;
  align-items: center;
}
.key-equipment-content {
  width: 100%;
  height: 85%;
  margin: 1%;
  overflow-y: auto;
  overflow-x: auto;
}
.key-equipment-list {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-evenly;
}
.key-equipment-item {
  width: 47%;
  height: 100px;
  padding: 20px;
  margin: 10px;
  border: 2px solid rgba(5, 40, 100, 0.034);
  background-color: rgba(174, 195, 233, 0.126);
  border-radius: 5%;
  box-shadow: 2px 2px 10px rgba(0, 0, 0, 0.289);

  display: flex;
  align-items: center;
}
</style>
