<template>
  <div class="footprint">
    <el-card class="selector">
      <el-form style="display: flex; flex-wrap: wrap">
        <el-input
          v-model="data.form.companyName"
          placeholder="请输入公司名称"
          style="width: 200px; margin: 10px 20px"
          size="large"
          :disabled="data.isComUser"></el-input>
        <el-input
          v-model="data.form.productName"
          placeholder="请输入产品名称"
          style="width: 200px; margin: 10px 20px"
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
      <el-button
        type="success"
        size="large"
        style="margin-left: 20px"
        @click="data.footprintDialogVisiable = true">
        新增
      </el-button>
      <el-button type="danger" size="large" style="margin-left: 20px">
        批量删除
      </el-button>
    </el-card>
    <el-card class="footprint-content">
      <div
        style="
          width: 100%;
          height: 100%;
          display: flex;
          justify-content: center;
          flex-wrap: wrap;
        ">
        <el-table
          :data="data.tableData"
          @selection-change="handleSelectionChange"
          stripe
          height="85%"
          :row-style="{ height: '80px' }">
          <el-table-column type="selection" />
          <el-table-column prop="productId" label="产品编号" />
          <el-table-column prop="productName" label="产品名" />
          <el-table-column prop="companyName" label="所属企业" />
          <el-table-column prop="emissionData" label="排放量" />
          <el-table-column prop="createdAt" label="起始时间" />
          <el-table-column prop="endAt" label="结束时间" />
          <el-table-column label="操作">
            <template #default="scope">
              <el-button
                @click="handleUpdate(scope.row)"
                type="primary"
                link
                icon="Edit">
                编辑
              </el-button>
              <br />
              <el-button
                @click="handleDelete(scope.row.id)"
                type="danger"
                link
                icon="Delete">
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        <div style="width: 100%; margin: 20px">
          <el-pagination
            v-model:current-page="data.pageNum"
            v-model:page-size="data.pageSize"
            :page-sizes="[5, 10, 15, 20]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="data.total"
            @current-change="load"
            @size-change="load"
            style="width: 100%" />
        </div>
      </div>
    </el-card>
    <FootprintDialog
      v-model:footprintDialogVisiable="data.footprintDialogVisiable"
      :companyId="data.isComUser ? data.form.companyId : null"
      :rowFootprint="
        data.isUpdate ? data.rowFootprint : null
      "></FootprintDialog>
  </div>
</template>

<script setup>
import { ref, reactive } from "vue";
import { FootprintDialog } from "@/components/data-dialogs";
import { selectFootprintPage } from "@/services/footprint.service";
import { getUserImf } from "@/services/userImf.service";
const data = reactive({
  form: {},
  tableData: [],
  pageNum: 1,
  total: 0,
  pageSize: 10,
  footprintDialogVisiable: false,
  isComUser: false,
  isUpdate: false,
  rowFootprint: {},
});

const load = async () => {
  const footprintImf = await selectFootprintPage(
    data.form,
    data.pageNum,
    data.pageSize
  );
  if (footprintImf.code == "200") {
    data.total = footprintImf.data.total;
    data.tableData = footprintImf.data.list;
  } else {
    ElMessage.error(footprintImf.msg);
  }
};
load();

const reset = () => {
  if (data.isComUser) {
    data.form.productName = null;
    load();
  } else {
    data.form = {};
    load();
  }
};

const handleUpdate = (row) => {
  data.isUpdate = true;
  data.rowFootprint = JSON.parse(JSON.stringify(row));
  data.footprintDialogVisiable = true;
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
};
Initialization();
</script>

<style scoped>
.footprint {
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
.footprint-content {
  width: 100%;
  height: 85%;
  margin: 1%;
  overflow-y: auto;
  overflow-x: auto;
}
</style>
