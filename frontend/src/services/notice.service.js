import { notificationEmits } from "element-plus";
import request from "../utils/request";

export const selectNoticePage = async (notice, pageNum, pageSize) => {
  console.log(notice);
  const imf = await request.post(`/notice/selectNoticePage`, notice || null, {
    params: { pageNum, pageSize },
  });
  return imf;
};

export const addNotice = async (notice) => {
  const imf = await request.post(`/notice/addNotice`, notice);
  return imf;
};

export const updateNotice = async (notice) => {
  const imf = await request.put(`/notice/updateNotice`, notice);
  return imf;
};

export const deleteNotice = async (noticeId) => {
  const imf = await request.delete("/notice/deleteNotice", {
    params: { noticeId: noticeId },
  });
  if (imf.code == "200") {
    return true;
  } else {
    return false;
  }
};
