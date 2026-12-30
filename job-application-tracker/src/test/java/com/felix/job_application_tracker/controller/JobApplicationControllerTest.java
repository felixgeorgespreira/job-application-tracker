package com.felix.job_application_tracker.controller;

import com.felix.job_application_tracker.model.ApplicationStatus;
import com.felix.job_application_tracker.model.JobApplication;
import com.felix.job_application_tracker.service.JobApplicationService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class JobApplicationControllerTest {

    @Mock
    private JobApplicationService jobApplicationService;

    @InjectMocks
    private JobApplicationController jobApplicationController;

    @Test
    void getApplicationByIdShouldReturnOkWhenFound() {
        JobApplication application = new JobApplication();
        application.setId(1L);
        application.setCompanyName("Amazon");
        application.setJobTitle("Software Development Engineer Intern");
        application.setStatus(ApplicationStatus.APPLIED);

        when(jobApplicationService.getApplicationById(1L)).thenReturn(application);

        ResponseEntity<JobApplication> response = jobApplicationController.getApplicationById(1L);

        assertEquals(200, response.getStatusCode().value());
        assertEquals("Amazon", response.getBody().getCompanyName());
    }

    @Test
    void getApplicationByIdShouldReturnNotFoundWhenMissing() {
        when(jobApplicationService.getApplicationById(99L)).thenReturn(null);

        ResponseEntity<JobApplication> response = jobApplicationController.getApplicationById(99L);

        assertEquals(404, response.getStatusCode().value());
    }
}