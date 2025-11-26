<template>
  <div id="pie" class="el-card" style="width: 100%; height: 100%"></div>
</template>

<script setup>
import { onMounted, onBeforeUnmount } from "vue";
import * as echarts from "echarts";
import { defineProps, watch } from "vue";
const props = defineProps({
  eqCount: { type: Array, default: () => [] },
});

const getOption = () => ({
  title: {
    text: "设备概况",
    left: "center",
  },
  tooltip: {
    trigger: "item",
  },
  series: [
    {
      name: "Access From",
      type: "pie",
      radius: "50%",
      data: props.eqCount,
      label: {
        show: true, // 显示标签
        formatter: "{b}: {c}台", // 格式：名称: 值 (百分比)
      },
      emphasis: {
        itemStyle: {
          shadowBlur: 10,
          shadowOffsetX: 0,
          shadowColor: "rgba(0, 0, 0, 0.5)",
        },
      },
    },
  ],
});

var pieChart;
var resizeHandler;
let lastTime = 0;
onMounted(() => {
  // 基于准备好的dom，初始化echarts实例(!!!!必须在dom准备好之后才能设置）
  pieChart = echarts.init(document.getElementById("pie"));
  //   request.get("/barData").then(res => {
  //     barOption.xAxis.data = res.data.department;
  //     barOption.series[0].data = res.data.count;
  pieChart.setOption(getOption());

  resizeHandler = function () {
    const now = Date.now();
    if (now - lastTime > 100) {
      lastTime = now;
      pieChart.resize();
      pieChart.setOption(getOption());
    }
  };

  // 添加窗口大小变化监听
  window.addEventListener("resize", resizeHandler);

  watch(
    () => props.eqCount,
    () => {
      pieChart.setOption(getOption()); // 数据变化时更新图表
      console.log(getOption());
    },
    { deep: true }
  );
});

onBeforeUnmount(() => {
  window.removeEventListener("resize", resizeHandler);
  if (pieChart) {
    pieChart.dispose();
  }
});
</script>

<style scoped></style>
