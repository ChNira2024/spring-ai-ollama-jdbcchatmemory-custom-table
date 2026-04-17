package com.springai.ollama.jdbcchatmemory.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springai.ollama.jdbcchatmemory.service.IJdbcChatMemoryService;

@RestController
@RequestMapping("/jdbcmemory")
public class JdbcChatMemoryCustomController {

    private final IJdbcChatMemoryService aiService;

    public JdbcChatMemoryCustomController(IJdbcChatMemoryService aiService) {
        this.aiService = aiService;
    }
    

    //session-based memory(JdbcChatMemoryCustom table using Postgresql database)
    @GetMapping("/custom/store-db")
    public String storeChatIntoInJdbcChatMemoryWithSession(@RequestParam(value="query") String query,
    		                                       @RequestHeader("userId") String userId) 
    {
    	System.out.println("query: "+query);
        return aiService.storeChatInJdbcChatMemoryWithSession(query, userId);
    }
    
    
}