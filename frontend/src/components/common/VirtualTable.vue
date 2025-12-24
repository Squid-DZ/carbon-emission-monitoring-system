<template>
  <div class="virtual-table">
    <el-table :data="visibleData" style="width: 100%" :row-key="rowKey">
      <!-- 你的列定义 -->
      <el-table-column v-for="col in columns" :key="col.prop" v-bind="col" />
    </el-table>

    <RecycleScroller
      :items="data"
      :item-size="rowHeight"
      class="scroller"
      @update="onScrollUpdate">
      <template #default="{ item, index }">
        <!-- 仅更新映射到 visibleData 上的当前数据 -->
      </template>
    </RecycleScroller>
  </div>
</template>

<script>
import { RecycleScroller } from "vue-virtual-scroller";
export default {
  components: { RecycleScroller },

  props: {
    columns: Array,
    data: Array,
    rowKey: { type: String, default: "id" },
    rowHeight: { type: Number, default: 40 },
  },
  data() {
    return {
      visibleData: [],
    };
  },
  methods: {
    onScrollUpdate({ start, end }) {
      // 更新 visibleData 为当前 viewport 的数据
      this.visibleData = this.data.slice(start, end + 1);
    },
  },
};
</script>
