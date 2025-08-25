package com.github.savitarx.summarize_service.controller;


import com.github.savitarx.summarize_service.service.VideoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService){
        this.videoService = videoService;
    }

    @PostMapping("/summarize")
    public ResponseEntity<?> summarizeVideo(@RequestBody Map<String, String> body) {
        try {
            String url = body.get("url");
            String summary = videoService.getSummary(url);
            return ResponseEntity.ok(summary);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Rate limit exceeded. Please try again later.");
        }
    }
}
