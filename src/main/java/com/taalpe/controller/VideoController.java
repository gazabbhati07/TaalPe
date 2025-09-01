package com.taalpe.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.taalpe.service.VideoUploadService;

@RestController
@RequestMapping("/api/v1/videos")
@CrossOrigin(origins = "*")
public class VideoController {

    @Autowired
    private VideoUploadService videoUploadService;

    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public ResponseEntity<Map<String, Object>> uploadVideo(
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title,
            @RequestParam("description") String description) {
        
        try {
            if (file.isEmpty()) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Please select a video file");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            // Basic validation
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("video/")) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("error", "Please upload a valid video file");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Map<String, Object> uploadResult = videoUploadService.uploadVideo(file.getBytes(), fileName, title, description);
            
            // Add success flag to response
            uploadResult.put("success", true);
            uploadResult.put("message", "Video uploaded successfully!");
            
            return ResponseEntity.ok(uploadResult);
            
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Error uploading video: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }
    
    @GetMapping("/feed")
    public ResponseEntity<List<Map<String, Object>>> getFeed() {
        List<Map<String, Object>> uploadedVideos = videoUploadService.getAllUploadedVideos();
        return ResponseEntity.ok(uploadedVideos);
    }
    
    @GetMapping("/list")
    public ResponseEntity<List<Map<String, Object>>> getAllVideos() {
        List<Map<String, Object>> uploadedVideos = videoUploadService.getAllUploadedVideos();
        return ResponseEntity.ok(uploadedVideos);
    }
    
    @PostMapping("/{videoId}/like")
    public ResponseEntity<String> likeVideo(@PathVariable Long videoId) {
        // TODO: Implement like functionality
        return ResponseEntity.ok("Video " + videoId + " liked! ❤️");
    }
}
