package org.example.langchain4j.config;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAiChatModelFallbackConfig {

    @Bean("openAiChatModel")
    @ConditionalOnMissingBean(name = "openAiChatModel")
    public QwenChatModel openAiChatModel(
            @Value("${langchain4j.community.dashscope.chat-model.base-url:https://dashscope.aliyuncs.com/compatible-mode/v1}") String baseUrl,
            @Value("${langchain4j.community.dashscope.chat-model.model-name:qwen-plus}") String modelName,
            @Value("${langchain4j.community.dashscope.chat-model.api-key:${langchain4j.community.dashscope.api-key:${DASHSCOPE_API_KEY:}}}") String apiKey) {

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("Missing API key for openAiChatModel alias: set DASHSCOPE_API_KEY or langchain4j.community.dashscope.chat-model.api-key");
        }

        return QwenChatModel.builder()
                .baseUrl(baseUrl)
                .apiKey(apiKey)
                .modelName(modelName)
                .build();
    }
}
