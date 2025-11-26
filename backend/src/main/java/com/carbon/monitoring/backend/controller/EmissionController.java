package com.carbon.monitoring.backend.controller;

import com.carbon.monitoring.backend.common.Result;
import com.carbon.monitoring.backend.entity.Emission;
import com.carbon.monitoring.backend.service.EmissionService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;




@RestController
@RequestMapping("/emission")
public class EmissionController {
    @Resource
    private EmissionService emissionService;
    @PostMapping("/addEmission")
    public Result addEmission(@RequestBody Emission emission){
        emissionService.addEmission(emission);
        return Result.success();
    }
    @PostMapping("/addKeyEmission")
    public Result addKeyEmission(@RequestBody Emission keyEmission){
        emissionService.addKeyEmission(keyEmission);
        return Result.success();
    }

    @GetMapping("/selectComEmission")
    public Result selectComEmission(@RequestParam String companyId,
                                    @RequestParam(defaultValue = "0000-01-01T00:00:00") String createdAt,
                                    @RequestParam(defaultValue = "9999-01-01T00:00:00") String endAt){
        LocalDateTime TimeCreatedAt = LocalDateTime.parse(createdAt);
        LocalDateTime TimeEndAt = LocalDateTime.parse(endAt);
        return Result.success(emissionService.selectComEmission(companyId,TimeCreatedAt,TimeEndAt));
    }

    @GetMapping("/selectEqEmission")
    public Result  selectEqEmission(@RequestParam String companyId,
                                    @RequestParam(defaultValue = "0000-01-01T00:00:00") String createdAt,
                                    @RequestParam(defaultValue = "9999-01-01T00:00:00") String endAt){
        LocalDateTime TimeCreatedAt = LocalDateTime.parse(createdAt);
        LocalDateTime TimeEndAt = LocalDateTime.parse(endAt);
        return Result.success(emissionService.selectEqEmission(companyId,TimeCreatedAt,TimeEndAt));
    }

    @PostMapping("/selectKeyEmissionPage")
    public Result selectKeyEmissionPage(@RequestBody Emission emission,
                                        @RequestParam(defaultValue = "0000-01-01T00:00:00") String createdAt,
                                        @RequestParam(defaultValue = "9999-01-01T00:00:00")String endAt,
                                        @RequestParam(defaultValue = "1")Integer pageNum,
                                        @RequestParam(defaultValue = "5")Integer pageSize){
        LocalDateTime TimeCreatedAt = LocalDateTime.parse(createdAt);
        LocalDateTime TimeEndAt = LocalDateTime.parse(endAt);
        PageInfo<Emission> list = emissionService.selectKeyEmissionPage(emission,TimeCreatedAt,TimeEndAt,pageNum,pageSize);
        return Result.success(list);
    }
}
