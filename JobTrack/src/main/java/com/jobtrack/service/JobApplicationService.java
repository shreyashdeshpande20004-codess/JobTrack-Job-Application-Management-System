package com.jobtrack.service;

import com.jobtrack.entity.ApplicationStatus;
import com.jobtrack.entity.JobApplication;
import com.jobtrack.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class JobApplicationService {
    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<JobApplication> getAll(String search, ApplicationStatus status) {
        if (status != null) {
            return repository.findByStatus(status);
        }
        if (search != null && !search.isBlank()) {
            return repository.findByCompanyNameContainingIgnoreCaseOrJobTitleContainingIgnoreCase(
                    search.trim(), search.trim());
        }
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public JobApplication getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job application not found: " + id));
    }

    public JobApplication create(JobApplication application) {
        application.setId(null);
        if (application.getStatus() == null) {
            application.setStatus(ApplicationStatus.APPLIED);
        }
        if (application.getAppliedDate() == null) {
            application.setAppliedDate(LocalDate.now());
        }
        return repository.save(application);
    }

    public JobApplication update(Long id, JobApplication updated) {
        JobApplication existing = getById(id);
        existing.setCompanyName(updated.getCompanyName());
        existing.setJobTitle(updated.getJobTitle());
        existing.setLocation(updated.getLocation());
        existing.setJobType(updated.getJobType());
        existing.setContactEmail(updated.getContactEmail());
        existing.setSalary(updated.getSalary());
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus());
        }
        if (updated.getAppliedDate() != null) {
            existing.setAppliedDate(updated.getAppliedDate());
        }
        existing.setNotes(updated.getNotes());
        return repository.save(existing);
    }

    public void delete(Long id) {
        JobApplication existing = getById(id);
        repository.delete(existing);
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return repository.count();
    }

    @Transactional(readOnly = true)
    public long countByStatus(ApplicationStatus status) {
        return repository.countByStatus(status);
    }
}
