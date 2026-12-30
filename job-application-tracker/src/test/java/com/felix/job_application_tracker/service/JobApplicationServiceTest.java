package com.felix.job_application_tracker.service;

import java.util.List;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;
import java.util.Optional;
import com.felix.job_application_tracker.model.ApplicationStatus;
import com.felix.job_application_tracker.model.JobApplication;
import com.felix.job_application_tracker.repository.JobApplicationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class JobApplicationServiceTest {

    @Mock
    private JobApplicationRepository jobApplicationRepository;

    @InjectMocks
    private JobApplicationService jobApplicationService;

    @Test
    void createApplicationShouldReturnSavedApplication() {
        JobApplication application = new JobApplication();
        application.setCompanyName("Amazon");
        application.setJobTitle("Software Development Engineer Intern");
        application.setLocation("Seattle, WA");
        application.setJobUrl("https://www.amazon.jobs");
        application.setStatus(ApplicationStatus.APPLIED);
        application.setDateApplied(LocalDate.of(2026, 7, 15));
        application.setDeadline(LocalDate.of(2026, 8, 20));
        application.setNotes("Applied after tailoring resume.");

        when(jobApplicationRepository.save(application)).thenReturn(application);

        JobApplication savedApplication = jobApplicationService.createApplication(application);

        assertEquals("Amazon", savedApplication.getCompanyName());
        assertEquals("Software Development Engineer Intern", savedApplication.getJobTitle());
        assertEquals(ApplicationStatus.APPLIED, savedApplication.getStatus());
    }

    @Test
    void getApplicationByIdShouldReturnApplicationWhenFound() {
        JobApplication application = new JobApplication();
        application.setId(1L);
        application.setCompanyName("Amazon");
        application.setJobTitle("Software Development Engineer Intern");
        application.setStatus(ApplicationStatus.APPLIED);

        when(jobApplicationRepository.findById(1L)).thenReturn(Optional.of(application));

        JobApplication foundApplication = jobApplicationService.getApplicationById(1L);

        assertEquals(1L, foundApplication.getId());
        assertEquals("Amazon", foundApplication.getCompanyName());
        assertEquals(ApplicationStatus.APPLIED, foundApplication.getStatus());
    }

    @Test
    void getApplicationByIdShouldReturnNullWhenNotFound() {
        when(jobApplicationRepository.findById(99L)).thenReturn(Optional.empty());

        JobApplication foundApplication = jobApplicationService.getApplicationById(99L);

        assertNull(foundApplication);
    }

    @Test
    void deleteApplicationShouldReturnTrueWhenApplicationExists() {
        when(jobApplicationRepository.existsById(1L)).thenReturn(true);

        boolean deleted = jobApplicationService.deleteApplication(1L);

        assertTrue(deleted);
    }

    @Test
    void deleteApplicationShouldReturnFalseWhenApplicationDoesNotExist() {
        when(jobApplicationRepository.existsById(99L)).thenReturn(false);

        boolean deleted = jobApplicationService.deleteApplication(99L);

        assertFalse(deleted);
    }

    @Test
    void deleteApplicationShouldCallDeleteByIdWhenApplicationExists() {
        when(jobApplicationRepository.existsById(1L)).thenReturn(true);

        jobApplicationService.deleteApplication(1L);

        verify(jobApplicationRepository).deleteById(1L);
    }

    @Test
    void getApplicationsByStatusShouldReturnMatchingApplications() {
        JobApplication application = new JobApplication();
        application.setId(1L);
        application.setCompanyName("Amazon");
        application.setJobTitle("Software Development Engineer Intern");
        application.setStatus(ApplicationStatus.APPLIED);

        List<JobApplication> applications = List.of(application);

        when(jobApplicationRepository.findByStatus(ApplicationStatus.APPLIED)).thenReturn(applications);

        List<JobApplication> result = jobApplicationService.getApplicationsByStatus(ApplicationStatus.APPLIED);

        assertEquals(1, result.size());
        assertEquals("Amazon", result.get(0).getCompanyName());
        assertEquals(ApplicationStatus.APPLIED, result.get(0).getStatus());
    }
}