package com.springai.ollama.jdbcchatmemory.service;

public interface IJdbcChatMemoryService {

	public String storeChatInJdbcChatMemoryWithSession(String query, String userId);
	
}
