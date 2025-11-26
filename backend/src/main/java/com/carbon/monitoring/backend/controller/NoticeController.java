package com.carbon.monitoring.backend.controller;

import com.carbon.monitoring.backend.common.Result;
import com.carbon.monitoring.backend.entity.Equipment;
import com.carbon.monitoring.backend.entity.Notice;
import com.carbon.monitoring.backend.service.NoticeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notice")
public class NoticeController {
    @Resource
    private NoticeService noticeService;

    @PostMapping("/addNotice")
    public Result addNotice(@RequestBody Notice notice) {
        noticeService.addNotice(notice);
        return Result.success();
    }
    @DeleteMapping("/deleteNotice")
    public Result deleteNotice(@RequestParam Integer noticeId){
        noticeService.deleteById(noticeId);
        return Result.success();
    }
    @DeleteMapping("/DeleteNoticeBatch")
    public Result DeleteNoticeBatch(@RequestParam List<Integer> noticeIds){
        noticeService.deleteBatch(noticeIds);
        return Result.success();
    }
    @PutMapping("/updateNotice")
    public Result updateNotice(@RequestBody Notice notice){
        noticeService.update(notice);
        return  Result.success();
    }
    @GetMapping("/selectNoticeList")
    public Result selectNoticeList(Notice notice) {
        List<Notice> list = noticeService.selectList(notice);
        return Result.success(list);
    }
    @PostMapping("/selectNoticePage")
    public Result selectComUserPage(@RequestBody Notice notice,
                                    @RequestParam(defaultValue = "1") Integer pageNum,
                                    @RequestParam(defaultValue = "5") Integer pageSize){
        PageInfo<Notice> list = noticeService.selectPage(notice,pageNum,pageSize);
        return Result.success(list);
    }
}
