package com.kenchin.resume_analyzer.resume_analyzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kenchin.resume_analyzer.resume_analyzer.service.resumeAnalysis;
import com.kenchin.resume_analyzer.resume_analyzer.service.resumeService;

import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    @Autowired
    private resumeService resumeservice;
    @Autowired
    private resumeAnalysis resumeanalysis;

    @PostMapping("/analyze")
    public ResponseEntity<String> analyzer(@RequestParam("file") MultipartFile file,
            @RequestParam(value = "jobDescription", required = false, defaultValue = "") String jobDescription) {

        try {
            String text = resumeservice.extractString(file);
            String analysis = resumeanalysis.analyzer(jobDescription, text);
            return ResponseEntity.ok(analysis);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error" + e.getMessage());
        }
    }

    @PostMapping("/text-extract")
    public ResponseEntity<String> textExtract(
            @RequestParam("file") MultipartFile file) {
        try {
            String text = resumeservice.extractString(file);
            return ResponseEntity.ok(text);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error" + e.getMessage());
        }
    }

}
