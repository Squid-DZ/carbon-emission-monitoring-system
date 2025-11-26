import axios from "axios";
import { ElMessage } from "element-plus";

const request = axios.create({
  baseURL: "http://localhost:9090",
  timeout: 30000, //后台接口超时时间
});

// request 拦截器
// 可以设置一些在发送前对请求的处理
request.interceptors.request.use(
  (config) => {
    config.headers["Content-Type"] = "application/json;charset=utf-8";
    //将token加到请求头里面
    let user = JSON.parse(localStorage.getItem("code_user") || "{}");
    config.headers["token"] = user.token;
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// response 拦截器
// 可以在接口响应后做一些结果的处理
request.interceptors.response.use(
  (response) => {
    let res = response.data;
    //兼容服务端返回的字符串数据
    if (typeof res === "string") {
      res = res ? JSON.parse(res) : res;
    }
    if (res.code == "401") {
      ElMessage.error(res.msg);
    } else {
      return res;
    }
  },
  (error) => {
    if (error.response) {
      if (error.response.status === 404) {
        ElMessage.error("未找到请求接口");
      } else if (error.response.status === 500) {
        ElMessage.error("系统异常，请查看后端控制台报错");
      } else {
        console.error(error.message);
      }
    } else if (error.request) {
        // 请求已发出但无响应（如网络断开、CORS 拦截）
        ElMessage.error("网络错误，请检查连接或后端服务");
    } else {
        // 其他错误（如请求配置错误）
        ElMessage.error("请求失败：" + error.message);
    }
    return Promise.reject(error);
  }
);

export default request;
