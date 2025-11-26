import request from "../utils/request";

export const selectCompanyPage = async (company, pageNum, pageSize) => {
  const imf = await request.post(`/company/selectCompanyPage`, company, {
    params: { pageNum, pageSize },
  });
  return imf;
};
