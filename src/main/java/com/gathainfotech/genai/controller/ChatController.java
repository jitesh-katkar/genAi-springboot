package com.gathainfotech.genai.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.gathainfotech.genai.service.AIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ChatController {
	
	@Autowired
	private AIService aiService;
	
	@GetMapping("/prompt")
	public String getMethodName(@RequestParam(name = "topic") String topic) {
		return aiService.chat(topic);
	}
}
