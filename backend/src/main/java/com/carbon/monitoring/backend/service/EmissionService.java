package com.carbon.monitoring.backend.service;

import com.carbon.monitoring.backend.entity.Emission;
import com.carbon.monitoring.backend.entity.Equipment;
import com.github.pagehelper.PageInfo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface EmissionService {
    void addEmission(Emission emission);
    void addKeyEmission(Emission keyEmission);

    List<Emission> selectComEmission(String companyId, LocalDateTime createdAt, LocalDateTime endAt);
    List<Map<String,Object>> selectEqEmission(String companyId, LocalDateTime createdAt, LocalDateTime endAt);
    PageInfo<Emission> selectKeyEmissionPage(Emission emission, LocalDateTime createdAt, LocalDateTime endAt, Integer pageNum, Integer pageSize);

}
