package com.carbon.monitoring.backend.service.impl;


import com.carbon.monitoring.backend.entity.Company;
import com.carbon.monitoring.backend.entity.Equipment;

import com.carbon.monitoring.backend.exception.CustomException;
import com.carbon.monitoring.backend.mapper.CompanyMapper;
import com.carbon.monitoring.backend.mapper.EquipmentMapper;
import com.carbon.monitoring.backend.service.EquipmentService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class EquipmentServiceImpl implements EquipmentService {
    @Resource
    private EquipmentMapper equipmentMapper;
    @Resource
    private CompanyMapper companyMapper;
    private static final int BATCH_SIZE = 1000;
    @Override
    public List<Map<String, Object>> selectEqCount(String companyId) {
        return equipmentMapper.selectEqCount(companyId);
    }

    @Override
    public List<Equipment> selectComEquipmentList(Equipment equipment) {
        return equipmentMapper.selectEquipmentList(equipment);
    }

    @Override
    public PageInfo<Equipment> selectEquipmentPage(Equipment equipment, Integer pageNum, Integer pageSize) {
        try {
            // 设置分页参数
            PageHelper.startPage(pageNum, pageSize);
            // 执行查询
            List<Equipment> list = equipmentMapper.selectEquipmentList(equipment);
            // 封装分页信息
            return new PageInfo<>(list);
        } finally {
            // 清除 PageHelper 的线程局部变量
            PageHelper.clearPage();
        }
    }

    @Override
    public Equipment addEquipment(Equipment equipment) {
        Company dbCompany = companyMapper.selectByCompanyId(equipment.getCompanyId());
        if(dbCompany != null){
            equipmentMapper.insert(equipment);
            return equipment;
        }else{
            throw new CustomException("400","非法添加");
        }
    }

    @Override
    public void deleteEquipment(Integer equipmentId) {
        equipmentMapper.deleteById(equipmentId);
    }

    @Override
    public void deleteBatch(List<Integer> equipmentIds) {
        int total = equipmentIds.size();
        for (int i = 0; i < total; i += BATCH_SIZE) {

            // 分批切片
            List<Integer> subList = equipmentIds.subList(i, Math.min(i + BATCH_SIZE, total));

            // 每批执行一次批量删除
            equipmentMapper.deleteByIds(subList);
        }
    }

    @Override
    public void updateEquipment(Equipment equipment) {
        equipmentMapper.update(equipment);
    }
}
