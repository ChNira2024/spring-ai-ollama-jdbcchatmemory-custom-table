package com.springai.ollama.jdbcchatmemory.service;

import java.nio.charset.StandardCharsets;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class JdbcChatMemoryServiceImpl implements IJdbcChatMemoryService{

    private final ChatClient chatClient;

    public JdbcChatMemoryServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    //Use @Value to inject file
    @Value("classpath:prompts/system-message.st")
    private Resource systemMessageResource;
    
    @Value("classpath:prompts/user-message.st")
    private Resource userMessage;

	
//-------------------------------------------------
    public String storeChatInJdbcChatMemoryWithSession(String query, String userId) {
        try {
            System.out.println("query is: " + query);

            String systemText = loadFile(systemMessageResource);
            System.out.println("systemText is: " + systemText);

            String response = this.chatClient.prompt()
                    .advisors(a -> a.param("chat_memory_conversation_id", userId))
                    .system(system -> system.text(systemText))
                    .user(user -> user.text(this.userMessage)
                            .param("concept", query))
                    .call()
                    .content();

            System.out.println("response: " + response);
            return response;

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 VERY IMPORTANT
            return "ERROR: " + e.getMessage();
        }
    }
    
	private String loadFile(Resource resource) {
	    try {
	        return new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
	    } catch (Exception e) {
	        throw new RuntimeException(e);
	    }
	}	
//-------------------------------------------------------------   
	
}