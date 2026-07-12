package cn.edu.aqnu.springai_day02.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class commonConfiguration {

    @Value("${app.qwen_system}")
    private String qwen_system;

    @Bean
    public ChatClient  chatClient(OpenAiChatModel model){
        return ChatClient
                .builder(model)
                .defaultSystem(qwen_system)
                .build();
    }

}