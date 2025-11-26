package com.carbon.monitoring.backend.controller;

import com.carbon.monitoring.backend.common.Result;
import com.carbon.monitoring.backend.entity.Company;
import com.carbon.monitoring.backend.mapper.CompanyMapper;
import com.carbon.monitoring.backend.service.CompanyService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/company")
public class CompanyController {
    @Resource
    CompanyService companyService;

    @PostMapping("selectCompanyPage")
    public Result selectCompanyPage(@RequestBody Company company,
                                    @RequestParam Integer pageNum,
                                    @RequestParam Integer pageSize){
        return Result.success(companyService.selectCompanyPage(company,pageNum,pageSize));
    }
}
