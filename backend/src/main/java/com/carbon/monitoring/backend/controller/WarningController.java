package com.carbon.monitoring.backend.controller;

import com.carbon.monitoring.backend.common.Result;
import com.carbon.monitoring.backend.entity.Email;
import com.carbon.monitoring.backend.service.WarningService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/warning")
public class WarningController {
    @Resource
    private WarningService warningService;

    @PostMapping("/email")
    public Result sendWarningEmail(@RequestBody Email email){
        warningService.sendWarningEmail(email);
        return Result.success();
    }
}
