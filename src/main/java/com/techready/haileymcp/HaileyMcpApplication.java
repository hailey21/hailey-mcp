package com.techready.haileymcp;

import com.techready.haileymcp.service.WeatherService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HaileyMcpApplication {

    public static void main(String[] args) {
        SpringApplication.run(HaileyMcpApplication.class, args);
    }



}
