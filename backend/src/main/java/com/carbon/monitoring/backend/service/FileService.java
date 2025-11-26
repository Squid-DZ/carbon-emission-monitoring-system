package com.carbon.monitoring.backend.service;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface FileService {
    String upload(String filePath, MultipartFile file);
    boolean download(String filePath, String fileName, HttpServletResponse response);

    Map<String,Object> wangEditorUpload(String filePath, MultipartFile file);
}
