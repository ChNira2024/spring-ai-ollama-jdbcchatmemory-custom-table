package com.springai.ollama.jdbcchatmemory.config;

import org.springframework.ai.chat.memory.repository.jdbc.PostgresChatMemoryRepositoryDialect;

//public class CustomPostgresDialect extends PostgresChatMemoryRepositoryDialect {
//
//    @Override
//    public String getInsertMessageSql() {
//        return """
//            INSERT INTO my_chat_history (conversation_id, content, role, created_at)
//            VALUES (?, ?, ?, ?)
//        """;
//    }
//
//    @Override
//    public String getSelectMessagesSql() {
//        return """
//            SELECT id, conversation_id, content, role, created_at
//            FROM my_chat_history
//            WHERE conversation_id = ?
//            ORDER BY created_at ASC
//        """;
//    }
//
//    @Override
//    public String getDeleteMessagesSql() {
//        return """
//            DELETE FROM my_chat_history
//            WHERE conversation_id = ?
//        """;
//    }
//}

public class CustomPostgresDialect extends PostgresChatMemoryRepositoryDialect {

    @Override
    public String getInsertMessageSql() {
        return """
            INSERT INTO my_chat_history (conversation_id, content, role, created_at)
            VALUES (?, ?, ?, ?)
        """;
    }

    @Override
    public String getSelectMessagesSql() {
        return """
            SELECT id, conversation_id, role, content, created_at
            FROM my_chat_history
            WHERE conversation_id = ?
            ORDER BY created_at ASC
        """;
    }

    @Override
    public String getDeleteMessagesSql() {
        return """
            DELETE FROM my_chat_history
            WHERE conversation_id = ?
        """;
    }
}