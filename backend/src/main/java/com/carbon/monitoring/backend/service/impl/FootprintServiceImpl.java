package com.carbon.monitoring.backend.service.impl;

import com.carbon.monitoring.backend.entity.Company;
import com.carbon.monitoring.backend.entity.Equipment;
import com.carbon.monitoring.backend.entity.Footprint;
import com.carbon.monitoring.backend.exception.CustomException;
import com.carbon.monitoring.backend.mapper.CompanyMapper;
import com.carbon.monitoring.backend.mapper.FootprintMapper;
import com.carbon.monitoring.backend.service.FootprintService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FootprintServiceImpl implements FootprintService {
    @Resource
    FootprintMapper footprintMapper;
    @Resource
    CompanyMapper companyMapper;
    @Override
    public List<Footprint> selectFootprintList(Footprint footprint) {
        return footprintMapper.selectFootprintList(footprint);
    }

    @Override
    public PageInfo<Footprint> selectFootprintPage(Footprint footprint, Integer pageNum, Integer pageSize) {
        try {
            // 设置分页参数
            PageHelper.startPage(pageNum, pageSize);
            // 执行查询
            List<Footprint> list = footprintMapper.selectFootprintList(footprint);
            // 封装分页信息
            return new PageInfo<>(list);
        } finally {
            // 清除 PageHelper 的线程局部变量
            PageHelper.clearPage();
        }
    }

    @Override
    public void addFootprint(Footprint footprint) {
        Company dbCompany = companyMapper.selectByCompanyId(footprint.getCompanyId());
        if(dbCompany != null){
            footprintMapper.insert(footprint);
        }else{
            throw new CustomException("400","非法添加");
        }
    }

    @Override
    public void deleteFootprint(Integer footprintId) {
        footprintMapper.deleteById(footprintId);
    }

    @Override
    public void updateFootprint(Footprint footprint) {
        footprintMapper.updata(footprint);
    }
}
