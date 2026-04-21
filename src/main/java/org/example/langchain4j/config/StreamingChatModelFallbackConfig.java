package org.example.langchain4j.config;

import dev.langchain4j.community.model.dashscope.QwenStreamingChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "app.fallback.streaming.enabled", havingValue = "true")
public class StreamingChatModelFallbackConfig {

    @Bean("qwenStreamingChatModel")
    @ConditionalOnMissingBean(name = "qwenStreamingChatModel")
    public QwenStreamingChatModel qwenStreamingChatModel(
            @Value("${langchain4j.community.dashscope.streaming-chat-model.base-url:https://dashscope.aliyuncs.com/compatible-mode/v1}") String baseUrl,
            @Value("${langchain4j.community.dashscope.streaming-chat-model.model-name:qwen-plus}") String modelName,
            @Value("${langchain4j.community.dashscope.streaming-chat-model.api-key:${langchain4j.community.dashscope.api-key:${DASHSCOPE_API_KEY:}}}") String apiKey) {

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("Missing DashScope API key: please set DASHSCOPE_API_KEY or langchain4j.community.dashscope.streaming-chat-model.api-key");
        }

        return QwenStreamingChatModel.builder()
                .baseUrl(baseUrl)
                .apiKey(apiKey)
                .modelName(modelName)
                .build();
    }
}
