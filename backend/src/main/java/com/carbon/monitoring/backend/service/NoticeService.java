package com.carbon.monitoring.backend.service;


import com.carbon.monitoring.backend.entity.Notice;
import com.github.pagehelper.PageInfo;


import java.util.List;

public interface NoticeService {
    void addNotice(Notice notice);

    void update(Notice Notice);

    void deleteById(Integer noticeId);

    void deleteBatch(List<Integer> noticeIds);

    List<Notice> selectAll(Notice Notice);

    Notice selectById(Integer noticeId);

    List<Notice> selectList(Notice Notice);

    PageInfo<Notice> selectPage(Notice Notice,Integer pageNum, Integer pageSize);

}
