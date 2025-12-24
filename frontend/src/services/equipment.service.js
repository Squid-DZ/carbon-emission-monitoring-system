import request from "../utils/request";

export const selectEquipmentPage = async (equipment, pageNum, pageSize) => {
  const imf = await request.post(`/equipment/selectEquipmentPage`, equipment, {
    params: { pageNum, pageSize },
  });
  return imf;
};
// 查询设备数量
export const selectEqCount = async (companyId) => {
  const imf = await request.get(`/equipment/selectEqCount`, {
    params: { companyId },
  });
  if (Array.isArray(imf.data)) {
    let eqCount = [];
    imf.data.forEach((item) => {
      switch (item.name) {
        case "boiler":
          item.name = "锅炉";
          break;
        case "generator":
          item.name = "发电机";
          break;
        case "furnace":
          item.name = "熔炉";
          break;
        case "compressor":
          item.name = "压缩机";
          break;
        case "motor":
          item.name = "电动机";
          break;
        case "HVAC":
          item.name = "暖通空调";
          break;
        default:
          item.name = "其他";
          break;
      }
      eqCount.push(item);
    });
    imf.data = eqCount;
  }
  return imf;
};

export const addEquipment = async (equipment) => {
  const imf = await request.post(`/equipment/addEquipment`, equipment);
  return imf;
};

export const updateEquipment = async (equipment) => {
  const imf = await request.put(`/equipment/updateEquipment`, equipment);
  return imf;
};

export const deleteEquipment = async (equipmentId) => {
  const imf = await request.delete(`/equipment/deleteEquipment`, {
    params: { equipmentId },
  });
  return imf;
};

export const deleteEquipmentBatch = async (equipmentIds) => {
  const imf = await request.delete(`/equipment/deleteEquipmentBatch`, {
    data: equipmentIds,
  });
  return imf;
};
