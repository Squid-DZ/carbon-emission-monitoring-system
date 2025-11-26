package com.carbon.monitoring.backend.mapper;

import com.carbon.monitoring.backend.entity.Emission;
import org.apache.ibatis.annotations.MapKey;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface EmissionMapper {
    List<Emission> selectComEmission(String companyId, LocalDateTime createdAt,LocalDateTime endAt);
    @MapKey("type")
    List<Map<String,Object>> selectEqEmission(String companyId,
                                              LocalDateTime createdAt,
                                              LocalDateTime endAt);

    List<Emission> selectKeyEmissionList(Emission emission, LocalDateTime createdAt, LocalDateTime endAt);

    void insert(Emission emission);
    void insertKeyEmission(Emission keyEmission);

}
