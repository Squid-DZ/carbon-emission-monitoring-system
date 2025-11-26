<template>
  <div id="bar" class="el-card" style="width: 100%; height: 100%"></div>
</template>

<script setup>
import { onMounted, onBeforeUnmount, watch } from "vue";
import * as echarts from "echarts";
import { defineEmits, defineProps } from "vue";
const props = defineProps({
  eqEmissionData: { type: Array, default: () => [] },
});

const getOption = () => ({
  title: {
    text: "设备碳总排放量",
    left: "center",
  },
  xAxis: {
    type: "category",
    data: props.eqEmissionData[1],
    axisLabel: {
      rotate: 30, // 旋转角度
      interval: 0, // 强制显示所有标签
    },
  },
  yAxis: {
    type: "value",
    name: "万吨(Mt)",
  },
  label: {
    show: true, // 显示标签
  },
  series: [
    {
      data: props.eqEmissionData[0],
      type: "bar",
    },
  ],
});
var barChart;
var resizeHandler;
let lastTime = 0;
onMounted(() => {
  // 基于准备好的dom，初始化echarts实例(必须在dom准备好之后才能设置）
  barChart = echarts.init(document.getElementById("bar"));
  barChart.setOption(getOption());
  resizeHandler = function () {
    const now = Date.now();
    if (now - lastTime > 100) {
      lastTime = now;
      barChart.resize();
      barChart.setOption(getOption());
    }
  };
  // 添加窗口大小变化监听
  window.addEventListener("resize", resizeHandler);
  watch(
    () => props.eqEmissionData,
    () => {
      barChart.setOption(getOption()); // 数据变化时更新图表
      console.log(props.eqEmissionData[0]);
      console.log(getOption());
    },
    { deep: true }
  );
});
// 在组件卸载时移除监听
onBeforeUnmount(() => {
  window.removeEventListener("resize", resizeHandler);
  if (barChart) {
    barChart.dispose();
  }
});
</script>

<style scoped></style>
