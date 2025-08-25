package com.github.savitarx.summarize_service.service;

import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class VideoService {

    private final WebClient webClient;
    private final String hfApiKey;

    public VideoService(WebClient.Builder builder,
                        @Value("${huggingface.api.key}") String hfApiKey) {
        this.hfApiKey = hfApiKey;
        this.webClient = builder
                .baseUrl("https://api-inference.huggingface.co/models")
                .build();
    }

    public String getSummary(String url) {
        // 1. Extract transcript (this is just a placeholder!)
        String transcript = fetchTranscriptFromYoutube(url);
        System.out.println("Transcript: " + transcript);

        // 2. Send transcript to Hugging Face
        String model = "facebook/bart-large-cnn";

        String response = webClient.post()
                .uri("/" + model)
                .header("Authorization", "Bearer " +hfApiKey )
                .bodyValue(Map.of("inputs", transcript))
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return response;
    }

    private String fetchTranscriptFromYoutube(String url) {
        String transcript = """
    So, I'll start with this: a few years ago, I started studying vulnerability.
    I wanted to understand human connection—why we feel disconnected and how to connect better.
    I found that connection is why we are here. We believe it or not, it’s the reason we do what we do.
    But connection requires vulnerability. Vulnerability is uncertainty, risk, and emotional exposure.
    We cannot be brave, we cannot love, we cannot empathize, and we cannot create without vulnerability.
    I also discovered that people who have a strong sense of love and belonging believe they are worthy of love and belonging.
    They have what I call “wholeheartedness.” These people embrace vulnerability and practice gratitude and joy.
    On the other hand, those who are afraid of being vulnerable often numb their emotions or shame themselves.
    This fear of vulnerability disconnects them from themselves and others.
    Over time, I realized that the ability to be vulnerable is the key to creativity, courage, and meaningful connection.
    And learning this has completely changed the way I live my life.
    """;
        return transcript;

    }




}