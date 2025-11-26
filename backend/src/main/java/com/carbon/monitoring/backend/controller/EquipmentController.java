package com.carbon.monitoring.backend.controller;

import com.carbon.monitoring.backend.common.Result;
import com.carbon.monitoring.backend.entity.Equipment;
import com.carbon.monitoring.backend.service.EquipmentService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipment")
public class EquipmentController {
    @Resource
    private EquipmentService equipmentService;

    @PostMapping("/addEquipment")
    public Result addEquipment(@RequestBody Equipment equipment){
        equipmentService.addEquipment(equipment);
        return Result.success(equipment);
    }
    @DeleteMapping("/deleteEquipment")
    public Result deleteEquipment(@RequestParam Integer equipmentId){
        equipmentService.deleteEquipment(equipmentId);
        return Result.success();
    }
    @DeleteMapping("/deleteEquipmentBatch")
    public Result deleteEquipment(@RequestBody List<Integer> equipmentIds){
        System.out.println(equipmentIds);
        equipmentService.deleteBatch(equipmentIds);
        return Result.success();
    }
    @PutMapping("/updateEquipment")
    public Result updateEquipment(@RequestBody Equipment equipment){
        equipmentService.updateEquipment(equipment);
        return  Result.success();
    }

    @GetMapping("/selectEqCount")
    public Result selectEqCount(@RequestParam String companyId){
        return Result.success(equipmentService.selectEqCount(companyId));
    }
    @GetMapping("/selectEquipmentList")
    public Result selectComEquipmentList(@RequestBody Equipment equipment){
        return Result.success(equipmentService.selectComEquipmentList(equipment));
    }
    @PostMapping("/selectEquipmentPage")
    public Result selectComEquipmentPage(@RequestBody Equipment equipment,
                                    @RequestParam(defaultValue = "1") Integer pageNum,
                                    @RequestParam(defaultValue = "5") Integer pageSize){
        PageInfo<Equipment> list = equipmentService.selectEquipmentPage(equipment,pageNum,pageSize);
        return Result.success(list);
    }
}
