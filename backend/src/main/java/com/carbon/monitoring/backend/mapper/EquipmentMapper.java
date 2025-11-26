package com.carbon.monitoring.backend.mapper;

import com.carbon.monitoring.backend.entity.Equipment;
import com.carbon.monitoring.backend.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface EquipmentMapper {
    @Select("select type as name, count(type) as value from equipment where company_id = #{companyId} group by type")
    List<Map<String, Object>> selectEqCount(@Param("companyId") String companyId);

    List<Equipment> selectEquipmentList(Equipment equipment);
    Equipment selectByCompanyAndName(@Param("companyId") String companyId, @Param("equipmentName")String equipmentName);

    void insert(Equipment equipment);
    void update(Equipment equipment);
    @Delete("delete from `equipment` where equipment.equipment_id = #{equipmentId}")
    void deleteById(Integer equipmentId);

    void deleteByIds(List<Integer> equipmentIds);
}
