package com.felix.job_application_tracker.controller;
import com.felix.job_application_tracker.model.JobApplication;
import com.felix.job_application_tracker.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.felix.job_application_tracker.model.ApplicationStatus;
import org.springframework.data.domain.Page;

import java.util.List;
@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {
    private final JobApplicationService jobApplicationService;

    public JobApplicationController(JobApplicationService jobApplicationService){
        this.jobApplicationService = jobApplicationService;
    }

    @GetMapping
    public Page<JobApplication> getAllApplications(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "id") String sortBy){
        return jobApplicationService.getAllApplications(page, size, sortBy);
    }

    @PostMapping
    public ResponseEntity<JobApplication> createApplication(@Valid @RequestBody JobApplication jobApplication){
        JobApplication createdApplication = jobApplicationService.createApplication(jobApplication);
        return ResponseEntity.status(201).body(createdApplication);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobApplication> getApplicationById (@PathVariable Long id){
         JobApplication foundApplication = jobApplicationService.getApplicationById(id);
         if(foundApplication == null){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok(foundApplication);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> updateApplication(@PathVariable Long id,@Valid @RequestBody JobApplication updatedApplication){
        JobApplication foundApplication = jobApplicationService.updateApplication(id, updatedApplication);

        if(foundApplication == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(foundApplication);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication (@PathVariable Long id){
        boolean deleted = jobApplicationService.deleteApplication(id);

        if(!deleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public List<JobApplication> getApplicationsByStatus(@PathVariable ApplicationStatus status){
        return jobApplicationService.getApplicationsByStatus(status);
    }

    @GetMapping("/search")
    public List<JobApplication> searchApplications(@RequestParam String keyword){
        return jobApplicationService.searchApplications(keyword);
    }
}
