package com.techready.haileymcp.config;

import com.techready.haileymcp.service.NameService;
import com.techready.haileymcp.service.WeatherService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolConfig {

    @Bean
    public ToolCallbackProvider weatherTools(WeatherService weatherService) {
        return MethodToolCallbackProvider.builder().toolObjects(weatherService).build();
    }

    @Bean
    public ToolCallbackProvider greetTools(NameService nameService) {
        return MethodToolCallbackProvider.builder().toolObjects(nameService).build();
    }
}
