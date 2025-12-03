package com.example.sentiment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class SentimentController {

    @GetMapping("/api/sentiment")
    public Map<String,String> sentiment(@RequestParam String text) {
        // Простая mock логика 
        String t = text.toLowerCase();
        if (t.contains("злой") || t.contains("ужасный") || t.contains("ненависть")) {
            return Map.of("sentiment", "negative");
        } else if (t.contains("добро") || t.contains("справедливость") || t.contains("любовь") || t.contains("счастье")) {
            return Map.of("sentiment", "positive");
        } else {
            return Map.of("sentiment", "neutral");
        }
    }
}

