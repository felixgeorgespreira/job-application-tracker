package com.felix.job_application_tracker.service;
import com.felix.job_application_tracker.model.JobApplication;
import com.felix.job_application_tracker.repository.JobApplicationRepository;
import com.felix.job_application_tracker.model.ApplicationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class JobApplicationService {
    private final JobApplicationRepository jobApplicationRepository;

    public JobApplicationService (JobApplicationRepository jobApplicationRepository ){
        this.jobApplicationRepository = jobApplicationRepository;
    }

    public Page<JobApplication> getAllApplications(int page, int size, String sortBy){
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return jobApplicationRepository.findAll(pageable);
    }

    public JobApplication createApplication (JobApplication jobApplication){
        return jobApplicationRepository.save(jobApplication);
    }

    public JobApplication getApplicationById (Long id){
        return jobApplicationRepository.findById(id).orElse(null);
    }

    public JobApplication updateApplication(Long id, JobApplication updatedApplication){
        JobApplication existingApplication = jobApplicationRepository.findById(id).orElse(null);

        if (existingApplication == null){
            return null;
        }
        existingApplication.setCompanyName(updatedApplication.getCompanyName());
        existingApplication.setJobTitle(updatedApplication.getJobTitle());
        existingApplication.setLocation(updatedApplication.getLocation());
        existingApplication.setJobUrl(updatedApplication.getJobUrl());
        existingApplication.setStatus(updatedApplication.getStatus());
        existingApplication.setDateApplied(updatedApplication.getDateApplied());
        existingApplication.setDeadline(updatedApplication.getDeadline());
        existingApplication.setNotes(updatedApplication.getNotes());

        return jobApplicationRepository.save(existingApplication);


    }

    public boolean deleteApplication (Long id){
        boolean exists = jobApplicationRepository.existsById(id);

        if(!exists){
            return false;

        }
        jobApplicationRepository.deleteById(id);
        return true;
    }

    public List<JobApplication> getApplicationsByStatus(ApplicationStatus status){
        return jobApplicationRepository.findByStatus(status);
    }

    // Uses one search keyword for both fields: companyName and jobTitle.
    // The repository method needs two parameters because it checks both fields with OR.
    public List<JobApplication> searchApplications (String keyword){
        return jobApplicationRepository.findByCompanyNameContainingIgnoreCaseOrJobTitleContainingIgnoreCase(keyword, keyword);
    }


}
