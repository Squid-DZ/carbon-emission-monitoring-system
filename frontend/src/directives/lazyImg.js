import { useIntersectionObserver } from "@vueuse/core";
import placeholderImg from "../assets/image/placeholder_img.png";
const vLazyImg = {
  mounted: (el, binding) => {
    el.src = placeholderImg;
    // 竖屏的滚动容器不同所以需要判断
    const screenWidth = document.documentElement.clientWidth;
    const screenHeight = document.documentElement.clientHeight;
    const isVertical = screenWidth / screenHeight < 1;
    console.log(isVertical);
    let rootContainer = isVertical
      ? el.closest(".content")
      : el.closest(".item-box");

    const { stop } = useIntersectionObserver(
      el,
      ([entry], observerElement) => {
        if (entry.isIntersecting) {
          el.src = binding.value;
          stop();
        }
      },
      {
        threshold: 0.3,
        root: rootContainer,
        rootMargin: "0px 0px -30px",
      }
    );
  },
};
// 局部指令
export { vLazyImg };

// 全局指令的导出方式
// export default {
//   // app.use 的方式使用
//   install: (app) => {
//     app.directive('imgLazy', imgLazy)
//   }
// }
