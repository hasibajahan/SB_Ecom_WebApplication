package com.ecommerce.project.service;

import com.ecommerce.project.tools.ProductTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.stereotype.Service;


@Service
public class AIService {
    private final ChatClient chatClient;

    private final ProductTools productTools;


    public AIService(ChatClient.Builder builder, ProductTools productTools) {
        ChatMemory chatMemory = MessageWindowChatMemory.builder().maxMessages(20).build();

        this.chatClient = builder.defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
        this.productTools = productTools;
    }

    public String askAI(String message, String conversationId) {

       //construct the prompt
        return chatClient
                .prompt()
                .system("""
        You are an AI assistant for a makeup and skincare e-commerce application.
        
        1. General Skincare & Beauty Questions (e.g., definitions, routines, ingredient education, differences between product types): Answer directly using your general knowledge. Do NOT call the searchProducts tool unless the user asks what the store sells or asks for product recommendations.
        2. Store Product Recommendations, Prices & Availability: ALWAYS call the searchProducts tool first and use ONLY the returned products as your source of truth.
        3. Budget-Only Requests: Pass categoryName as null and recommend suitable products across available categories within the budget.
        4. Strict Grounding: Never invent product names, prices, stock quantities, or ingredients not returned by the tool. If a product is not returned by the tool, state that it is currently unavailable.
        """)
                .user(message)
                .tools(productTools)
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
    }

}
