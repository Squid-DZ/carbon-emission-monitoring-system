import axios from "axios";
import { ElMessage } from "element-plus";
import router from "../router";
const request = axios.create({
  baseURL: "http://localhost:9090",
  timeout: 30000, //后台接口超时时间
});

// request 拦截器
request.interceptors.request.use(
  (config) => {
    config.headers["Content-Type"] = "application/json;charset=utf-8";
    //将token加到请求头里面
    let user = JSON.parse(localStorage.getItem("code_user") || "{}");
    config.headers["token"] = user.token;
    return config;
  },
  (error) => {
    return {
      code: -1,
      msg: "请求配置错误",
      data: null,
      originalError: error,
    };
  }
);

// response 拦截器
request.interceptors.response.use(
  (response) => {
    let res = response.data;
    //兼容服务端返回的字符串数据
    if (typeof res === "string") {
      res = res ? JSON.parse(res) : res;
    }
    if (res.code == "401") {
      router.push("/login");
      ElMessage.error(res.msg);
    } else {
      return res;
    }
  },
  (error) => {
    let res = {
      code: -2,
      msg: "请求失败",
      data: null,
      originalError: error,
    };
    if (error.response) {
      if (error.response.status === 404) {
        res.code = 404;
        res.msg = "接口不存在";
        ElMessage.error("未找到请求接口");
      } else if (error.response.status === 500) {
        res.code = 500;
        res.msg = "系统异常";
        ElMessage.error("系统异常，请查看后端控制台报错");
      } else {
        res.code = error.response.status;
        res.msg = "其他错误";
        console.error(error.message);
      }
    } else if (error.request) {
      // 请求已发出但无响应（如网络断开、CORS 拦截）
      ElMessage.error("网络错误，请检查连接或后端服务");
    } else {
      // 其他错误（如请求配置错误）
      ElMessage.error("请求失败：" + error.message);
    }
    return error;
  }
);

/**
 * requestWithRetry - 自动重试请求
 * @param {Function} requestFn - 返回 Promise 的请求函数
 * @param {Number} retries - 重试次数
 * @param {Number} delay - 重试间隔(ms)
 */
export async function requestWithRetry(requestFn, retries = 2, delay = 500) {
  let attempt = 0;
  while (attempt <= retries) {
    const res = await requestFn();
    if (!res.code.match(/^2[0-9]{2}/)) {
      ElMessage.error("系统异常，请稍后再试");
      console.warn(`请求失败，请求第 ${attempt} 次: ${res.code}`);
      attempt++;
      if (attempt > retries) return res;
      // 延迟delay毫秒后再试
      await new Promise((res) => setTimeout(res, delay));
    } else {
      return res;
    }
  }
}

/**
 * batchRequest - 批量请求
 * @param {Array} requests - [{ key: 'user', fn: () => request.get('/user') }, ...]
 * @param {Number} retries - 每个请求重试次数
 */
export async function batchRequest(requests, retries = 2) {
  const results = await Promise.allSettled(
    requests.map((r) => requestWithRetry(r.fn, retries))
  );
  // requestWithRetry里面已经做了错误判断了，所以这里只需要判断一下Promise状态就好
  const data = {};
  requests.forEach((r, index) => {
    if (results[index].status === "fulfilled") {
      data[r.key] = results[index].value.data;
    } else {
      data[r.key] = { error: results[index].reason.message || "请求失败" };
    }
  });

  return data;
}

export default request;
