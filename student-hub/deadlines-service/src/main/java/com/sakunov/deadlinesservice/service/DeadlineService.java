package com.sakunov.deadlinesservice.service;

import com.sakunov.deadlinesservice.dto.DeadlineDto;
import com.sakunov.deadlinesservice.model.Deadline;
import com.sakunov.deadlinesservice.repository.DeadlineRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeadlineService {

    private final DeadlineRepository deadlineRepository;

    public DeadlineService(DeadlineRepository deadlineRepository) {
        this.deadlineRepository = deadlineRepository;
    }

    public List<DeadlineDto> getAllDeadlines() {
        return deadlineRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public DeadlineDto getDeadlineById(Long id) {
        return deadlineRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    public DeadlineDto createDeadline(String taskName, String dueDate) {
        Deadline deadline = new Deadline(taskName, LocalDate.parse(dueDate));
        Deadline savedDeadline = deadlineRepository.save(deadline);
        return convertToDto(savedDeadline);
    }

    public void deleteDeadline(Long id) {
        deadlineRepository.deleteById(id);
    }

    private DeadlineDto convertToDto(Deadline deadline) {
        return new DeadlineDto(deadline.getId(), deadline.getTaskName(), deadline.getDueDate());
    }
}
