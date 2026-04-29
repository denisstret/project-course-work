package com.sakunov.webui.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class NotesClientService {

    private static final String NOTES_SERVICE_URL = "http://localhost:8081/api/notes";
    private final RestTemplate restTemplate;

    public NotesClientService() {
        this.restTemplate = new RestTemplate();
    }

    public List<Map<String, Object>> getAllNotes() {
        return restTemplate.getForObject(NOTES_SERVICE_URL, List.class);
    }

    public Map<String, Object> createNote(String title, String content) {
        Map<String, String> request = Map.of("title", title, "content", content);
        return restTemplate.postForObject(NOTES_SERVICE_URL, request, Map.class);
    }

    public void deleteNote(Long id) {
        restTemplate.delete(NOTES_SERVICE_URL + "/" + id);
    }
}
