package com.rentvideo.controller;

import com.rentvideo.dto.VideoRequest;
import com.rentvideo.dto.VideoResponse;
import com.rentvideo.service.VideoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @PostMapping
    public ResponseEntity createVideo(@Valid @RequestBody VideoRequest request) {
        VideoResponse videoResponse = videoService.createVideo(request);
        return new ResponseEntity<>(videoResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List> getAllVideos() {
        List videos = videoService.getAllVideos();
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/available")
    public ResponseEntity<List> getAvailableVideos() {
        List videos = videoService.getAvailableVideos();
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/{id}")
    public ResponseEntity getVideoById(@PathVariable Long id) {
        VideoResponse videoResponse = videoService.getVideoById(id);
        return ResponseEntity.ok(videoResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity updateVideo(
            @PathVariable Long id,
            @Valid @RequestBody VideoRequest request) {
        VideoResponse videoResponse = videoService.updateVideo(id, request);
        return ResponseEntity.ok(videoResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.noContent().build();
    }
}