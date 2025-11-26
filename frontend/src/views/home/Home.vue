<template>
  <div class="container">
    <Header
      @clickUserImf="data.userImfVisiable = true"
      @clickUserPsw="data.userPswVisiable = true"
      :userImf="data.userImf"></Header>
    <div class="main-body">
      <div class="nav">
        <Navigation />
      </div>
      <div class="content">
        <RouterView />
      </div>
    </div>

    <UserImf
      v-model:userImfVisiable="data.userImfVisiable"
      @userImfChange="updateUserImf"></UserImf>

    <UserPsw v-model:userPswVisiable="data.userPswVisiable"></UserPsw>
  </div>
</template>

<script setup>
import { Header, Navigation, UserImf, UserPsw } from "@/components/home";
import { reactive, ref } from "vue";

const data = reactive({
  userImfVisiable: false,
  userPswVisiable: false,
  userImf: {
    userName: "",
    avatar: "",
  },
});
const updateUserImf = (userImf) => {
  data.userImf.userName = userImf.userName;
  data.userImf.avatar = userImf.avatar;
};
</script>

<style scoped>
.container {
  width: 100vw;
  height: 100vh;
}

.main-body {
  width: 100%;
  display: flex;
  background-color: rgba(220, 220, 220, 0.482);
  height: calc(100% - 75px);
  overflow: hidden;
}
.content {
  width: calc(100% - 150px);
}
@media (aspect-ratio < 1) {
  .nav {
    width: 65px;
  }
  .content {
    width: calc(100% - 65px);
    overflow-y: scroll;
  }
}
</style>
