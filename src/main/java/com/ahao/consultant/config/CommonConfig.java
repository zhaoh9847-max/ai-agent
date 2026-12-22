package com.ahao.consultant.config;

import com.ahao.consultant.aiservice.ConsultantService;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommonConfig {
    @Autowired
    private OpenAiChatModel model;

/*    @Bean
    public ConsultantService consultantService(){
        ConsultantService build = AiServices.builder(ConsultantService.class)
                .chatModel(model)
                .build();
        return build;
    }*/

}
