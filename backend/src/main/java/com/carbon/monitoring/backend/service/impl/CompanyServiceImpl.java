package com.carbon.monitoring.backend.service.impl;

import com.carbon.monitoring.backend.entity.Company;
import com.carbon.monitoring.backend.entity.Emission;
import com.carbon.monitoring.backend.mapper.CompanyMapper;
import com.carbon.monitoring.backend.service.CompanyService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {
    @Resource
    CompanyMapper companyMapper;
    @Override
    public PageInfo<Company> selectCompanyPage(Company company, Integer pageNum, Integer pageSize) {
        try {
            // 设置分页参数
            PageHelper.startPage(pageNum, pageSize);
            // 执行查询
            List<Company> list = companyMapper.selectCompanyList(company);
            // 封装分页信息
            return new PageInfo<>(list);
        } finally {
            // 清除 PageHelper 的线程局部变量
            PageHelper.clearPage();
        }
    }
}
