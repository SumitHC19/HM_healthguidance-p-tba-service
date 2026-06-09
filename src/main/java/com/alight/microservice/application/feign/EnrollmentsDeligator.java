package com.alight.microservice.application.feign;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.alight.asg.IntegrationException;

@Component
public class EnrollmentsDeligator {

	@Autowired
	private ApplicationContext appContext;

	@Value("${enrollment-p-tba.url:}")
	private String remoteUrl;

	@Value("${spring.profiles.active:}")
	private String profiles;

	private EnrollmentsClient getClient() {
		EnrollmentsClient service = null;
		boolean isLocalDev = false;

		if (StringUtils.contains(profiles, "localdev")) {
			isLocalDev = true;
		}

		if ((isLocalDev) && (StringUtils.isNotBlank(remoteUrl))) {
			service = appContext.getBean(EnrollmentsClientRemoteService.class);
		} else {
			service = appContext.getBean(EnrollmentsClientService.class);
		}
		return service;
	}

	public void getEnrollmentsClient(String operationName, String[] planId) throws IntegrationException {
		this.getClient().deleteCache(operationName, planId);
	}

}
