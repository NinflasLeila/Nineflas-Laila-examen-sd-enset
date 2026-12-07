package com.net.chatbotservice.controller;



import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder, ToolCallbackProvider mcpTools) {
        this.chatClient = builder
                .defaultSystem("Tu es un assistant bancaire. Réponds en français, "
                        + "uniquement à partir des outils fournis (lecture seule).")
                .defaultToolCallbacks(mcpTools)
                .build();
    }

    @PostMapping
    public String ask(@RequestBody String question) {
        return chatClient.prompt().user(question).call().content();
    }
}