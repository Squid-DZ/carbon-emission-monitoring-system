import request from "../utils/request";

export const selectFootprintPage = async (footprint, pageNum, pageSize) => {
  const imf = await request.post(
    `/footprint/selectFootprintPage`,
    footprint || null,
    {
      params: { pageNum, pageSize },
    }
  );
  return imf;
};
export const addFootprint = async (footprint) => {
  const imf = await request.post(`/footprint/addFootprint`, footprint);
  return imf;
};

export const updateFootprint = async (footprint) => {
  const imf = await request.put(`/footprint/updateFootprint`, footprint);
  return imf;
};
