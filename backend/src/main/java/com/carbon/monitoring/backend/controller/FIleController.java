package com.carbon.monitoring.backend.controller;

import com.carbon.monitoring.backend.common.Result;
import com.carbon.monitoring.backend.service.FileService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/files")
public class FIleController {
    //获取项目根路径加上文件上传路径
    private  static final String filePath = System.getProperty("user.dir") + "/files/";
    @Resource
    private FileService fileService;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) {
        String url = fileService.upload(filePath,file);
        return Result.success(url);
    }

    @GetMapping("/download/{fileName}")
    public Result download(@PathVariable String fileName, HttpServletResponse response) {
        if(fileService.download(filePath,fileName,response))
            return Result.success();
        return Result.error();
    }

    @PostMapping("/wang/upload")
    public Map<String,Object> wangEditorUpload(MultipartFile file) {
        return fileService.wangEditorUpload(filePath,file);
    }
}
