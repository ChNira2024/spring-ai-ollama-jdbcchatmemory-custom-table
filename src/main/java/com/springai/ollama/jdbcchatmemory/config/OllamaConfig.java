package com.springai.ollama.jdbcchatmemory.config;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import com.springai.ollama.jdbcchatmemory.advisor.SafeGuardAdvisor;
import com.springai.ollama.jdbcchatmemory.advisor.TokenPrintAdvisor;

@Configuration 
public class OllamaConfig {

	private Logger logger = LoggerFactory.getLogger(OllamaConfig.class);
	
	// ✅ Custom Repository with Dialect
    @Bean
    public JdbcChatMemoryRepository jdbcChatMemoryRepository(DataSource dataSource) {
        return JdbcChatMemoryRepository.builder()
                .jdbcTemplate(new JdbcTemplate(dataSource))
                .dialect(new CustomPostgresDialect()) // 🔥 custom table here
                .build();
    }
	
	@Bean
    public ChatMemory chatMemory(JdbcChatMemoryRepository jdbcChatMemoryRepository) {
        return MessageWindowChatMemory.builder().chatMemoryRepository(jdbcChatMemoryRepository).maxMessages(10).build();
    }
	
	
	    @Bean
	    public ChatClient chatClient(ChatClient.Builder builder, ChatMemory chatMemory) {
	    	
	    	this. logger. info("ChatMemory Implementation class: " + chatMemory.getClass().getName());//org.springframework.ai.chat.memory.MessageWindowChatMemory( it store DEFAULT_MAX_MESSAGES = 20 it is in-memory)

	    	MessageChatMemoryAdvisor messageChatMemoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();//
	    	
	        return builder
	        		.defaultAdvisors(messageChatMemoryAdvisor,new TokenPrintAdvisor(),new SimpleLoggerAdvisor(), new SafeGuardAdvisor())
	                .defaultSystem("You are a helpful coding assistant.")
	                .defaultOptions(
	                        OllamaChatOptions.builder()
	                                .model("llama3.2:3b")
	                                .temperature(0.3)
	                                .build()
	                )
	                .build();
	    }
	}

//MessageWindowChatMemory → controls last N messages means how many number of mdg wants to store..here default is 20
//but we use ChatMemory where we customize only 10 max message store
