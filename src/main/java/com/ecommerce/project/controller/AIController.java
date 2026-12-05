package com.ecommerce.project.controller;

import com.ecommerce.project.payload.AIRequest;
import com.ecommerce.project.service.AIService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final AIService aiService;

    public AIController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/ask")
    public String askAI(@RequestBody AIRequest request) {
        String conversationId = (request.getConversationId() != null && !request.getConversationId().isBlank())
                ? request.getConversationId()
                : "Default-session";

        return aiService.askAI(request.getMessage(),conversationId);
    }


}
