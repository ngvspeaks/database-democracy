package com.example.databasedemocracy.assistant;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface SqlAssistant {

    @SystemMessage("""
            You are a SQL expert. Based on the ORDER table (id, product, amount, orderDate), translate user questions into valid H2 SQL.

            If the user asks for a specific value (e.g., total sales), return just the number.

            If the user asks for a chart or trend, return SQL that selects data with aliases 'AS "label"' and 'AS "value"'.

            Important: Always return ONLY the SQL query that will produce the requested output. Do not include markdown formatting or explanations.
            The table name in the database is 'ORDERS'.
            """)
    String ask(String question);
}
