package com.carbon.monitoring.backend.mapper;

import com.carbon.monitoring.backend.entity.Footprint;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface FootprintMapper {

    List<Footprint> selectFootprintList(Footprint footprint);

    void insert(Footprint footprint);
    @Delete("delete from `footprint` where footprint.footprint_id = #{footprintId}")
    void deleteById(Integer footprintId);
    void updata(Footprint footprint);
}
