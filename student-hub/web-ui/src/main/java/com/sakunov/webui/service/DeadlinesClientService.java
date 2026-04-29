package com.sakunov.webui.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class DeadlinesClientService {

    private static final String DEADLINES_SERVICE_URL = "http://localhost:8082/api/deadlines";
    private final RestTemplate restTemplate;

    public DeadlinesClientService() {
        this.restTemplate = new RestTemplate();
    }

    public List<Map<String, Object>> getAllDeadlines() {
        return restTemplate.getForObject(DEADLINES_SERVICE_URL, List.class);
    }

    public Map<String, Object> createDeadline(String taskName, String dueDate) {
        Map<String, String> request = Map.of("taskName", taskName, "dueDate", dueDate);
        return restTemplate.postForObject(DEADLINES_SERVICE_URL, request, Map.class);
    }

    public void deleteDeadline(Long id) {
        restTemplate.delete(DEADLINES_SERVICE_URL + "/" + id);
    }
}
