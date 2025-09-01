package com.demo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class OllamaAIController
{
	private final ChatClient chatClient;
	
	public OllamaAIController(ChatClient.Builder builder)
	{
		this.chatClient = builder.build();
	}
	
    @GetMapping("/ollama")
    public String chat(@RequestParam("query") String query)
    {
        return chatClient.prompt(query).call().content();
    }

}
