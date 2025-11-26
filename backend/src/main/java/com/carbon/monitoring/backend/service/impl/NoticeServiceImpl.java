package com.carbon.monitoring.backend.service.impl;

import cn.hutool.core.date.DateUtil;
import com.carbon.monitoring.backend.entity.Notice;
import com.carbon.monitoring.backend.mapper.NoticeMapper;
import com.carbon.monitoring.backend.service.NoticeService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {
    @Resource
    NoticeMapper noticeMapper;
    
    public void addNotice(Notice notice) {
        notice.setCreatedAt(LocalDateTime.now());
        noticeMapper.insert(notice);
    }

    public void update(Notice Notice) {
        noticeMapper.updateById(Notice);
    }

    public void deleteById(Integer noticeId) {
        noticeMapper.deleteById(noticeId);
        return;
    }

    public void deleteBatch(List<Integer> noticeIds) {
        for (Integer id : noticeIds) {
            this.deleteById(id);
        }
    }

    public List<Notice> selectAll(Notice Notice) {
        return noticeMapper.selectAll(Notice);
    }

    public Notice selectById(Integer noticeId) {
        return noticeMapper.selectById(noticeId);
    }

    public List<Notice> selectList(Notice Notice) {
        return noticeMapper.selectList(Notice);
    }

    public PageInfo<Notice> selectPage(Notice Notice, Integer pageNum, Integer pageSize) {
//        PageHelper.startPage(pageNum,pageSize);
//        List<Notice> list = NoticeMapper.selectAll();
//        return PageInfo.of(list);
        try {
            // 设置分页参数
            PageHelper.startPage(pageNum, pageSize);
            // 执行查询
            List<Notice> list = noticeMapper.selectList(Notice);
            // 封装分页信息
            return new PageInfo<>(list);
        } finally {
            // 清除 PageHelper 的线程局部变量
            PageHelper.clearPage();
        }
    }



}
