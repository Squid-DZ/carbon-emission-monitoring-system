package com.carbon.monitoring.backend.service;

import com.carbon.monitoring.backend.entity.Equipment;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface EquipmentService {
    List<Map<String, Object>> selectEqCount(String companyId);
    List<Equipment> selectComEquipmentList(Equipment equipment);
    PageInfo<Equipment> selectEquipmentPage(Equipment equipment, Integer pageNum, Integer pageSize);
    Equipment addEquipment(Equipment equipment);
    void deleteEquipment(Integer equipmentId);

    void deleteBatch(List<Integer> equipmentIds);
    void updateEquipment(Equipment equipment);
}
