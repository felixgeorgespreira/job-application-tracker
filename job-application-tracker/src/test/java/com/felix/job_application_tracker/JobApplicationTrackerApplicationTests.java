package com.felix.job_application_tracker;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Disabled("Disabled because this context test requires a local PostgreSQL password environment variable.")
@SpringBootTest
class JobApplicationTrackerApplicationTests {

	@Test
	void contextLoads() {
	}
}