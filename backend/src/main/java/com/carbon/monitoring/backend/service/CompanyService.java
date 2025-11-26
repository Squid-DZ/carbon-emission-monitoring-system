package com.carbon.monitoring.backend.service;

import com.carbon.monitoring.backend.entity.Company;
import com.carbon.monitoring.backend.entity.Emission;
import com.github.pagehelper.PageInfo;

import java.time.LocalDateTime;

public interface CompanyService {
    PageInfo<Company> selectCompanyPage(Company company, Integer pageNum, Integer pageSize);
}
