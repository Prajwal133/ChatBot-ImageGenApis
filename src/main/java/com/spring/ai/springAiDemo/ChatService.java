package com.spring.ai.springAiDemo;


import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    // chat model is like jdbc
    private final ChatModel chatmodel;

    public ChatService(ChatModel chatmodel) {
        this.chatmodel = chatmodel;
    }

    public String getResponse(String prompt) {
        return chatmodel.call(prompt);
    }

    public String getResponseOptions(String inputPrompt) {

        ChatResponse response = chatmodel.call(new Prompt(
                inputPrompt,
                OpenAiChatOptions.builder()
                        .model("gpt-4o")
                        .temperature(0.4)
                        .build()
        ));
        // high temp means random responses
        return response.getResult().getOutput().toString();
    }
}
