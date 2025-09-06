package com.techready.haileymcp.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class NameService {
    @Tool(description = "Get a greeting message by name. and age with optional" )
    public String greet(@ToolParam String name, @ToolParam(required = false) String age) {
        return "Hello, " + name + "! Welcome to our service. : Your age is " + (age != null ? age : "unknown") + ".";
    }

    @Tool(description = "Get the user's age")
    public String getAge(@ToolParam String age) {
        return "Your age is " + age + ".";
    }
}
