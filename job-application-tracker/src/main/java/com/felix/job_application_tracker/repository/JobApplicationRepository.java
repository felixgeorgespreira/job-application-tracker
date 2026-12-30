package com.felix.job_application_tracker.repository;

import com.felix.job_application_tracker.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import com.felix.job_application_tracker.model.ApplicationStatus;
import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByStatus(ApplicationStatus status);

    List<JobApplication> findByCompanyNameContainingIgnoreCaseOrJobTitleContainingIgnoreCase(String companyNameKeyword, String jobTitleKeyword);



}
