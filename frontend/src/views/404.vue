<script setup>
import router from "@/router/index.js";
</script>

<template>
  <div>
    <h1>404非常抱歉，你要访问的页面不存在</h1>
    <div><el-button
        type="primary"
        @click="router.replace('/system')"
      >返回首页</el-button></div>
  </div>
</template>

<style scoped>
</style>