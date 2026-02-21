package com.example.databasedemocracy.controller;

import com.example.databasedemocracy.service.QueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class QueryController {

    private final QueryService queryService;

    public QueryController(QueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping("/api/query")
    public Object query(@RequestParam String question) {
        return handleDynamicResult(queryService.execute(question));
    }

    @GetMapping("/query")
    public Object queryWithPrompt(@RequestParam String prompt) {
        return handleDynamicResult(queryService.execute(prompt));
    }

    private Object handleDynamicResult(List<Map<String, Object>> result) {
        // If the list has only one row and one column, return the value as a String
        if (result.size() == 1 && result.get(0).size() == 1) {
            Object value = result.get(0).values().iterator().next();
            return value != null ? value.toString() : "0";
        }

        // If the list has multiple rows (or columns), return the entire list as a
        // ResponseEntity
        return ResponseEntity.ok(result);
    }
}
