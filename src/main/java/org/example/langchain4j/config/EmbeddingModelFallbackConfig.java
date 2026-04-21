package org.example.langchain4j.config;

import dev.langchain4j.community.model.dashscope.QwenEmbeddingModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15q.BgeSmallEnV15QuantizedEmbeddingModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "app.fallback.embedding.enabled", havingValue = "true")
public class EmbeddingModelFallbackConfig {

    /**
     * 兜底 EmbeddingModel：
     * 1) 优先使用 DashScope（与现有配置保持一致）
     * 2) 若未提供 key，再回退本地 ONNX 模型，避免应用启动失败
     */
    @Bean
    @ConditionalOnMissingBean(EmbeddingModel.class)
    public EmbeddingModel fallbackEmbeddingModel(
            @Value("${langchain4j.community.dashscope.embedding-model.base-url:https://dashscope.aliyuncs.com/compatible-mode/v1}") String baseUrl,
            @Value("${langchain4j.community.dashscope.embedding-model.model-name:text-embedding-v3}") String modelName,
            @Value("${langchain4j.community.dashscope.embedding-model.api-key:${DASHSCOPE_API_KEY:}}") String apiKey) {

        if (apiKey != null && !apiKey.isBlank()) {
            return QwenEmbeddingModel.builder()
                    .baseUrl(baseUrl)
                    .apiKey(apiKey)
                    .modelName(modelName)
                    .build();
        }

        return new BgeSmallEnV15QuantizedEmbeddingModel();
    }
}
