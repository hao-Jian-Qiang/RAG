package com.bjfu.consultant.aiservice;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import jakarta.annotation.Resource;
import reactor.core.publisher.Flux;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "openAiChatModel",
        streamingChatModel = "openAiStreamingChatModel",  //流式聊天模型
//        chatMemory = "chatMemory",
        chatMemoryProvider = "chatMemoryProvider",  // 会话对象容器
        contentRetriever = "embeddingStoreContentRetriever"  //配置向量数据库检索对象
)
public interface ConsultantService {
//    public String chat(String message);

//    @SystemMessage(fromResource="system.txt")
    public Flux<String> chat(@MemoryId String memoryId, @UserMessage String message);
}
