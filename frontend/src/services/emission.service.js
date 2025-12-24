import request from "../utils/request";

export const selectKeyEmissionPage = async (
  emission,
  createdAt,
  endAt,
  pageNum,
  pageSize
) => {
  if (createdAt != null) {
    var newCreatedAt = createdAt.toISOString().slice(0, -5);
    var newEndAt = endAt.toISOString().slice(0, -5);
  } else {
    var newCreatedAt = null;
    var newEndAt = null;
  }
  const imf = await request.post(`/emission/selectKeyEmissionPage`, emission, {
    params: { createdAt: newCreatedAt, endAt: newEndAt, pageNum, pageSize },
  });
  return imf;
};

// 单条碳排放数据
export const selectComEmission = async (companyId, createdAt, endAt) => {
  if (createdAt != null) {
    var newCreatedAt = createdAt.toISOString().slice(0, -5);
    var newEndAt = endAt.toISOString().slice(0, -5);
  } else {
    var newCreatedAt = null;
    var newEndAt = null;
  }
  const imf = await request.get(`/emission/selectComEmission`, {
    params: { companyId, createdAt: newCreatedAt, endAt: newEndAt },
  });
  return imf;
};

// 查询设备排放（按设备类型汇总）
export const selectEqEmission = async (companyId, createdAt, endAt) => {
  if (createdAt != null) {
    var newCreatedAt = createdAt.toISOString().slice(0, -5);
    var newEndAt = endAt.toISOString().slice(0, -5);
  } else {
    var newCreatedAt = null;
    var newEndAt = null;
  }
  const imf = await request.get(`/emission/selectEqEmission`, {
    params: { companyId, createdAt: newCreatedAt, endAt: newEndAt },
  });
  // 将数据整理成Echart需要的格式
  const emissions = [];
  const types = [];
  if (imf.code == "200" && Array.isArray(imf.data)) {
    imf.data.forEach((item) => {
      if (item.emission_data != undefined) {
        emissions.push(item.emission_data);
      }
      if (item.type != undefined) {
        switch (item.type) {
          case "boiler":
            item.type = "锅炉";
            break;
          case "generator":
            item.type = "发电机";
            break;
          case "furnace":
            item.type = "熔炉";
            break;
          case "compressor":
            item.type = "压缩机";
            break;
          case "motor":
            item.type = "电动机";
            break;
          case "HVAC":
            item.type = "暖通空调";
            break;
          default:
            item.type = "其他";
            break;
        }
        types.push(item.type);
      }
    });
    imf.data = [emissions, types];
  }
  return imf;
};

export const addEmission = async (emission) => {
  const imf = await request.post(`/emission/addEmission`, emission);
  return imf;
};

export const addKeyEmission = async (keyEmission) => {
  const imf = await request.post(`/emission/addKeyEmission`, keyEmission);
  return imf;
};
