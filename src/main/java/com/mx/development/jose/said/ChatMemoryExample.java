package com.mx.development.jose.said;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;

/**
 * Example 04 - Chat memory with @MemoryId.
 *
 * Each user id gets its own conversation history. The chat memory provider
 * creates one window of the last 10 messages per id.
 */
public class ChatMemoryExample {

    static final String MODEL_NAME = "claude-haiku-5-5";

    public interface Assistant {

        String chat(@MemoryId String userId, @UserMessage String message);
    }

    public static void main(String[] args) {
        String apiKey = System.getenv("ANTHROPIC_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("Set the ANTHROPIC_API_KEY environment variable first.");
        }

        AnthropicChatModel model = AnthropicChatModel.builder()
                .apiKey(apiKey)
                .modelName(MODEL_NAME)
                .maxTokens(256)
                .build();

        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10))
                .build();

        System.out.println("[ana]  " + assistant.chat("ana", "Hi, my name is Ana. Please remember it."));
        System.out.println("[luis] " + assistant.chat("luis", "What is my name?"));
        System.out.println("[ana]  " + assistant.chat("ana", "What is my name?"));
    }
}
