package com.jobtrack.controller;

import com.jobtrack.entity.ApplicationStatus;
import com.jobtrack.entity.JobApplication;
import com.jobtrack.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
public class JobApplicationController {
    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @GetMapping
    public List<JobApplication> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) ApplicationStatus status) {
        return service.getAll(search, status);
    }

    @GetMapping("/{id}")
    public JobApplication getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplication create(@Valid @RequestBody JobApplication application) {
        return service.create(application);
    }

    @PutMapping("/{id}")
    public JobApplication update(@PathVariable Long id,
                                 @Valid @RequestBody JobApplication application) {
        return service.update(id, application);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/dashboard")
    public Map<String, Long> dashboard() {
        return Map.of(
                "total", service.countAll(),
                "applied", service.countByStatus(ApplicationStatus.APPLIED),
                "shortlisted", service.countByStatus(ApplicationStatus.SHORTLISTED),
                "interview", service.countByStatus(ApplicationStatus.INTERVIEW),
                "selected", service.countByStatus(ApplicationStatus.SELECTED),
                "rejected", service.countByStatus(ApplicationStatus.REJECTED),
                "withdrawn", service.countByStatus(ApplicationStatus.WITHDRAWN)
        );
    }
}
