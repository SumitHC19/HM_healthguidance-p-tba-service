package com.alight.microservice.application.controller;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathMatching;
import static org.hamcrest.CoreMatchers.containsString;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.alight.asg.IntegrationException;
import com.alight.cloud.data.store.util.DockerSecretsUtil;
import com.alight.hwsip.config.model.ConsumerConfiguration;
import com.alight.hwsip.config.model.TbaProviderRoutingConfiguration;
import com.alight.prvd.helper.TBAServiceCallStub;
import com.alight.upoint.model.Answers;
import com.alight.upoint.model.AnswersAnswers;
import com.alight.upoint.model.AnswersQuestions;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import com.github.tomakehurst.wiremock.junit5.WireMockTest;

@SpringBootTest
@EnableAutoConfiguration(exclude={MongoAutoConfiguration.class, MongoDataAutoConfiguration.class, DataSourceAutoConfiguration.class})
@AutoConfigureMockMvc
@AutoConfigureWireMock(port = 8089)
@TestPropertySource(properties = { "spring.cloud.bus.enabled=false", "spring.cloud.discovery.enabled=false",
		"spring.cloud.consul.enabled=false", "spring.cloud.consul.config.enabled=false", "tba.racf.id=testRacfId",
		"tba.racf.password=testPassword", "spring.profiles.active=localdev",
		"consumerconfiguration-v2.url=localhost:8089", "enrollment-p-tba.url:localhost:8089" })

@WireMockTest
public class TBAConnectorServiceControllerExceptionTestsUpgrade {
	// Note: This header and session token have bad JSON to test out Integration
	// Exception
	private String incorrectReqHeader = "{\"clientId\",\"subjectId\":\"823530030\",\"subjectType\":\"PlatformExternalId\"}";
	private String incorrectSessionToken = "{\"sessionId\":, \"brokerUserId\":\"Portal\" , \"testCfg\" :\"D$BB\"}";
		
	private String sessToken = "{\"sessionId\":\"JUnitTest\", \"brokerUserId\":\"Portal\" , \"testCfg\" :\"D$BB\"}";
	private String requestheader = "{\"clientId\":\"19941\",\"subjectId\":\"823530030\",\"subjectType\":\"PlatformExternalId\"}";
	
	private static ObjectMapper OBJECT_MAPPER = 
			new ObjectMapper().setTimeZone(TimeZone.getDefault())
								.registerModule(new JavaTimeModule())
								.setSerializationInclusion(Include.NON_NULL)
								.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
								.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
	
	private Answers postJson;
	private Answers expJson;
	private Answers postExpJsonPlanId;
	private Answers postExpJsonQuesYr;
	private Answers postExpJsonAnsArr;
	private Answers postExpJsonQuesArr;
	private Answers ansValExpJson;
	private Answers planIdIntExpJson;
	private Answers quesArrEmpExpJson;

	@Autowired
	MockMvc mockMvc;
	
//	@RegisterExtension
//	public WireMockExtension wireMockRule = WireMockExtension.newInstance().options(WireMockConfiguration.options().port(8089)).build();
	
	private static MockedStatic<DockerSecretsUtil> mockedDockerSecretsUtil;
	
	@BeforeEach
	public void beforeeach() {
		setUpPost();
		setUpAnsValPost();
		setUpQuesArrEmpPost();
		setUpPlanIdIntPost();
		setUpExceptionPostInvalidPlanId();
		setUpExceptionPostInvalidParm();
		setUpExceptionPostAnsArr();
		setUpArrExceptionPostQuesArr();
		setUpHealthGuidanceIntegrationExceptionPost();
	}
	
	//@BeforeEach
	public void setUpPost(){
		JacksonTester.initFields(this, OBJECT_MAPPER);
		
		postJson = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem = new AnswersAnswers();
		ansElem.setBusinessProcessReferenceId("123456789");
		ansElem.setPlanId("3500");
		ansElem.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions = new ArrayList<AnswersQuestions>();
		AnswersQuestions  quesElem = new AnswersQuestions();
		quesElem.setAnswersValue("2");
		quesElem.setEstimateType("participantAnswers");
		quesElem.setPersonInternalId("123456789");
		quesElem.setQuestionsId("2");
		questions.add(quesElem);
		ansElem.setQuestions(questions);
		answers.add(ansElem);
		postJson.setAnswers(answers);		
	}
	
	//@BeforeEach
	public void setUpAnsValPost(){
		JacksonTester.initFields(this, OBJECT_MAPPER);
		
		ansValExpJson = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem = new AnswersAnswers();
		ansElem.setBusinessProcessReferenceId("123456789");
		ansElem.setPlanId("3500");
		ansElem.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions = new ArrayList<AnswersQuestions>();
		AnswersQuestions  quesElem = new AnswersQuestions();
		quesElem.setAnswersValue("23456");
		quesElem.setEstimateType("participantAnswers");
		quesElem.setPersonInternalId("123456789");
		quesElem.setQuestionsId("2");
		questions.add(quesElem);
		ansElem.setQuestions(questions);
		answers.add(ansElem);
		ansValExpJson.setAnswers(answers);		
	}
	
	//@BeforeEach
	public void setUpQuesArrEmpPost(){
		JacksonTester.initFields(this, OBJECT_MAPPER);
		
		quesArrEmpExpJson = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem = new AnswersAnswers();
		ansElem.setBusinessProcessReferenceId("123456789");
		ansElem.setPlanId("3500");
		ansElem.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions = new ArrayList<AnswersQuestions>();
		ansElem.setQuestions(questions);
		answers.add(ansElem);
		quesArrEmpExpJson.setAnswers(answers);		
	}
	
	//@BeforeEach
	public void setUpPlanIdIntPost(){
		JacksonTester.initFields(this, OBJECT_MAPPER);
		
		planIdIntExpJson = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem = new AnswersAnswers();
		ansElem.setBusinessProcessReferenceId("123456789");
		ansElem.setPlanId("35ab");
		ansElem.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions = new ArrayList<AnswersQuestions>();
		AnswersQuestions  quesElem = new AnswersQuestions();
		quesElem.setAnswersValue("23456");
		quesElem.setEstimateType("participantAnswers");
		quesElem.setPersonInternalId("123456789");
		quesElem.setQuestionsId("2");
		questions.add(quesElem);
		ansElem.setQuestions(questions);
		answers.add(ansElem);
		planIdIntExpJson.setAnswers(answers);		
	}
	
	//@BeforeEach
	public void setUpExceptionPostInvalidPlanId(){
		JacksonTester.initFields(this, OBJECT_MAPPER);
		
		postExpJsonPlanId = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem = new AnswersAnswers();
		ansElem.setBusinessProcessReferenceId(null);
		ansElem.setPlanId(null);
		ansElem.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions = new ArrayList<AnswersQuestions>();
		AnswersQuestions  quesElem = new AnswersQuestions();
		quesElem.setAnswersValue("123");
		quesElem.setEstimateType("participantAnswers");
		quesElem.setPersonInternalId("123456789");
		quesElem.setQuestionsId("2");
		questions.add(quesElem);
		ansElem.setQuestions(questions);
		answers.add(ansElem);
		postExpJsonPlanId.setAnswers(answers);
		
	}
	
	//@BeforeEach
	public void setUpExceptionPostInvalidParm(){
		JacksonTester.initFields(this, OBJECT_MAPPER);
		
		postExpJsonQuesYr = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem = new AnswersAnswers();
		ansElem.setBusinessProcessReferenceId("123456789");
		ansElem.setPlanId("3500");
		ansElem.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions = new ArrayList<AnswersQuestions>();
		AnswersQuestions  quesElem = new AnswersQuestions();
		quesElem.setAnswersValue(null);
		quesElem.setEstimateType("participantAnswers");
		quesElem.setPersonInternalId(null);
		quesElem.setQuestionsId(null);
		questions.add(quesElem);
		ansElem.setQuestions(questions);
		answers.add(ansElem);
		postExpJsonQuesYr.setAnswers(answers);
		
		
	}

	//@BeforeEach
	public void setUpExceptionPostAnsArr(){
		JacksonTester.initFields(this, OBJECT_MAPPER);
		
		postExpJsonAnsArr = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		postExpJsonAnsArr.setAnswers(answers);
		
	}
	
	//@BeforeEach
	public void setUpArrExceptionPostQuesArr(){
		JacksonTester.initFields(this, OBJECT_MAPPER);
		
		postExpJsonQuesArr = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem = new AnswersAnswers();
		ansElem.setBusinessProcessReferenceId("123456789");
		ansElem.setPlanId("3500");
		ansElem.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions = new ArrayList<AnswersQuestions>();
		AnswersQuestions  quesElem = new AnswersQuestions();
		quesElem.setAnswersValue(null);
		quesElem.setEstimateType("participantAnswers");
		quesElem.setPersonInternalId(null);
		quesElem.setQuestionsId(null);
		questions.add(quesElem);
		ansElem.setQuestions(questions);
		answers.add(ansElem);
		postExpJsonQuesArr.setAnswers(answers);
		
	}
	
	//@BeforeEach
	public void setUpHealthGuidanceIntegrationExceptionPost(){
		JacksonTester.initFields(this, OBJECT_MAPPER);
		
		expJson = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem = new AnswersAnswers();
		ansElem.setBusinessProcessReferenceId("123456789");
		ansElem.setPlanId("1234");
		ansElem.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions = new ArrayList<AnswersQuestions>();
		AnswersQuestions  quesElem = new AnswersQuestions();		
		quesElem.setAnswersValue("123");
		quesElem.setEstimateType("participantAnswers");
		quesElem.setPersonInternalId("123456789");
		quesElem.setQuestionsId("2");
		questions.add(quesElem);
		ansElem.setQuestions(questions);
		answers.add(ansElem);
		expJson.setAnswers(answers);
		
	}
	
	private static void mockAlightComponents() {
		Map<String, String> secrets = new HashMap<String, String>();
		secrets.put("zos.truststore.password", "password");
		secrets.put("tba.racf.id", "id");
		secrets.put("tba.racf.password", "password");
		mockedDockerSecretsUtil = Mockito.mockStatic(DockerSecretsUtil.class);
		mockedDockerSecretsUtil.when(DockerSecretsUtil::load).thenReturn(secrets);
	}
	
	private void loadWireMock() throws IntegrationException, JsonProcessingException {

		// /consumers/Portal/consumerDefinition
		ConsumerConfiguration configurationResponse = (ConsumerConfiguration) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/mock/configResponse.json", ConsumerConfiguration.class);
		stubFor(get(urlPathMatching("/consumers/Portal/consumerDefinition"))
				.willReturn(aResponse().withStatus(200).withHeader("Content-Type", "application/json")
						.withBody(OBJECT_MAPPER.writeValueAsString(configurationResponse))));

		// /consumers/Portal/tbaProvider
		TbaProviderRoutingConfiguration routingRespo = (TbaProviderRoutingConfiguration) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/mock/tbaProviderRoutingConfiguration.json",
						TbaProviderRoutingConfiguration.class);
		stubFor(get(urlPathMatching("/consumers/Portal/tbaProvider*"))
				.willReturn(aResponse().withStatus(200).withHeader("Content-Type", "application/json")
						.withBody(OBJECT_MAPPER.writeValueAsString(routingRespo))));

	}

	@BeforeAll
	public static void setupBeforeClass() throws Exception{
		mockAlightComponents();
	}
	
	@AfterAll
	public static void closeAfterClass() {
		mockedDockerSecretsUtil.close();
	}
	
	@Test
	public void testPersonQuestionsIntegrationExceptionGET() throws Exception {
		
		loadWireMock();

		this.mockMvc
		.perform(MockMvcRequestBuilders.get("/healthGuidance/personQuestions?planId=1000&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=123456789")
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is5xxServerError()).andReturn();
	}
	
	/**
	 * Pass the incorrect business reference id in the method testComputeHealthcareCostsExceptionGET() to test negative scenario
	 * @throws Exception
	 */
	@Test
	public void testComputeHealthcareCostsExceptionGET() throws Exception {
		
		loadWireMock();

		this.mockMvc
		.perform(MockMvcRequestBuilders.get("/healthGuidance/computeHealthcareCosts?planId=1000&businessProcessReferenceId=1a23456789")
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is5xxServerError()).andReturn();
	} 
	
	/**
	 * Pass the incorrect session token and incorrect request header in the method testComputeHealthcareCostsExceptionGET() to test negative scenario
	 * @throws Exception
	 */
	@Test
	public void testComputeHealthcareCostSumnmaryExceptionGET() throws Exception {
		
		loadWireMock();

		this.mockMvc
		.perform(MockMvcRequestBuilders.get("/healthCareCostSummary?effectiveDate=1800-01-01")
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is5xxServerError()).andReturn();
	} 
	
	
	
	/**
	 * Pass the incorrect business reference id in the method testPersonQuestionsExceptionGET() to test negative scenario
	 * @throws Exception
	 */
	@Test
	public void testPersonQuestionsExceptionGET() throws Exception {
		
		loadWireMock();
		
		this.mockMvc
			.perform(MockMvcRequestBuilders.get("/healthGuidance/personQuestions?planId=3500&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=a23456789")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", this.requestheader)
					.header("alightPersonSessionToken", this.sessToken))
			.andExpect(status().is4xxClientError()).andReturn();
	}
	
	/**
	 * Pass the incorrect effectiveDate in the method testHealthCareCostSummaryExceptionGET() to test negative scenario
	 * @throws Exception
	 */
	@Test
	public void testHealthCareCostSummaryExceptionGET() throws Exception {
		
		loadWireMock();
		
		this.mockMvc
			.perform(MockMvcRequestBuilders.get("/healthCareCostSummary?effectiveDate=2100-01-00")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", this.requestheader)
					.header("alightPersonSessionToken", this.sessToken))
			.andExpect(status().is4xxClientError()).andReturn();
	}
	
	/**
	 * Pass the incorrect plaaaan id in the method testPersonQuestionsPlanIdExceptionGET() to test negative scenario
	 * @throws Exception
	 */
	@Test
	public void testPersonQuestionsPlanIdExceptionGET() throws Exception {
		
		loadWireMock();
		
		this.mockMvc
			.perform(MockMvcRequestBuilders.get("/healthGuidance/personQuestions?planId=a3500&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=123456789")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", this.requestheader)
					.header("alightPersonSessionToken", this.sessToken))
			.andExpect(status().is4xxClientError()).andReturn();
	}
	
	/**
	 * Pass the incorrect guidancceType in the method testPersonQuestionsGuidanceTypeExceptionGET() to test negative scenario
	 * @throws Exception
	 */
	@Test
	public void testPersonQuestionsGuidanceTypeExceptionGET() throws Exception {
		
		loadWireMock();
		
		this.mockMvc
			.perform(MockMvcRequestBuilders.get("/healthGuidance/personQuestions?planId=3500&guidanceType=benefitType&businessProcessReferenceId=123456789")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", this.requestheader)
					.header("alightPersonSessionToken", this.sessToken))
			.andExpect(status().is4xxClientError()).andReturn();
	}
		
	@Test
	public void testPersonAnswersInvalidPlanIdExceptionPOST() throws Exception {
		
		loadWireMock();
		
		String json = OBJECT_MAPPER.writeValueAsString(postExpJsonPlanId);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
				.contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON)
				.header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is4xxClientError())
		.andExpect(content().string(containsString("Plan Id is mandatory")))
		.andReturn();
	}
	
	@Test
	public void testPersonAnswersInvalidParmExceptionPOST() throws Exception {
		
		loadWireMock();
		
		String json = OBJECT_MAPPER.writeValueAsString(postExpJsonQuesYr);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
				.contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON)
				.header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is4xxClientError())
		.andExpect(content().string(containsString("Invalid Fields in Question array")))
		.andReturn();
	}
	
	@Test
	public void testPersonAnswersAnsArrExceptionPOST() throws Exception {
		
		loadWireMock();
		
		String json = OBJECT_MAPPER.writeValueAsString(postExpJsonAnsArr);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
				.contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON)
				.header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is4xxClientError())
		.andExpect(content().string(containsString("Answers should not be empty")))
		.andReturn();
		
	}
	
	@Test
	public void testPersonAnswersQuesArrExceptionPOST() throws Exception {
		
		loadWireMock();
		
		String json = OBJECT_MAPPER.writeValueAsString(postExpJsonQuesArr);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
				.contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON)
				.header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is4xxClientError())
		.andExpect(content().string(containsString("Invalid Fields in Question array")))
		.andReturn();
	}
	
	@Test
	public void testPersonAnswersIntegrationExceptionPOST() throws Exception {

		loadWireMock();
		
		String json = OBJECT_MAPPER.writeValueAsString(expJson);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
				.contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON)
				.header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is5xxServerError()).andReturn();
	}	
	
	@Test
	public void testPersonAnswersAnswervaluePOST() throws Exception {
		
		loadWireMock();
		
		String json = OBJECT_MAPPER.writeValueAsString(ansValExpJson);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
				.contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON)
				.header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is4xxClientError() )
		.andExpect(content().string(containsString("Answer value should be an Integer and it should not exceed 3 digits")))
		.andReturn();
	}
	
	@Test
	public void testPersonAnswersPlanIdIntCheckPOST() throws Exception {
		
		loadWireMock();
		
		String json = OBJECT_MAPPER.writeValueAsString(planIdIntExpJson);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
				.contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON)
				.header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is4xxClientError() )
		.andExpect(content().string(containsString("Plan Id should be integer")))
		.andReturn();
	}
	
	@Test
	public void testPersonAnswersQuesArrEmpPOST() throws Exception {
		
		loadWireMock();
		
		String json = OBJECT_MAPPER.writeValueAsString(quesArrEmpExpJson);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
				.contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON)
				.header("alightRequestHeader", this.incorrectReqHeader)
				.header("alightPersonSessionToken", this.incorrectSessionToken))
		.andExpect(status().is4xxClientError() )
		.andExpect(content().string(containsString("Question array is missing")))
		.andReturn();
	}	
	
	/**
	 * Pass the incorrect guidancceType in the method testComputeHealthcareCostsGuidanceTypeExceptionGET() to test negative scenario
	 * @throws Exception
	 */
	@Test
	public void testComputeHealthcareCostsGuidanceTypeExceptionGET() throws Exception {
		
		loadWireMock();
		
		this.mockMvc
			.perform(MockMvcRequestBuilders.get("/healthGuidance/computeHealthcareCosts?planId=3500&businessProcessReferenceId=abcd56789&guidanceType=benefitType")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", this.requestheader)
					.header("alightPersonSessionToken", this.sessToken))
			.andExpect(status().is4xxClientError()).andReturn();				
	}
}