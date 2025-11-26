package com.carbon.monitoring.backend.controller;

import com.carbon.monitoring.backend.common.Result;
import com.carbon.monitoring.backend.entity.Emission;
import com.carbon.monitoring.backend.entity.Equipment;
import com.carbon.monitoring.backend.entity.Footprint;
import com.carbon.monitoring.backend.service.FootprintService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/footprint")
public class FootprintController {
    @Resource
    private FootprintService footprintService;

    @PostMapping("/addFootprint")
    public Result addFootprint(@RequestBody Footprint footprint){
        footprintService.addFootprint(footprint);
        return Result.success();
    }
    @DeleteMapping("/deleteFootprint")
    public Result deleteFootprint(@RequestParam Integer footprintId){
        footprintService.deleteFootprint(footprintId);
        return Result.success();
    }
    @PutMapping("/updateFootprint")
    public Result updateFootprint(@RequestBody Footprint footprint){
        footprintService.updateFootprint(footprint);
        return Result.success();
    }
    @GetMapping("/selectFootprintList")
    public Result selectFootprintList(Footprint footprint) {
        List<Footprint> list = footprintService.selectFootprintList(footprint);
        return Result.success(list);
    }
    @PostMapping("/selectFootprintPage")
    public Result selectComUserPage(@RequestBody Footprint footprint,
                                    @RequestParam(defaultValue = "1") Integer pageNum,
                                    @RequestParam(defaultValue = "5") Integer pageSize){
        PageInfo<Footprint> list = footprintService.selectFootprintPage(footprint,pageNum,pageSize);
        return Result.success(list);
    }
}
