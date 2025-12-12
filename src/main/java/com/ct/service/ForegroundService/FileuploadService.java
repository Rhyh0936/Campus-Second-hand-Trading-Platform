package com.ct.service.ForegroundService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class FileuploadService {

    @Value("${web.upload-path}")
    private String uploadPath;
    
    @Value("${server.port}") // 注入端口配置，避免硬编码
    private String serverPort;

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd/");

    public List<String> imgUpload(MultipartFile[] files) {
        List<String> result = new ArrayList<>();
        for (MultipartFile uploadFile : files) {
            // 直接使用基础目录，不创建日期子目录
            File folder = new File(uploadPath);
            if(!folder.isDirectory()){
                folder.mkdirs();
            }
            String fileName = uploadFile.getOriginalFilename();
            try {
                // 构建完整的文件保存路径（直接放在基础目录）
                File destFile = new File(folder, fileName);
                uploadFile.transferTo(destFile);
                // 返回正确的访问URL：端口 + 文件名（无日期路径）
                result.add("http://localhost:" + serverPort + "/" + fileName);
            } catch (IOException e){
                System.err.println(e.getMessage());
            }
        }
        return result;
    }
}