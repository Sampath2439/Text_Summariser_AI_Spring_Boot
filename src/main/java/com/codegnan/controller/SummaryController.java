package com.codegnan.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.codegnan.service.FileTextExtractor;
import com.codegnan.service.SummaryService;

@RestController
@RequestMapping("/api/summarize")
@CrossOrigin
public class SummaryController {

    private final FileTextExtractor extractor;
    private final SummaryService summaryService;

    public SummaryController(FileTextExtractor extractor, SummaryService summaryService) {
        this.extractor = extractor;
        this.summaryService = summaryService;
    }

    @PostMapping("/file")
    public ResponseEntity<?> summarizeFile(@RequestParam("file") MultipartFile file) {
        try {
            String text = extractor.extractText(file);

            if (text.isBlank()) {
                return ResponseEntity.badRequest().body("File contains no text.");
            }

            String summary = summaryService.summarize(text);
            return ResponseEntity.ok(summary);

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/text")
    public ResponseEntity<?> summarizeText(@RequestBody String text) {
        return ResponseEntity.ok(summaryService.summarize(text));
    }
}
