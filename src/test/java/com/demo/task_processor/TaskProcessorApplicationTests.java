package com.demo.task_processor;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TaskProcessorApplicationTests {

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void testStartTask() {
		ResponseEntity<String> response = restTemplate.postForEntity(
				"/process?taskName=test&durationSeconds=1",
				null,
				String.class
		);
		assertTrue(response.getBody().contains("Task started with ID"));
	}

	@Test
	void testGetNonExistentTask() {
		ResponseEntity<String> response = restTemplate.getForEntity(
				"/result/non-existent",
				String.class
		);
		assertEquals("Task not found", response.getBody());
	}
}