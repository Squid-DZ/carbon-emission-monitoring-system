import request from "../utils/request";

export const getUserImf = async (id) => {
  const userId = parseInt(id);
  const imf = await request.post(`/user/selectById?id=${userId}`);
  if (imf.data.companyId) imf.data.sectorId = imf.data.companyId;
  else if (imf.data.regulatorId) imf.data.sectorId = imf.data.regulatorId;
  return imf;
};

export const updateUserAvatar = async (userId, avatarUrl) => {
  const imf = await request.put(`/user/updateAvatar`, {
    userId: userId,
    avatar: avatarUrl,
  });
  return imf;
};

export const updateUserImf = async (user) => {
  const imf = await request.put(`/user/updateUserImf`, user);
  return imf;
};

export const selectComUserPage = async (user, pageNum, pageSize) => {
  const imf = await request.post(`/user/selectComUserPage`, user, {
    params: { pageNum, pageSize },
  });
  return imf;
};

export const addComUser = async (user) => {
  const imf = await request.post(`/user/addComUser`, user);
  return imf;
};
