package com.carbon.monitoring.backend.mapper;

import com.carbon.monitoring.backend.entity.Company;


import java.util.List;

public interface CompanyMapper {
    List<Company> selectAll();
    Company selectByCompanyId(String companyId);
    List<Company> selectCompanyList(Company company);
    void insert(Company company);
}
