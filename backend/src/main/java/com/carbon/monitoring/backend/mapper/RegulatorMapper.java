package com.carbon.monitoring.backend.mapper;

import com.carbon.monitoring.backend.entity.Regulator;

import java.util.List;

public interface RegulatorMapper {
    List<Regulator> selectAll();
    Regulator selectByRegulatorId(String regulatorId);

    void insert(Regulator user);
}
