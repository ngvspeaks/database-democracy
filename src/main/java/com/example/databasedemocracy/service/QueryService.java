package com.example.databasedemocracy.service;

import com.example.databasedemocracy.assistant.SqlAssistant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class QueryService {

    private static final Logger log = LoggerFactory.getLogger(QueryService.class);

    private final SqlAssistant sqlAssistant;
    private final JdbcTemplate jdbcTemplate;

    public QueryService(SqlAssistant sqlAssistant, JdbcTemplate jdbcTemplate) {
        this.sqlAssistant = sqlAssistant;
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> execute(String question) {
        log.info("Generating SQL for question: {}", question);
        String sql = sqlAssistant.ask(question).trim();
        log.info("Generated SQL: {}", sql);

        // Basic cleanup of potential LLM markdown garbage
        sql = sql.replace("```sql", "").replace("```", "").trim();

        try {
            return jdbcTemplate.queryForList(sql);
        } catch (Exception e) {
            log.error("Failed to execute SQL: {}", sql, e);
            throw new RuntimeException("Error executing query: " + e.getMessage());
        }
    }
}
