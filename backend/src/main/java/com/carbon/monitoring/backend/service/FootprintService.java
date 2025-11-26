package com.carbon.monitoring.backend.service;

import com.carbon.monitoring.backend.entity.Equipment;
import com.carbon.monitoring.backend.entity.Footprint;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface FootprintService {
    List<Footprint> selectFootprintList(Footprint footprint);
    PageInfo<Footprint> selectFootprintPage(Footprint footprint, Integer pageNum, Integer pageSize);
    void addFootprint(Footprint footprint);
    void deleteFootprint(Integer footprintId);
    void updateFootprint(Footprint footprint);
}
