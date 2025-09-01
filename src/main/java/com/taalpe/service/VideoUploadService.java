package com.taalpe.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class VideoUploadService {
    
    private final String uploadDir = "uploads/videos/";
    private final Map<String, Map<String, Object>> uploadedVideos = new ConcurrentHashMap<>();
    
    public VideoUploadService() {
        // Create upload directory if it doesn't exist
        try {
            Path uploadPath = Paths.get(uploadDir);
            Files.createDirectories(uploadPath);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory", e);
        }
    }
    
    public Map<String, Object> uploadVideo(byte[] videoData, String fileName, String title, String description) {
        try {
            Path filePath = Paths.get(uploadDir + fileName);
            Files.write(filePath, videoData);
            
            // Store video metadata
            Map<String, Object> videoInfo = new HashMap<>();
            videoInfo.put("fileName", fileName);
            videoInfo.put("originalFileName", fileName.substring(fileName.indexOf('_') + 1));
            videoInfo.put("title", title);
            videoInfo.put("description", description);
            videoInfo.put("uploadTime", LocalDateTime.now());
            videoInfo.put("filePath", "/uploads/videos/" + fileName);
            videoInfo.put("fullUrl", "http://localhost:8080/taalpe/uploads/videos/" + fileName);
            videoInfo.put("fileSize", videoData.length);
            videoInfo.put("fileSizeFormatted", formatFileSize(videoData.length));
            videoInfo.put("status", "uploaded");
            
            uploadedVideos.put(fileName, videoInfo);
            
            // Return complete video information
            return videoInfo;
        } catch (IOException e) {
            throw new RuntimeException("Failed to save video file", e);
        }
    }
    
    public String uploadVideoLegacy(byte[] videoData, String fileName) {
        Map<String, Object> result = uploadVideo(videoData, fileName, "Untitled Video", "No description");
        return (String) result.get("filePath");
    }
    
    private String formatFileSize(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String pre = "KMGTPE".charAt(exp - 1) + "";
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), pre);
    }
    
    public List<Map<String, Object>> getAllUploadedVideos() {
        return new ArrayList<>(uploadedVideos.values());
    }
    
    public Map<String, Object> getVideoInfo(String fileName) {
        return uploadedVideos.get(fileName);
    }
}
