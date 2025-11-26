package com.carbon.monitoring.backend.service.impl;

import com.carbon.monitoring.backend.entity.Emission;
import com.carbon.monitoring.backend.entity.Equipment;
import com.carbon.monitoring.backend.exception.CustomException;
import com.carbon.monitoring.backend.mapper.EmissionMapper;
import com.carbon.monitoring.backend.mapper.EquipmentMapper;
import com.carbon.monitoring.backend.service.EmissionService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class EmissionServiceImpl implements EmissionService {
    @Resource
    private EmissionMapper emissionMapper;
    @Resource
    private EquipmentMapper equipmentMapper;

    @Override
    public void addEmission(Emission emission) {
        Equipment dbEquipment = equipmentMapper.selectByCompanyAndName(emission.getCompanyId(),emission.getEquipmentName());
        if(dbEquipment != null){
            emission.setEquipmentId(dbEquipment.getEquipmentId());
            emissionMapper.insert(emission);
        }else{
            throw new CustomException("400","该设备不存在");
        }
    }

    @Override
    public void addKeyEmission(Emission keyEmission) {
        Equipment dbEquipment = equipmentMapper.selectByCompanyAndName(keyEmission.getCompanyId(),keyEmission.getEquipmentName());
        if(dbEquipment != null && dbEquipment.isCritical()){
            keyEmission.setEquipmentId(dbEquipment.getEquipmentId());
            emissionMapper.insertKeyEmission(keyEmission);
        }else{
            throw new CustomException("400","该重点设备不存在");
        }
    }

    @Override
    public List<Emission> selectComEmission(String companyId, LocalDateTime createdAt, LocalDateTime endAt) {
        return emissionMapper.selectComEmission(companyId,createdAt,endAt);
    }

    @Override
    public List<Map<String,Object>> selectEqEmission(String companyId, LocalDateTime createdAt, LocalDateTime endAt) {
        return emissionMapper.selectEqEmission(companyId,createdAt,endAt);
    }

    @Override
    public PageInfo<Emission> selectKeyEmissionPage(Emission emission, LocalDateTime createdAt, LocalDateTime endAt, Integer pageNum, Integer pageSize) {
        try {
            // 设置分页参数
            PageHelper.startPage(pageNum, pageSize);
            // 执行查询
            List<Emission> list = emissionMapper.selectKeyEmissionList(emission,createdAt,endAt);
            // 封装分页信息
            return new PageInfo<>(list);
        } finally {
            // 清除 PageHelper 的线程局部变量
            PageHelper.clearPage();
        }
    }
}
