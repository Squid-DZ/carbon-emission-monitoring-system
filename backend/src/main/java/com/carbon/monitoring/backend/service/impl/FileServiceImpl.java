package com.carbon.monitoring.backend.service.impl;

import cn.hutool.core.io.FileUtil;
import com.carbon.monitoring.backend.exception.CustomException;
import com.carbon.monitoring.backend.service.FileService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class FileServiceImpl implements FileService {
    @Override
    public String upload(String filePath, MultipartFile file) {
        //返回一个网络链接
        String originalFilename = file.getOriginalFilename();

        //如果目录不存在，需要先创建目录
        if (FileUtil.isDirectory(filePath)) {
            //创建files目录
            FileUtil.mkdir(filePath);
        }
        //提供文件存储的完整路径
        String fileName = System.currentTimeMillis() + "_" + originalFilename;//时间戳（唯一标识）加上文件名防止重复
        String realPath = filePath + fileName; //完整的文件路径
        try {
            FileUtil.writeBytes(file.getBytes(), realPath);
        } catch (IOException e){
            e.printStackTrace();
            throw new CustomException("500", "文件上传失败");
        }

        return "http://localhost:9090/files/download/" + fileName;
    }

    @Override
    public boolean download(String filePath, String fileName, HttpServletResponse response) {
        try {
            response.addHeader("Content-Disposition","attachment;filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
            OutputStream os =  response.getOutputStream();
            //完整的文件路径
            String realPath = filePath + fileName;
            FileUtil.readBytes(realPath);
            // 获取文件的字节数组
            byte[] bytes = FileUtil.readBytes(realPath);
            os.write(bytes);
            os.flush();
            os.close();
        } catch (IOException e) {
            throw new CustomException("500","文件下载失败");
        }
        return true;
    }

    @Override
    public Map<String, Object> wangEditorUpload(String filePath, MultipartFile file) {
        //返回一个网络链接
        String originalFilename = file.getOriginalFilename();
        //如果目录不存在，需要先创建目录
        if (FileUtil.isDirectory(filePath)) {
            //创建files目录
            FileUtil.mkdir(filePath);
        }
        //提供文件存储的完整路径
        String fileName = System.currentTimeMillis() + "_" + originalFilename;//时间戳（唯一标识）加上文件名防止重复
        String realPath = filePath + fileName; //完整的文件路径
        try {
            FileUtil.writeBytes(file.getBytes(), realPath);
        } catch (IOException e){
            e.printStackTrace();
            throw new CustomException("500", "文件上传失败");
        }
        String url = "http://localhost:9090/files/download/" + fileName;

        Map<String, Object> resMap = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> urlMap = new HashMap<>();
        urlMap.put("url", url);
        list.add(urlMap);
        resMap.put("errno", 0);
        resMap.put("data", list);
        return resMap;
    }
}
