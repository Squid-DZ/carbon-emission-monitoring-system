<template>
  <div class="equipment">
    <el-card class="selector">
      <el-form class="form-box">
        <el-input
          v-model="data.form.companyName"
          placeholder="请输入公司名"
          size="large"
          prefix-icon="House"
          :disabled="data.isComUser"
          class="search-box"></el-input>
        <el-input
          v-model="data.form.equipmentName"
          placeholder="请输入设备名"
          prefix-icon="Cpu"
          size="large"
          class="search-box"></el-input>
      </el-form>
      <div>
        <el-button type="primary" @click="load">查询</el-button>
        <el-button type="info" @click="reset">重置</el-button>
        <el-button
          type="success"
          @click="
            (data.equipmentDialogVisiable = true), (data.isUpdate = false)
          ">
          新增
        </el-button>
        <el-button type="danger" @click="handleDeleteBatch()">
          批 量
          <br />
          删 除
        </el-button>
      </div>
    </el-card>
    <el-card class="equipment-content">
      <el-table
        :data="data.tableData"
        @selection-change="handleSelectionChange"
        stripe
        style="width: 100%"
        :row-style="{ height: '90px' }">
        <el-table-column type="selection" />
        <el-table-column prop="equipmentName" label="设备名" />
        <el-table-column prop="type" label="类型(型号)">
          <template #default="scope">
            {{ scope.row.type }}
            <br />
            ({{ scope.row.model }})
          </template>
        </el-table-column>
        <el-table-column prop="companyName" label="企业" />
        <el-table-column prop="status" label="运行状态" />
        <el-table-column label="安置时间">
          <template #default="scope">
            {{ scope.row.createdAt.split("T")[0] }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="160px">
          <template #default="scope">
            <div class="row-operation">
              <el-button type="danger" @click="handleShutdown(scope.row)">
                紧 急
                <br />
                关 闭
              </el-button>
              <div>
                <el-button
                  @click="handleUpdate(scope.row, scope.$index)"
                  type="primary"
                  link
                  icon="Edit">
                  编辑
                </el-button>
                <el-button
                  @click="handleDelete(scope.row.equipmentId, scope.$index)"
                  type="danger"
                  link
                  icon="Delete">
                  删除
                </el-button>
              </div>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <div class="nav">
        <el-pagination
          v-model:current-page="data.pageNum"
          v-model:page-size="data.pageSize"
          :page-sizes="[5, 10, 15, 20]"
          :layout="data.paginationLayout"
          :total="data.total"
          @current-change="load"
          @size-change="load" />
      </div>
    </el-card>
    <EquipmentDialog
      v-model:equipmentDialogVisiable="data.equipmentDialogVisiable"
      :companyId="data.isComUser ? data.form.companyId : null"
      :rowEquipment="data.isUpdate ? data.rowEquipment : null"
      @updateRowImf="updateRowImf"
      @addRowImf="addRowImf"></EquipmentDialog>
  </div>
</template>

<script setup>
import { ref, reactive } from "vue";
import {
  selectEquipmentPage,
  deleteEquipment,
  deleteEquipmentBatch,
  updateEquipment,
} from "@/services/equipment.service";
import { EquipmentDialog } from "@/components/data-dialogs";
import { getUserImf } from "@/services/userImf.service";
import { ElMessage, ElMessageBox } from "element-plus";
const data = reactive({
  form: {},
  tableData: [],
  selection: [],
  pageNum: 1,
  total: 0,
  pageSize: 10,
  equipmentDialogVisiable: false,
  isComUser: false,
  isUpdate: false,
  rowEquipment: {},
  rowIndex: null,
  // pagination选项
  paginationLayout: "total, sizes, prev, pager, next, jumper",
});
const load = async () => {
  const equipmentImf = await selectEquipmentPage(
    data.form,
    data.pageNum,
    data.pageSize
  );
  if (equipmentImf.code == "200") {
    data.total = equipmentImf.data.total;
    data.tableData = equipmentImf.data.list;
  } else {
    ElMessage.error(equipmentImf.msg);
  }
};

const reset = () => {
  if (data.isComUser) {
    data.form.equipmentName = null;
    load();
  } else {
    data.form = {};
    load();
  }
};

const addRowImf = (rowImf) => {
  data.tableData.push(rowImf);
};

const updateRowImf = (rowImf) => {
  data.tableData[data.rowIndex] = rowImf;
};

const handleSelectionChange = (newSelection) => {
  data.selection = newSelection;
};

const handleDeleteBatch = () => {
  const equipmentIds = data.selection.map((equipment) => equipment.equipmentId);
  ElMessageBox.confirm("删除数据后无法恢复，你确定要删除吗", "删除确认", {
    type: "warning",
  }).then(async () => {
    const imf = await deleteEquipmentBatch(equipmentIds);
    if (imf.code == "200") {
      ElMessage.success("删除成功");
      load();
    } else {
      ElMessage.error("操作失败");
    }
  });
};

// 紧急关闭
const handleShutdown = (rowImf) => {
  ElMessageBox.confirm("删除数据后无法恢复，你确定要删除吗", "删除确认", {
    type: "warning",
  }).then(async () => {
    const rowData = JSON.parse(JSON.stringify(rowImf));
    rowData.status = "inactive";
    const imf = await updateEquipment(rowData);
    if (imf.code == "200") {
      rowImf.status = "inactive";
      ElMessage.success("关停成功");
    } else {
      ElMessage.error("操作失败");
    }
  });
};

const handleUpdate = (rowImf, rowIndex) => {
  data.rowIndex = rowIndex;
  data.isUpdate = true;
  data.rowEquipment = JSON.parse(JSON.stringify(rowImf));
  data.equipmentDialogVisiable = true;
};

const handleDelete = async (equipmentId, rowIndex) => {
  ElMessageBox.confirm("删除数据后无法恢复，你确定要删除吗", "删除确认", {
    type: "warning",
  }).then(async () => {
    const imf = await deleteEquipment(equipmentId);
    if (imf.code == "200") {
      data.tableData.splice(rowIndex, 1);
      ElMessage.success("删除成功");
    } else {
      ElMessage.error("操作失败");
    }
  });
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

const resizeHandler = () => {
  // 调整pagination
  if (document.documentElement.clientWidth < 550) {
    data.paginationLayout = "total, pager, jumper";
  } else {
    data.paginationLayout = "total, sizes, prev, pager, next, jumper";
  }
};
window.addEventListener("resize", resizeHandler);
</script>

<style scoped>
.equipment {
  width: 100%;
  height: 100%;
  padding: 7px;
}
.selector {
  width: 100%;
  min-height: 100px;
  margin: 0 0 7px;
  padding: 8px 10px;
}

:deep(.selector .el-card__body) {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 7px;
}

.form-box {
  width: 100%;
  flex-shrink: 1;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-around;
}
.search-box {
  width: 45%;
}
.equipment-content {
  width: 100%;
  height: calc(100% - 110px);
}
.table-wrapper {
  overflow: auto;
}
:deep(.equipment-content .el-card__body) {
  display: flex;
  flex-direction: column;
}
.row-operation {
  height: 90px;
  width: 130px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  flex-wrap: wrap;
}
@media (max-width: 800px) {
  .equipment {
    padding: 5px;
  }
  :deep(.search-box) {
    min-width: 100%;
  }
  .form-box {
    width: 90%;
  }
  .equipment-content {
    width: 100%;
    height: calc(100% - 148px);
  }
}
</style>
