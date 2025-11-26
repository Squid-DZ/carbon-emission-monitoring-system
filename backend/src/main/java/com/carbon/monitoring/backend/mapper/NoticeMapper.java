package com.carbon.monitoring.backend.mapper;

import com.carbon.monitoring.backend.entity.Notice;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface NoticeMapper {

    List<Notice> selectAll(Notice notice);

    @Select("select * from `notice` where notice_id = #{noticeId}")
    Notice selectById(Integer noticeId);

    List<Notice> selectList(Notice notice);

    void insert(Notice notice);

    void updateById(Notice notice);

    @Delete("delete from `notice` where notice_id = #{noticeId}")
    void deleteById(Integer noticeId);

}
