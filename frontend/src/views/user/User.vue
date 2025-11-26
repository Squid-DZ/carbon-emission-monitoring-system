<template>
  <div class="equipment">
    <el-card class="selector">
      <el-form style="display: flex; flex-wrap: wrap">
        <el-input
          v-model="data.form.companyId"
          placeholder="请输入企业ID"
          prefix-icon="House"
          style="width: 150px; margin: 10px"
          size="large"></el-input>
        <el-input
          v-model="data.form.userName"
          placeholder="请输入名称查询"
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
    <el-card class="operator">
      <el-button
        type="success"
        size="large"
        style="margin-left: 20px"
        @click="data.userDialogVisiable = true">
        新增
      </el-button>
      <el-button @click="deleteBatch" size="large" type="danger">
        批量删除
      </el-button>
      <el-button type="info" size="large">导 入</el-button>
      <el-button size="large" type="success" @click="exportData">
        导 出
      </el-button>
    </el-card>

    <el-card class="equipment-content">
      <div style="width: 100%; height: 100%; display: flex; flex-wrap: wrap">
        <el-table :data="data.tableData" stripe :row-style="{ height: '80px' }">
          <el-table-column type="selection" />
          <el-table-column prop="userId" label="用户账号" />
          <el-table-column prop="userName" label="用户名" />
          <el-table-column prop="password" label="密码" />
          <el-table-column prop="email" label="邮箱" />
          <el-table-column prop="companyId" label="企业号" />
          <el-table-column prop="sector" label="企业" />
          <el-table-column label="操作">
            <template #default="scope">
              <el-button
                @click="handleUpdate(scope.row)"
                type="primary"
                link
                icon="Edit">
                编辑
              </el-button>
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
    <UserDialog
      v-model:userDialogVisiable="data.userDialogVisiable"></UserDialog>
  </div>
</template>

<script setup>
import { ref, reactive } from "vue";
import { selectComUserPage } from "@/services/userImf.service";
import { ElMessage } from "element-plus";
import { UserDialog } from "@/components/data-dialogs";
const data = reactive({
  form: {},
  tableData: [],
  pageNum: 1,
  total: 0,
  pageSize: 5,
  userDialogVisiable: false,
});

const load = async () => {
  const comUsersImf = await selectComUserPage(
    data.form,
    data.pageNum,
    data.pageSize
  );
  if (comUsersImf.code == "200") {
    data.total = comUsersImf.data.total;
    data.tableData = comUsersImf.data.list;
  } else {
    ElMessage.error(comUsersImf.msg);
  }
};
load(data.form, data.pageNum, data.pageSize);

const reset = () => {
  data.form = {};
  load();
};
</script>

<style scoped>
.equipment {
  width: 100%;
  height: 100%;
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
.operator {
  width: 100%;
  height: 10%;
  margin: 0.2% 1%;

  display: flex;
  align-items: center;
}
.equipment-content {
  width: 100%;
  height: 75%;
  margin: 0.2% 1%;
  overflow-y: auto;
  overflow-x: auto;
}
</style>
