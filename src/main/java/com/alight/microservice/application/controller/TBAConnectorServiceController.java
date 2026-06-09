package com.alight.microservice.application.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Pattern;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alight.asg.IntegrationException;
import com.alight.asg.helper.ServiceHelperContext;
import com.alight.asg.model.header.v1_0.RequestHeader;
import com.alight.microservice.application.feign.EnrollmentsDeligator;
import com.alight.microservice.application.util.HealthGuidanceUtil;
import com.alight.microservice.helper.healthcarecostGET.HealthGuidanceDataHelperGETHealthCareCost;
import com.alight.microservice.helper.healthcarecostsummaryGET.HealthCareCostSummaryGET;
import com.alight.microservice.helper.healthplandesigndata.HealthPlanDesignDataAPIHelper;
import com.alight.microservice.helper.healthplandesigndata.HealthPlanDesignDataGET;
import com.alight.microservice.helper.personanswersPOST.PersonAnswersDataHelperPOST;
import com.alight.microservice.helper.personquestionsGET.HealthGuidanceDataHelperGET;
import com.alight.upoint.model.Answers;
import com.alight.upoint.model.AnswersAnswers;
import com.alight.upoint.model.HealthCareCostSummary;
import com.alight.upoint.model.HealthPlanDesignDataResponse;
import com.alight.upoint.model.QuestionsAndAnswers;
import com.aonhewitt.logging.events.ErrorLogEvent;
import com.aonhewitt.logging.helpers.ErrorLogEventHelper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
public class TBAConnectorServiceController {

	@Autowired
	private ApplicationContext appContext;

	@Autowired
	private EnrollmentsDeligator enrollments;

	@GetMapping(value = "/healthGuidance/personQuestions", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<String> getPersonQuestions(HttpServletRequest httpRequest, HttpServletResponse httpResponse,
			@RequestParam(required = false) String planId,
			@RequestParam(required = false) String guidanceType,
			@RequestParam(required = true) String businessProcessReferenceId) {

		try {

			/*
			 * Create the ServiceHelperContext, passing in the httpRequest, httpResponse,
			 * the "resource" name, and appContext. We need the resource name in situations
			 * where we want to control TBA routing based on the resource. This could also
			 * be accomplished in most cases using the systemInstanceId, so the resource
			 * name is optional - you can send in null if you want and it will choose the
			 * default TBA routing for the consumer+client+systemInstanceId+testCfg.
			 */
			ServiceHelperContext service = new ServiceHelperContext(httpRequest, httpResponse, "personQuestions",
					appContext);

			/*
			 * Add the responseBody object to the context. This can be whatever object you
			 * want the helper to populate (ie - POJO, etc). In this case, I am using a BSON
			 * Document object.
			 */
			service.set(ServiceHelperContext.RESPONSE_BODY, new QuestionsAndAnswers());
			/*
			 * Create the ServiceHelper class, passing in the ServiceHelperContext. This
			 * will handle all provider-specific stuff, in this case managing the TBA
			 * connector code. In the case of TBA helpers, this class is responsible for
			 * managing 1:many subservice calls.
			 */
			HealthGuidanceDataHelperGET helper = new HealthGuidanceDataHelperGET(service);

			if (!businessProcessReferenceId.isEmpty() && businessProcessReferenceId.matches("\\d+"))
				service.set("referenceId", businessProcessReferenceId);
			else
				throw new IllegalArgumentException("Invalid businessProcessReferenceId ");

			if (!ObjectUtils.isEmpty(planId) && planId.matches("\\d+"))
				service.set("planId", planId);
			else
				throw new IllegalArgumentException("Invalid PlanId ");

			service.set("guidanceType", HealthGuidanceUtil.computeGuidanceType(guidanceType));

			/*
			 * Execute the helper
			 */

			return helper.executeService(String.class);

		} catch (IllegalArgumentException iex) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(), iex.getMessage(), httpRequest.getPathInfo(),
					iex, ErrorLogEvent.ERROR_SEVERITY);
			return new ResponseEntity<String>(iex.getMessage(), HttpStatus.BAD_REQUEST);
		} catch (IntegrationException e) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(),
					"Integration exception getting data for health guidance: "
							+ httpRequest.getHeader("alightRequestHeader"),
					httpRequest.getPathInfo(), e, ErrorLogEvent.ERROR_SEVERITY);
			return new ResponseEntity<String>(e.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@PostMapping(value = "/healthGuidance/personAnswers", consumes = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<String> postPersonAnswers(HttpServletRequest httpRequest, HttpServletResponse httpResponse,
			@RequestBody Answers healthAnswers) {
		String errorString = null;
		ResponseEntity<String> responseEntity = null;
		String operationName = "availableOptions";
		try {
			 // Define a maximum limit for iterations to prevent DoS
			
            final int MAX_ITERATIONS = 40;

            // Validate the size of the input list before processing
            if (healthAnswers.getAnswers().size() > MAX_ITERATIONS) {
                throw new IllegalArgumentException("Input size exceeds the allowed limit.");
			}
			errorString = this.validatePersonAnswersInputs(healthAnswers);
			if (!ObjectUtils.isEmpty(errorString)) {
				return new ResponseEntity<String>(errorString, HttpStatus.BAD_REQUEST);
			}
			/*
			 * Create the ServiceHelperContext, passing in the httpRequest, httpResponse,
			 * the "resource" name, and appContext. We need the resource name in situations
			 * where we want to control TBA routing based on the resource. This could also
			 * be accomplished in most cases using the systemInstanceId, so the resource
			 * name is optional - you can send in null if you want and it will choose the
			 * default TBA routing for the consumer+client+systemInstanceId+testCfg.
			 */
			ServiceHelperContext service = new ServiceHelperContext(httpRequest, httpResponse, "personAnswers",
					appContext);

			/*
			 * Add the responseBody object to the context. This can be whatever object you
			 * want the helper to populate (ie - POJO, etc). In this case, I am using a BSON
			 * Document object.
			 */
			service.set(ServiceHelperContext.RESPONSE_BODY, new ArrayList<Answers>());
			service.set("healthAnswers", healthAnswers);
			/*
			 * Create the ServiceHelper class, passing in the ServiceHelperContext. This
			 * will handle all provider-specific stuff, in this case managing the TBA
			 * connector code. In the case of TBA helpers, this class is responsible for
			 * managing 1:many subservice calls.
			 */
			PersonAnswersDataHelperPOST helper = new PersonAnswersDataHelperPOST(service);

			/*
			 * Execute the helper
			 */

			responseEntity = helper.executeService(String.class);

			Answers answers = helper.getClientAndPlanId();
			ArrayList<String> planIds = new ArrayList<String>();
			String[] planIdArray = new String[answers.getAnswers().size()];
			RequestHeader alightReqHeader = (RequestHeader) service.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER);

			if (!ObjectUtils.isEmpty(alightReqHeader)) {
				for (AnswersAnswers answersAnswers : answers.getAnswers()) {
					planIds.add(answersAnswers.getPlanId());
				}
				enrollments.getEnrollmentsClient(operationName, planIds.toArray(planIdArray));
			}
			return responseEntity;

		} catch (IntegrationException e) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(),
					"Integration exception getting data for person health guidance: "
							+ httpRequest.getHeader("alightRequestHeader"),
					httpRequest.getPathInfo(), e, ErrorLogEvent.ERROR_SEVERITY);
			return new ResponseEntity<String>(e.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		} catch (Exception e) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(),
					"Exception while deleting avaialbleOption cache data", "buildResponse()", e, null);
			return new ResponseEntity<String>(e.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	private String validatePersonAnswersInputs(Answers answers) {
		Pattern pattern = Pattern.compile("\\d+");
		AnswersAnswers ans = null;

		if (!ObjectUtils.allNotNull(answers) || answers.getAnswers().isEmpty())
			return "Answers should not be empty";

		for (int i = 0; i < answers.getAnswers().size(); i++) {
			if ((ObjectUtils.isEmpty(answers.getAnswers().get(i).getPlanId()))) {
				return "Plan Id is mandatory";
			} else if (!pattern.matcher(answers.getAnswers().get(i).getPlanId()).matches()) {
				return "Plan Id should be integer";
			}

			if (ObjectUtils.isEmpty(answers.getAnswers().get(i).getQuestions())) {
				return "Question array is missing";
			}

			else {
				ans = answers.getAnswers().get(i);

				for (int j = 0; j < ans.getQuestions().size(); j++) {
					if ((ObjectUtils.isEmpty((ans.getQuestions().get(j).getAnswersValue())))
							|| (ObjectUtils.isEmpty((ans.getQuestions().get(j).getPersonInternalId())))
							|| (ObjectUtils.isEmpty((ans.getQuestions().get(j).getQuestionsId())))
							|| !(pattern.matcher(ans.getQuestions().get(j).getAnswersValue().toString()).matches())
							|| !pattern.matcher(ans.getQuestions().get(j).getPersonInternalId()).matches()
							|| !pattern.matcher(ans.getQuestions().get(j).getQuestionsId()).matches()) {
						return "Invalid Fields in Question array";
					}
					if (ans.getQuestions().get(j).getAnswersValue().toString().length() > 3) {
						return "Answer value should be an Integer and it should not exceed 3 digits";
					}

				}

			}
		}
		return null;
	}

	@GetMapping(value = "/healthGuidance/computeHealthcareCosts", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<String> computeHealthcareCosts(HttpServletRequest httpRequest,
			HttpServletResponse httpResponse, @RequestParam(required = false) String planId,
			@RequestParam(required = false) String guidanceType,
			@RequestParam(required = true) String businessProcessReferenceId) {
		try {
			/*
			 * Create the ServiceHelperContext, passing in the httpRequest, httpResponse,
			 * the "resource" name, and appContext. We need the resource name in situations
			 * where we want to control TBA routing based on the resource. This could also
			 * be accomplished in most cases using the systemInstanceId, so the resource
			 * name is optional - you can send in null if you want and it will choose the
			 * default TBA routing for the consumer+client+systemInstanceId+testCfg.
			 */
			ServiceHelperContext service = new ServiceHelperContext(httpRequest, httpResponse, "healthcareCosts",
					appContext);

			/*
			 * Add the responseBody object to the context. This can be whatever object you
			 * want the helper to populate (ie - POJO, etc). In this case, I am using a BSON
			 * Document object.
			 */
			service.set(ServiceHelperContext.RESPONSE_BODY, new QuestionsAndAnswers());
			/*
			 * Create the ServiceHelper class, passing in the ServiceHelperContext. This
			 * will handle all provider-specific stuff, in this case managing the TBA
			 * connector code. In the case of TBA helpers, this class is responsible for
			 * managing 1:many subservice calls.
			 */
			HealthGuidanceDataHelperGETHealthCareCost helper = new HealthGuidanceDataHelperGETHealthCareCost(service);

			if (!businessProcessReferenceId.isEmpty() && businessProcessReferenceId.matches("\\d+")) {
				if (!ObjectUtils.isEmpty(planId) && planId.matches("\\d+")) {
					service.set("planId", planId);
					// service.set("referenceId", businessProcessReferenceId);
				}
			} else
				throw new IllegalArgumentException("Invalid businessProcessReferenceId ");

			service.set("guidanceType", HealthGuidanceUtil.computeGuidanceType(guidanceType));

			/*
			 * Execute the helper
			 */

			return helper.executeService(String.class);

		} catch (IllegalArgumentException iex) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(), iex.getMessage(), httpRequest.getPathInfo(),
					iex, ErrorLogEvent.ERROR_SEVERITY);
			return new ResponseEntity<String>(iex.getMessage(), HttpStatus.BAD_REQUEST);
		} catch (IntegrationException e) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(),
					"Integration exception getting data for health guidance: "
							+ httpRequest.getHeader("alightRequestHeader"),
					httpRequest.getPathInfo(), e, ErrorLogEvent.ERROR_SEVERITY);
			return new ResponseEntity<String>(e.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping(value = "/healthCareCostSummary", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<String> getHealthCareCostSummary(HttpServletRequest httpRequest, HttpServletResponse httpResponse,
			@RequestParam(required = false, defaultValue = "1800-01-01") @DateTimeFormat(pattern = "yyyy-MM-dd") Date effectiveDate) {

		try {

			/*
			 * Create the ServiceHelperContext, passing in the httpRequest, httpResponse,
			 * the "resource" name, and appContext. We need the resource name in situations
			 * where we want to control TBA routing based on the resource. This could also
			 * be accomplished in most cases using the systemInstanceId, so the resource
			 * name is optional - you can send in null if you want and it will choose the
			 * default TBA routing for the consumer+client+systemInstanceId+testCfg.
			 */
			ServiceHelperContext service = new ServiceHelperContext(httpRequest, httpResponse, "HealthCareCostSummary",
					appContext);

			/*
			 * Add the responseBody object to the context. This can be whatever object you
			 * want the helper to populate (ie - POJO, etc). In this case, I am using a BSON
			 * Document object.
			 */
			service.set(ServiceHelperContext.RESPONSE_BODY, new HealthCareCostSummary());
			/*
			 * Create the ServiceHelper class, passing in the ServiceHelperContext. This
			 * will handle all provider-specific stuff, in this case managing the TBA
			 * connector code. In the case of TBA helpers, this class is responsible for
			 * managing 1:many subservice calls.
			 */
			HealthCareCostSummaryGET helper = new HealthCareCostSummaryGET(service);		
			service.set("effectiveDate", effectiveDate);
			/*
			 * Execute the helper
			 */
			return helper.executeService(String.class);

		} catch (IllegalArgumentException iex) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(), iex.getMessage(), httpRequest.getPathInfo(),
					iex, ErrorLogEvent.ERROR_SEVERITY);
			return new ResponseEntity<String>(iex.getMessage(), HttpStatus.BAD_REQUEST);
		} catch (IntegrationException e) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(),
					"Integration exception getting data for health guidance: "
							+ httpRequest.getHeader("alightRequestHeader"),
					httpRequest.getPathInfo(), e, ErrorLogEvent.ERROR_SEVERITY);
			return new ResponseEntity<String>(e.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}
	@GetMapping(value = "/healthPlanDesignData", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<String> getHealthPlanDesignData(HttpServletRequest httpRequest,
			HttpServletResponse httpResponse) {
		try {

			/*
			 * Create the ServiceHelperContext, passing in the httpRequest, httpResponse,
			 * the "resource" name, and appContext. We need the resource name in situations
			 * where we want to control TBA routing based on the resource. This could also
			 * be accomplished in most cases using the systemInstanceId, so the resource
			 * name is optional - you can send in null if you want and it will choose the
			 * default TBA routing for the consumer+client+systemInstanceId+testCfg.
			 */
			ServiceHelperContext service = new ServiceHelperContext(httpRequest, httpResponse, "healthPlanDesignData",
					appContext);

			/*
			 * Add the responseBody object to the context. This can be whatever object you
			 * want the helper to populate (ie - POJO, etc). In this case, I am using a BSON
			 * Document object.
			 */
			service.set(ServiceHelperContext.RESPONSE_BODY, new HealthPlanDesignDataResponse());
			/*
			 * Create the ServiceHelper class, passing in the ServiceHelperContext. This
			 * will handle all provider-specific stuff, in this case managing the TBA
			 * connector code. In the case of TBA helpers, this class is responsible for
			 * managing 1:many subservice calls.
			 */
			HealthPlanDesignDataGET helper = new HealthPlanDesignDataGET(service);		
			/*
			 * Execute the helper
			 */
			
			return helper.executeService(String.class);

		} catch (IllegalArgumentException iex) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(), iex.getMessage(), httpRequest.getPathInfo(),
					iex, ErrorLogEvent.ERROR_SEVERITY);
			return new ResponseEntity<String>(iex.getMessage(), HttpStatus.BAD_REQUEST);
		} catch (IntegrationException e) {
			ErrorLogEventHelper.logErrorEvent(this.getClass().getName(),
					"Integration exception getting data for health plan design data: "
							+ httpRequest.getHeader("alightRequestHeader"),
					httpRequest.getPathInfo(), e, ErrorLogEvent.ERROR_SEVERITY);
			return new ResponseEntity<String>(e.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
