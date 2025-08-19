package com.gathainfotech.genai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AIService {
	@Value("spring.ai.openai.api-key")
	private String apiKey;
	
	private final ChatClient chatClient;

	public AIService( ChatClient.Builder chatClient) {
		this.chatClient = chatClient.build();
	}
	
	// integrate with chat Interface
	public String chat(String promptMsg) {
		return chatClient.prompt().user(promptMsg).call().content();
	}
	

}
