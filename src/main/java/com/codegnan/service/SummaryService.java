package com.codegnan.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SummaryService {

    private final ChatClient chatClient;

    public SummaryService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String summarize(String text) {

        String prompt = """
                Summarize the following content clearly using bullet points
                and short paragraphs. Keep important information only.

                Content:
                %s
                """.formatted(text);

        return chatClient.prompt()
                .system("You are an expert text summarizer.")
                .user(prompt)
                .call()
                .content();
    }
}
