package com.alight.microservice.application.feign;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;

public interface EnrollmentsClient {

	@DeleteMapping("/personEnrollments/deleteCache")
	public void deleteCache(@RequestParam String operationName,@RequestParam String[] planId);
}
