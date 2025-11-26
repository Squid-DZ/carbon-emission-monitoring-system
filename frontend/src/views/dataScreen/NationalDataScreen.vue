<template>
  <div class="national-screen">
    <header class="screen-header">
      <h1>\全 国 碳 排 放 数 字 化 大 屏/</h1>
    </header>
    <div class="screen-content">
      <div class="left-part">

      </div>
      <div class="middle-part">

      </div>
      <div class="right-part">

      </div>
    </div>
  </div>
</template>

<script setup>
</script>

<style scoped>
.national-screen {
  width: 100%;
  height: 100%;
  background-repeat: no-repeat;
  background-size: cover;
  background-position: center;
  background-image: url("@/assets/image/screen_bg.jpg");
}
.screen-header {
  width: 100%;
  height: 8%;
  background-image: url("@/assets/image/head_bg.png");
  background-size: 100% 100%;
}
.screen-header h1 {
  font-size: 3vh;
  text-align: center;
  color: rgb(208, 219, 239);
  line-height: 6vh;
  text-shadow: -1px -1px 0 rgb(0, 119, 255, 0.7),
    1px -1px 0 rgb(0, 119, 255, 0.7), -1px 1px 0 rgb(0, 119, 255, 0.7),
    1px 1px 0 rgb(0, 119, 255, 0.7);
}
.screen-content {
  width: 100%;
  height: 92%;
  display: flex;
}
.screen-content .left-part {
  height: 98%;
  margin: 5px;
  flex: 3;
}
.screen-content .middle-part {
  height: 98%;
  margin: 5px;
  flex: 5;
}
.screen-content .right-part {
  margin: 5px;
  height: 98%;
  flex: 3;
}
</style>