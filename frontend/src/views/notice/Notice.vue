<template>
  <div class="notice">
    <el-card class="selector">
      <el-form class="form-box">
        <el-input
          v-model="data.form.title"
          placeholder="请输入名称查询"
          style="margin: auto"
          size="large"></el-input>
      </el-form>
      <div class="buttons-box">
        <el-button type="primary" size="large" @click="load">查询</el-button>
        <el-button
          type="info"
          size="large"
          style="margin-left: 20px"
          @click="reset">
          重置
        </el-button>
        <div style="flex: 1"></div>
        <el-button
          type="success"
          size="large"
          style="margin-right: 20px"
          @click="data.noticeDialogVisiable = true">
          新增
        </el-button>
      </div>
    </el-card>

    <el-card class="notice-content" body-class="notice-content-body">
      <div class="item-box">
        <div
          v-for="(item, index) of data.tableData"
          :key="index"
          class="item"
          @click="view(item)">
          <div>
            <h3>{{ item.title }}</h3>
          </div>
          <img
            alt=""
            v-lazy-img="`${item.img}?${index}`"
            style="width: 100%; height: 47%" />
          <el-link :underline="false">
            <template #default>
              <span>{{ item.description }}</span>
            </template>
          </el-link>
          <div style="flex: 1"></div>
          <div>
            <el-button
              @click.stop="handleUpdate(item, index)"
              type="primary"
              link
              icon="Edit"
              :disabled="data.isComUser">
              编辑
            </el-button>
            <el-button
              @click.stop="handleDelete(item.noticeId)"
              type="danger"
              link
              icon="Delete"
              :disabled="data.isComUser">
              删除
            </el-button>
          </div>
        </div>
      </div>
      <div
        style="
          width: 100%;
          height: 50px;
          padding: 1% 30px;
          position: absolute;
          bottom: 0;
        ">
        <el-pagination
          v-model:current-page="data.pageNum"
          v-model:page-size="data.pageSize"
          :page-sizes="[8, 12, 16, 24]"
          :layout="data.paginationLayout"
          :total="data.total"
          @current-change="load"
          @size-change="load"
          style="width: 100%" />
      </div>
    </el-card>

    <el-dialog
      :title="`《${data.title}》`"
      v-model="data.viewVisible"
      :width="isScreenVertical() ? '90%' : '50%'"
      :close-on-click-modal="false"
      destroy-on-close>
      <div
        class="editor-content-view"
        style="padding: 20px"
        v-html="data.content"></div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.viewVisible = false">关闭</el-button>
        </span>
      </template>
    </el-dialog>

    <NoticeDialog
      v-model:noticeDialogVisiable="data.noticeDialogVisiable"
      :rowNotice="data.isUpdate ? data.rowNotice : null"
      v-if="data.noticeDialogVisiable"
      :width="isScreenVertical() ? '90%' : '80%'"
      @updateSuccess="
        (item) => {
          data.tableData[data.rowIndex] = item;
        }
      "></NoticeDialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed } from "vue";
import { selectNoticePage } from "@/services/notice.service";
// import { NoticeDialog } from "@/components/data-dialogs";
import { getUserImf } from "@/services/userImf.service";
import { ElMessage, ElMessageBox } from "element-plus";
import { vLazyImg } from "@/directives/lazyImg";
import { deleteNotice } from "../../services/notice.service";
import { defineAsyncComponent } from "vue";

// 延迟加载组件
const NoticeDialog = defineAsyncComponent(() =>
  import("@/components/data-dialogs/NoticeDialog.vue")
);

const data = reactive({
  form: {},
  tableData: [],
  pageNum: 1,
  total: 0,
  pageSize: 12,
  viewVisible: false,
  title: null,
  content: null,
  noticeDialogVisiable: false,
  isComUser: false,
  isUpdate: false,
  rowNotice: {},
  rowIndex: null,
  // pagination选项
  paginationLayout: "total, sizes, prev, pager, next, jumper",
});
const isScreenVertical = () =>
  document.documentElement.clientWidth / document.documentElement.clientHeight <
  1;
const load = async () => {
  const noticeImf = await selectNoticePage(
    data.form,
    data.pageNum,
    data.pageSize
  );
  if (noticeImf.code === "200") {
    data.total = noticeImf.data.total;
    data.tableData = noticeImf.data.list;
  } else {
    ElMessage.error(noticeImf.msg);
  }
};

const reset = () => {
  if (data.isComUser) {
    data.form.title = null;
    load();
  } else {
    data.form = {};
    load();
  }
};

const view = (item) => {
  data.content = item.content;
  data.title = item.title;
  data.viewVisible = true;
};

const handleUpdate = (row, index) => {
  data.isUpdate = true;
  data.rowNotice = JSON.parse(JSON.stringify(row));
  data.rowIndex = index;
  data.noticeDialogVisiable = true;
};

const handleDelete = async (noticeId) => {
  ElMessageBox.confirm("你确认删除该公告吗？", "删除", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning",
  }).then(async () => {
    const success = await deleteNotice(noticeId);
    if (success) {
      ElMessage.success("删除成功");
      load();
    } else {
      ElMessage.error("删除失败");
    }
  });
};

const Initialization = async () => {
  const user = JSON.parse(localStorage.getItem("code_user"));
  const userImf = await getUserImf(user.userId);
  if (userImf.code == "200") {
    if (userImf.data.role == "COM") {
      data.isComUser = true;
    }
  } else {
    ElMessage.error(userImf.msg);
  }
  // 调整pagination
  if (document.documentElement.clientWidth < 550) {
    data.paginationLayout = "total, pager, jumper";
  } else {
    data.paginationLayout = "total, sizes, prev, pager, next, jumper";
  }
  load();
};
Initialization();
</script>

<style scoped>
.notice {
  width: 100%;
  height: 100%;
  padding: 8px;
  display: flex;
  flex-wrap: wrap;
}

.selector {
  width: 100%;
  height: 70px;
  margin-bottom: 8px;
  padding: 9px;
}

:deep(.selector .el-card__body) {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  box-sizing: content-box;
}

:deep(.form-box) {
  width: 200px;
  margin-right: 20px;
}

.notice-content {
  width: 100%;
  height: calc(100% - 77px);
  position: relative;
}

.buttons-box {
  display: flex;
  flex: 1 1;
}

:deep(.notice-content-body) {
  width: 100%;
  height: 100%;
  padding: 20px;

  display: flex;
  flex-wrap: nowrap !important;
  flex-direction: column !important;
  justify-content: flex-start !important;
  align-items: center !important;
}

.item-box {
  width: 100%;
  height: 90%;
  padding-bottom: 50px;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-evenly;
  align-content: space-between;
  overflow-y: scroll;
}

.item {
  width: 23%;
  height: 300px;
  padding: 2%;
  margin: 10px;

  background: rgba(100, 101, 117, 0.095);
  border-radius: 5%;
  display: flex;
  flex-direction: column;
  justify-content: flex-start;
  align-items: center;
  flex: 1 1 auto;

  overflow: hidden;
  cursor: pointer;
}

.item-box span {
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 4;
  /* 限制显示行数 */
  overflow: hidden;
  text-overflow: ellipsis;
}

.el-link::after {
  display: none !important;
}

.item-box h3 {
  font-family: "黑体";
  margin: 5px;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 1;
  /* 限制显示行数 */
  overflow: hidden;
  text-overflow: ellipsis;
}

@media (aspect-ratio < 1) {
  .notice {
    height: auto;
  }
  :deep(.form-box) {
    width: 100%;
    margin-bottom: 8px;
  }
  .item-box {
    height: auto;
    box-sizing: content-box;
  }
}

@media (width<800px) {
  .selector {
    height: 120px;
  }
  .item {
    width: 40%;
  }
  .notice-content {
    height: calc(100% - 125px);
  }
  :deep(.form-box) {
    width: 100%;
    margin-bottom: 8px;
  }
}

@media (width<400px) {
  .item {
    width: 80%;
  }
}
</style>
