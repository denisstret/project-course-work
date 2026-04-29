package com.sakunov.deadlinesservice.controller;

import com.sakunov.deadlinesservice.dto.DeadlineDto;
import com.sakunov.deadlinesservice.service.DeadlineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/deadlines")
public class DeadlineController {

    private final DeadlineService deadlineService;

    public DeadlineController(DeadlineService deadlineService) {
        this.deadlineService = deadlineService;
    }

    @GetMapping
    public List<DeadlineDto> getAllDeadlines() {
        return deadlineService.getAllDeadlines();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeadlineDto> getDeadlineById(@PathVariable Long id) {
        DeadlineDto deadlineDto = deadlineService.getDeadlineById(id);
        if (deadlineDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deadlineDto);
    }

    @PostMapping
    public DeadlineDto createDeadline(@RequestBody Map<String, String> request) {
        String taskName = request.get("taskName");
        String dueDate = request.get("dueDate");
        return deadlineService.createDeadline(taskName, dueDate);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDeadline(@PathVariable Long id) {
        deadlineService.deleteDeadline(id);
        return ResponseEntity.ok().build();
    }
}
