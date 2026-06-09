package com.alight.microservice.application.controller;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.delete;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathMatching;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.alight.asg.IntegrationException;
import com.alight.asg.helper.ServiceHelperContext;
import com.alight.asg.model.header.v1_0.EditMessageGroupResponse;
import com.alight.asg.model.header.v1_0.RequestHeader;
import com.alight.asg.model.header.v1_0.ResponseHeader;
import com.alight.asg.model.token.v1_0.IdMapping;
import com.alight.asg.model.token.v1_0.PersonSessionToken;
import com.aonhewitt.portal.util.BusinessInstanceObject;
import com.aonhewitt.portal.util.SessionTokenParserUtil;
import jakarta.servlet.http.HttpServletRequest;
import com.alight.cloud.data.store.util.DockerSecretsUtil;
import com.alight.hwsip.config.model.ConsumerConfiguration;
import com.alight.hwsip.config.model.TbaProviderRoutingConfiguration;
import com.alight.prvd.helper.ServiceHelperTBA;
import com.alight.prvd.helper.TBAServiceCall;
import com.alight.prvd.helper.TBAServiceCallStub;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uNtwrArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvAtrbArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.SAVVIPLANDESIGNDATAResponse;
import com.alight.microservice.helper.healthplandesigndata.HealthPlanDesignDataAPIHelper;
import com.alight.prvd.tba.model.healthcareCostSummaryGET.HMHCCSDATAAPIResponse;
import com.alight.prvd.tba.model.healthcareCostsGET.COMPUTEHEALTHCARECOSTSAPIResponse;
import com.alight.prvd.tba.model.personquestionsGET.GETPRSNGDNCANSWERAPIResponse;
import com.alight.upoint.model.Answers;
import com.alight.upoint.model.AnswersAnswers;
import com.alight.upoint.model.AnswersQuestions;
import com.alight.upoint.model.Estimates;
import com.alight.upoint.model.EstimatesEstimate;
import com.alight.upoint.model.EstimatesEstimateOptionEstimates;
import com.alight.upoint.model.HealthCareCostSummary;
import com.alight.upoint.model.HealthCareCostSummaryCustomText;
import com.alight.upoint.model.HealthCareCostSummaryDetailFieldArray;
import com.alight.upoint.model.HealthCareCostSummaryPlanArray;
import com.alight.upoint.model.QuestionsAndAnswers;
import com.alight.upoint.model.QuestionsAndAnswersPersonAnswers;
import com.alight.upoint.model.QuestionsAndAnswersPersons;
import com.alight.upoint.model.QuestionsAndAnswersQuestions;
import com.alight.upoint.model.QuestionsAndAnswersQuestionsAndAnswers;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoCursor;

import org.bson.Document;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;

import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import com.github.tomakehurst.wiremock.junit5.WireMockTest;

@SpringBootTest
@EnableAutoConfiguration(exclude = { MongoAutoConfiguration.class, MongoDataAutoConfiguration.class,
		DataSourceAutoConfiguration.class })
@AutoConfigureMockMvc
@AutoConfigureWireMock(port = 8089)
@TestPropertySource(properties = { "spring.cloud.bus.enabled=false", "spring.cloud.discovery.enabled=false",
		"spring.cloud.consul.enabled=false", "spring.cloud.consul.config.enabled=false", "tba.racf.id=testRacfId",
		"tba.racf.password=testPassword", "spring.profiles.active=localdev",
		"consumerconfiguration-v2.url=localhost:8089", "enrollment-p-tba.url:localhost:8089" })
@WireMockTest
public class TBAConnectorServiceControllerTestUpgrade {

	private static PersonSessionToken sessionToken;

	private static RequestHeader requestheader;

	private static ObjectMapper OBJECT_MAPPER = new ObjectMapper().setTimeZone(TimeZone.getDefault())
			.registerModule(new JavaTimeModule()).setSerializationInclusion(Include.NON_NULL)
			.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
			.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

	private QuestionsAndAnswers getJson;
	private Estimates getEstimateJson;
	private Answers postJson;
	private Answers errPostJson;
	private HealthCareCostSummary getHealthCareCostSummaryJson;

	@Autowired
	MockMvc mockMvc;

	//	@RegisterExtension
	//	public WireMockExtension wireMockRule = WireMockExtension.newInstance().options(WireMockConfiguration.options().port(8089)).build();

	private static MockedStatic<DockerSecretsUtil> mockedDockerSecretsUtil;
	
	@Mock
	private MongoClient mongoClient;
	
	@Mock
	private MongoDatabase mongoDb;
	
	@Mock
	private MongoCollection<Document> mongoCollection;
	
	@Mock
	private AggregateIterable<Document> aggregateIterable;

	public TBAConnectorServiceControllerTestUpgrade() {
		super();
		MockitoAnnotations.openMocks(this);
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

	@BeforeEach
	public void setUpPost() {
		JacksonTester.initFields(this, OBJECT_MAPPER);

		postJson = new Answers();
		List<AnswersAnswers> answers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem = new AnswersAnswers();
		ansElem.setBusinessProcessReferenceId("123456789");
		ansElem.setGuidanceType("medicalGuidanceEstimator");
		ansElem.setPlanId("3500");
		// ansElem.set
		ansElem.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions = new ArrayList<AnswersQuestions>();
		AnswersQuestions quesElem = new AnswersQuestions();
		quesElem.setAnswersValue("123");
		quesElem.setEstimateType("priorYearUtilization");
		quesElem.setPersonInternalId("123456789");
		quesElem.setQuestionsId("2");
		questions.add(quesElem);
		ansElem.setQuestions(questions);
		answers.add(ansElem);
		postJson.setAnswers(answers);
		
		errPostJson = new Answers();
		List<AnswersAnswers> errAnswers = new ArrayList<AnswersAnswers>();
		AnswersAnswers ansElem2 = new AnswersAnswers();
		ansElem2.setBusinessProcessReferenceId("123456789");
		ansElem2.setGuidanceType("medicalGuidanceEstimator");
		ansElem2.setPlanId("3500A");
		ansElem2.setQuestionnaireCompletionDate(LocalDate.parse("2010-10-10"));
		List<AnswersQuestions> questions2 = new ArrayList<AnswersQuestions>();
		AnswersQuestions quesElem2= new AnswersQuestions();
		quesElem2.setAnswersValue("123");
		quesElem2.setEstimateType("priorYearUtilization");
		quesElem2.setPersonInternalId("123456789");
		quesElem2.setQuestionsId("2");
		questions2.add(quesElem2);
		ansElem2.setQuestions(questions2);
		errAnswers.add(ansElem2);
		errPostJson.setAnswers(errAnswers);

	}
	
	@BeforeEach
	public void setUp() {
		JacksonTester.initFields(this, OBJECT_MAPPER);

		getJson = new QuestionsAndAnswers();
		List<QuestionsAndAnswersQuestionsAndAnswers> questionsAndAnswers = new ArrayList<QuestionsAndAnswersQuestionsAndAnswers>();
		QuestionsAndAnswersQuestionsAndAnswers qesAndAnsElemt = new QuestionsAndAnswersQuestionsAndAnswers();
		questionsAndAnswers.add(qesAndAnsElemt);
		qesAndAnsElemt.setPlanId("3500");
		qesAndAnsElemt.setBusinessProcessReferenceId("123456789");
		qesAndAnsElemt.setQuestionnaireCompletionDate(LocalDate.parse("2019-02-18"));
		qesAndAnsElemt.setIsCoveredInPriorYear(true);
		List<QuestionsAndAnswersQuestions> questions = new ArrayList<QuestionsAndAnswersQuestions>();
		QuestionsAndAnswersQuestions question = new QuestionsAndAnswersQuestions();
		question.setQuestionsId("12");
		question.setQuestionsLabel("Emergency room visits");
		question.setServiceType("emergencyRoom");
		question.setAnswersType("integer");
		List<QuestionsAndAnswersPersonAnswers> personAnswers = new ArrayList<QuestionsAndAnswersPersonAnswers>();
		QuestionsAndAnswersPersonAnswers answer = new QuestionsAndAnswersPersonAnswers();
		answer.setCoveredPersonInternalId("111111111");
		answer.setCustomAnswersValue("0");
		answer.setPriorYearAnswersValue("1");
		answer.setNationalAverageAnswersValue("1");
		answer.setEstimateType("priorYearUtilization");
		personAnswers.add(answer);
		question.setPersonAnswers(personAnswers);
		questions.add(question);
		qesAndAnsElemt.setQuestions(questions);
		List<QuestionsAndAnswersPersons> persons = new ArrayList<QuestionsAndAnswersPersons>();
		QuestionsAndAnswersPersons personElemt = new QuestionsAndAnswersPersons();
		personElemt.setPersonInternalId("111111111");
		personElemt.setFirstName("Anakin");
		personElemt.setMiddleName("Jedi");
		personElemt.setLastName("skywalker");
		personElemt.setSuffix("suffix");
		personElemt.setRelationshipCode("S");
		personElemt.setRelationshipDescription("Spouse");
		personElemt.setRelationshipType("Spouse");
		personElemt.setAge("52.0");
		personElemt.setBirthDate(LocalDate.parse("1970-07-11"));
		personElemt.setIsPregnancyEligible(false);
		personElemt.setGender("male");
		persons.add(personElemt);
		qesAndAnsElemt.setPersons(persons);
		getJson.setQuestionsAndAnswers(questionsAndAnswers);
	}

	@BeforeEach
	public void setUpEstimate() {
		JacksonTester.initFields(this, OBJECT_MAPPER);
		getEstimateJson = new Estimates();
		EstimatesEstimate estimateElem = new EstimatesEstimate();
		estimateElem.setZipCode("12345");
		estimateElem.setPlanId("3500");
		estimateElem.setEstimateType("PRIR-YR");
		estimateElem.setPlanYear("2019-01-01");
		estimateElem.setQuestionnaireCompletionDate(LocalDate.parse("2019-03-22"));

		List<EstimatesEstimateOptionEstimates> optionEstimates = new ArrayList<EstimatesEstimateOptionEstimates>();

		EstimatesEstimateOptionEstimates optionEstimateObj = new EstimatesEstimateOptionEstimates();
		optionEstimateObj.setOptionId("3501");
		optionEstimateObj.setCoverageCategoryId("240");
		optionEstimateObj.setPriceAmount(BigDecimal.valueOf(1500.00));
		optionEstimateObj.setCreditAmount(BigDecimal.valueOf(120.00));
		optionEstimateObj.setEmployerContribution(BigDecimal.valueOf(10.00));
		optionEstimateObj.setDeductible(BigDecimal.valueOf(6000.00));
		optionEstimateObj.setOfficeVisitCost(BigDecimal.valueOf(10.00));
		optionEstimateObj.setPrescriptionDrugExpenses(BigDecimal.valueOf(10.00));
		optionEstimateObj.setPrescriptionDrugCost(BigDecimal.valueOf(10.00));
		optionEstimateObj.setHospitalizationCost(BigDecimal.valueOf(6000.00));
		optionEstimateObj.setMedicalCost(BigDecimal.valueOf(10.00));
		optionEstimateObj.setOtherCost(BigDecimal.valueOf(10.00));
		optionEstimateObj.setAnnualPaycheckCost(BigDecimal.valueOf(1380.00));
		optionEstimateObj.setSubTotalEstimatedOutOfPocketCost(BigDecimal.valueOf(6000.00));
		optionEstimateObj.setTotalEstimatedCost(BigDecimal.valueOf(7380.00));

		optionEstimates.add(optionEstimateObj);
		estimateElem.setOptionEstimates(optionEstimates);

		getEstimateJson.setEstimate(estimateElem);

	}

	@BeforeEach
	public void setUpHealthCareCostSummary() {
		JacksonTester.initFields(this, OBJECT_MAPPER);
		getHealthCareCostSummaryJson = new HealthCareCostSummary();

		getHealthCareCostSummaryJson.setEmployerClaimsLayoutType("claimsOnly");
		getHealthCareCostSummaryJson.setVisionMessageType("show");
		getHealthCareCostSummaryJson.setHealthCareSpendingAccountMessageType("eligible");
		getHealthCareCostSummaryJson.setHistoryLayoutType("all");

		List<HealthCareCostSummaryCustomText> healthCareCostSummaryCustomTextArrays = new ArrayList<HealthCareCostSummaryCustomText>();
		HealthCareCostSummaryCustomText healthCareCostSummaryCustomText = new HealthCareCostSummaryCustomText();
		healthCareCostSummaryCustomText.setCustomTextId("HCCS-TX-KEY-VL");
		healthCareCostSummaryCustomText.setCustomTextValue("CUSTOM");
		healthCareCostSummaryCustomTextArrays.add(healthCareCostSummaryCustomText);
		getHealthCareCostSummaryJson.setCustomText(healthCareCostSummaryCustomTextArrays);


		List<HealthCareCostSummaryPlanArray> planArrays = new ArrayList<HealthCareCostSummaryPlanArray>();

		HealthCareCostSummaryPlanArray planArray = new HealthCareCostSummaryPlanArray();

		planArray.setPlanId("3500");
		planArray.setHasNoCoverageOption(false);
		planArray.setHealthCoverageBenefitType("medical");
		planArray.setCarrier("001000");
		planArray.setCarrierProcesserName("Aetna Life Insurance Company");
		planArray.setIsPreferredVendor(false);
		planArray.setPlanSingleSignOnValue("HmAetnaTPSI02");
		planArray.setPlanWebURL("https://www.aetna.com/aaaaaaaaaaaaaaaaaaaaaaaabbbbbbbbbbbbbb");
		planArray.setYourPlanPriceAmount(0.0);
		planArray.setPlanPriceFormatType("trueAmount");
		planArray.setOutOfPocketFormatType("trueAmount");
		planArray.setAsOfDate("2024-01-01");


		planArray.setAnnualDeductibleAmount(0.0);
		planArray.setAnnualDeductibleFormatType("trueAmount");
		planArray.setTotalCopayAmount(0.0);
		planArray.setTotalCopayFormatType("trueAmount");
		planArray.setEmployeePriorYearTotalAmount(0.0);
		planArray.setEmployeePriorYearFormatType("trueAmount");
		planArray.setEmployerPriorYearTotalAmount(0.0);
		planArray.setEmployerPriorYearFormatType("trueAmount");
		planArray.setEmployeeOutOfPocketPriorYearFormatType("trueAmount");
		planArray.setEmployerPaidAmount(0.0);
		planArray.setEmployerPaidFormatType("trueAmount");
		planArray.setEmployerPremiumAmount(0.0);
		planArray.setEmployerPremiumFormatType("dashed");

		HealthCareCostSummaryDetailFieldArray detailFieldArray = new HealthCareCostSummaryDetailFieldArray();

		List<HealthCareCostSummaryDetailFieldArray> detailFieldArrays = new ArrayList<HealthCareCostSummaryDetailFieldArray>();

		detailFieldArray.setDetailType("medicalDeductible");
		detailFieldArray.setDetailFieldAmount(0.0);
		detailFieldArray.setDetailFieldFormatType("medicalDeductible");
		detailFieldArray.setDetailFieldPriorYearAmount(0.0);
		detailFieldArray.setDetailFieldPriorYearFormatType("trueAmount");

		detailFieldArrays.add(detailFieldArray);
		planArray.setDetailFieldArray(detailFieldArrays);
		planArrays.add(planArray);
		getHealthCareCostSummaryJson.setPlanArray(planArrays);

	}

	@BeforeAll
	public static void setupBeforeClass() throws Exception {

		mockAlightComponents();

		sessionToken = new PersonSessionToken();
		sessionToken.setSessionId("participant");
		sessionToken.setBrokerUserId("Portal");
		sessionToken.setTestCfg("D$BB");

		requestheader = (RequestHeader) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/API/RequestHeader_1.json", RequestHeader.class);

	}

	@AfterAll
	public static void closeAfterClass() {
		mockedDockerSecretsUtil.close();
	}

	@Test
	public void testPersonQuestionsGET() throws Exception {

		loadWireMock();

		List<Object> list = new ArrayList<>();
		list.add((GETPRSNGDNCANSWERAPIResponse) TBAServiceCallStub.loadObjectFromJsonTemplate(
				"src/test/resources/json/TBA/GETPRSNGDNCANSWERAPI.json", GETPRSNGDNCANSWERAPIResponse.class));

		TBAServiceCall tBAServiceCall = Mockito.mock(TBAServiceCall.class);
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedServiceHelperContext = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.get("planId")).thenReturn("3500");
						when(mock.get("referenceId")).thenReturn("260400005");
						when(mock.get("guidanceType")).thenReturn("medicalGuidanceEstimator");
					});) {
				Mockito.doReturn(list).when(tBAServiceCall).getSubServiceResponse("GETPRSNGDNCANSWERAPI");
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/personQuestions?planId=3500&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=260400005")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().isOk())
				.andReturn();
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/personQuestions?planId=3500&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().is4xxClientError())
				.andReturn();
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/personQuestions?planId=3500&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=AB1234")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().is4xxClientError())
				.andReturn();	
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/personQuestions?planId=&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=260400005")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().is4xxClientError())
				.andReturn();
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/personQuestions?planId=AB123&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=260400005")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().is4xxClientError())
				.andReturn();

			}
		}




	}

	@Test
	public void testPersonAnswersPOST() throws Exception {

		loadWireMock();

		ResponseHeader responseHeader = new ResponseHeader();
		responseHeader.setEditMessages(null);

		stubFor(delete(urlPathMatching("/personEnrollments/deleteCache*")).willReturn(
				aResponse().withStatus(200).withHeader("Content-Type", "application/json")));

		TBAServiceCall tBAServiceCall = Mockito.mock(TBAServiceCall.class);
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedServiceHelperContext = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(responseHeader);
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.get(ServiceHelperContext.RESPONSE_BODY)).thenReturn("Successful POST.");
						when(mock.get("healthAnswers")).thenReturn(postJson);
					});) {
				Mockito.doReturn(responseHeader).when(tBAServiceCall).getResponseHeader();
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(postJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is2xxSuccessful()).andReturn();
			}
		}
		
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedServiceHelperContext = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(responseHeader);
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(null);
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.get(ServiceHelperContext.RESPONSE_BODY)).thenReturn("Successful POST.");
						when(mock.get("healthAnswers")).thenReturn(postJson);
					});) {
				Mockito.doReturn(responseHeader).when(tBAServiceCall).getResponseHeader();
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(postJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is2xxSuccessful()).andReturn();
			}
		}

		responseHeader.setEditMessages(new EditMessageGroupResponse());
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedServiceHelperContext = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(responseHeader);
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.get(ServiceHelperContext.RESPONSE_BODY))
						.thenReturn("Verify the EditMessages in ResponseHeader.");
						when(mock.get("healthAnswers")).thenReturn(postJson);
					});) {
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(postJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is2xxSuccessful()).andReturn();
			}
		}
	}

	@Test
	public void testPersonAnswersPOSTWithErrorAnswers() throws Exception {

		loadWireMock();

		ResponseHeader responseHeader = new ResponseHeader();
		responseHeader.setEditMessages(null);

		stubFor(delete(urlPathMatching("/personEnrollments/deleteCache*")).willReturn(
				aResponse().withStatus(200).withHeader("Content-Type", "application/json")));

		TBAServiceCall tBAServiceCall = Mockito.mock(TBAServiceCall.class);
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedServiceHelperContext = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(responseHeader);
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						
					});) {
				Mockito.doReturn(responseHeader).when(tBAServiceCall).getResponseHeader();
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				errPostJson.getAnswers().get(0).setPlanId(null);
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				errPostJson.getAnswers().get(0).setPlanId("3500");
				errPostJson.getAnswers().get(0).getQuestions().get(0).setAnswersValue(null);
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				errPostJson.getAnswers().get(0).getQuestions().get(0).setAnswersValue("1234");
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				errPostJson.getAnswers().get(0).getQuestions().get(0).setAnswersValue("12A");
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				errPostJson.getAnswers().get(0).getQuestions().get(0).setAnswersValue("123");
				errPostJson.getAnswers().get(0).getQuestions().get(0).setPersonInternalId(null);
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				errPostJson.getAnswers().get(0).getQuestions().get(0).setPersonInternalId("1234AAAA9");
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				errPostJson.getAnswers().get(0).getQuestions().get(0).setPersonInternalId("123456789");
				errPostJson.getAnswers().get(0).getQuestions().get(0).setQuestionsId(null);
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				errPostJson.getAnswers().get(0).getQuestions().get(0).setQuestionsId("A");
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
			
				
				errPostJson.getAnswers().get(0).setQuestions(new ArrayList<>());
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				errPostJson.setAnswers(new ArrayList<>());
				this.mockMvc.perform(MockMvcRequestBuilders.post("/healthGuidance/personAnswers")
						.contentType(MediaType.APPLICATION_JSON).content(OBJECT_MAPPER.writeValueAsString(errPostJson))
						.accept(MediaType.APPLICATION_JSON).header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
				.andExpect(status().is4xxClientError()).andReturn();
				
				
				
				
			}
		}
	}
	@Test
	public void testComputeHealthcareCostsGET() throws Exception {

		loadWireMock();

		List<Object> list = new ArrayList<>();
		list.add((COMPUTEHEALTHCARECOSTSAPIResponse) TBAServiceCallStub.loadObjectFromJsonTemplate(
				"src/test/resources/json/TBA/COMPUTEHEALTHCARECOSTSAPI.json", COMPUTEHEALTHCARECOSTSAPIResponse.class));

		TBAServiceCall tBAServiceCall = Mockito.mock(TBAServiceCall.class);
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedServiceHelperContext = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.get("planId")).thenReturn("3500");
						when(mock.get("referenceId")).thenReturn("260400005");
						when(mock.get("guidanceType")).thenReturn("medicalGuidanceEstimator");
					});) {
				Mockito.doReturn(list).when(tBAServiceCall).getSubServiceResponse("COMPUTEHEALTHCARECOSTSAPI");
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/computeHealthcareCosts?planId=3500&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=260400005")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().isOk())
				.andReturn();
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/computeHealthcareCosts?planId=3500&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().is4xxClientError())
				.andReturn();
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/computeHealthcareCosts?planId=3500&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=AB123")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().is4xxClientError())
				.andReturn();
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/computeHealthcareCosts?planId=&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=260400005")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().isOk())
				.andReturn();
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthGuidance/computeHealthcareCosts?planId=AB123&guidanceType=medicalGuidanceEstimator&businessProcessReferenceId=260400005")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().isOk())
				.andReturn();
			}
		}
	}

	@Test
	public void testComputeHealthcareCostSummaryGET() throws Exception {

		loadWireMock();

		List<Object> list = new ArrayList<>();
		list.add((HMHCCSDATAAPIResponse) TBAServiceCallStub.loadObjectFromJsonTemplate(
				"src/test/resources/json/TBA/HEALTHCARECOSTSUMMARYAPI.json", HMHCCSDATAAPIResponse.class));

		TBAServiceCall tBAServiceCall = Mockito.mock(TBAServiceCall.class);
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedServiceHelperContext = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-mm-dd");
						Date date = sdf.parse("1800-01-01");
						when(mock.get("effectiveDate")).thenReturn(date);
					});) {
				Mockito.doReturn(list).when(tBAServiceCall).getSubServiceResponse("HMHCCSDATAAPI");
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthCareCostSummary?effectiveDate=1800-01-01")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().isOk())
				.andReturn();
			}
		}
	}
	// ─────────────────────────────────────────────────────────────────
	// Helpers: build documents matching the new pddProvisionsData structure
	// ─────────────────────────────────────────────────────────────────

	// Kept for backward compatibility with legacy test cases that reference it
	private static final String HPCC_REF_ID = "sourceSystem=TBA_4X;sourceSchemaName=T1PL030B;normalizedClientId=19968;type=hpcc";

	/**
	 * Build an HPCC MongoDB document using the pddPlanDesigns structure with default date 2025-01-01.
	 * networkDoc is the single embedded networkArray Document (can be null).
	 */
	private Document buildHpccDoc(String compositePlanDesignId, Document networkDoc) {
		return buildHpccDocWithDate(compositePlanDesignId, networkDoc, "2025-01-01");
	}

	/**
	 * Build an HPCC MongoDB document with the pddProvisionsData → pddPlanDesigns[] structure.
	 * pddPlanDesigns is an array — multiple entries cover different effective date ranges.
	 * Matches on TBA effectiveBeginDate falling within [entry.effectiveBeginDate, entry.effectiveEndDate]
	 * then compositePlanDesignId inside optionArray.
	 */
	private Document buildHpccDocWithDate(String compositePlanDesignId, Document networkDoc, String effectiveBeginDate) {
		Document option = new Document();
		option.put("compositePlanDesignId", compositePlanDesignId);
		option.put("networkArray", networkDoc);
		List<Document> optionArray = new ArrayList<>();
		optionArray.add(option);

		// pddPlanDesigns is a List — one entry per effective date range
		Document pddPlanDesign = new Document();
		pddPlanDesign.put("effectiveBeginDate", effectiveBeginDate);
		pddPlanDesign.put("effectiveEndDate", "2299-12-31");
		pddPlanDesign.put("optionArray", optionArray);
		List<Document> pddPlanDesigns = new ArrayList<>();
		pddPlanDesigns.add(pddPlanDesign);

		Document pddProvisionsData = new Document();
		pddProvisionsData.put("pddPlanDesigns", pddPlanDesigns);

		Document doc = new Document();
		doc.put("pddProvisionsData", pddProvisionsData);
		return doc;
	}

	private Document buildNetworkDoc(String networkType, int coinsurancePercent, double copayAmount,
			double deductible, boolean preventiveCare, List<Document> serviceArray) {
		Document network = new Document();
		network.put("networkType", networkType);
		network.put("coinsurancePercent", coinsurancePercent);
		network.put("copayAmount", copayAmount);
		network.put("individualAnnualDeductibleAmount", deductible);
		network.put("hasPreventiveCare", preventiveCare);
		network.put("serviceArray", serviceArray);
		return network;
	}

	private List<Document> buildServiceDocs(boolean nullAttributes) {
		List<Document> serviceArray = new ArrayList<>();
		Document service = new Document();
		service.put("serviceType", "office-visit");
		service.put("dataElementId", "SVC001");
		if (!nullAttributes) {
			List<Document> serviceAttributes = new ArrayList<>();
			Document attr1 = new Document();
			attr1.put("attributeName", "copayment");
			attr1.put("attributeValue", 25.0);
			attr1.put("attributeType", "currency");
			serviceAttributes.add(attr1);
			Document attr2 = new Document();
			attr2.put("attributeName", "requires-referral");
			attr2.put("attributeValue", false);
			attr2.put("attributeType", "boolean");
			serviceAttributes.add(attr2);
			service.put("serviceAttributes", serviceAttributes);
		} else {
			service.put("serviceAttributes", null);
		}
		serviceArray.add(service);
		return serviceArray;
	}

	/**
	 * Wraps a plain List<Document> in a MongoCursor mock so that
	 * Mockito.doReturn(asCursor(docs)).when(aggregateIterable).iterator()
	 * satisfies the MongoCursor return type declared by AggregateIterable.iterator().
	 */
	@SuppressWarnings("unchecked")
	private MongoCursor<Document> asCursor(List<Document> docs) {
		MongoCursor<Document> cursor = Mockito.mock(MongoCursor.class);
		java.util.Iterator<Document> iter = docs.iterator();
		when(cursor.hasNext()).thenAnswer(inv -> iter.hasNext());
		when(cursor.next()).thenAnswer(inv -> iter.next());
		return cursor;
	}

	/**
	 * Compatibility overload: old 3-param build — maps to new 2-param structure.
	 * The second arg (optionId / compositePlanDesignId) is used as the match key.
	 */
	private Document buildHpccDoc(String ignored, String compositePlanDesignId, List<Document> networks) {
		Document netDoc = (networks != null && !networks.isEmpty()) ? networks.get(0) : null;
		return buildHpccDoc(compositePlanDesignId, netDoc);
	}

	/** Compatibility stub: buildMeeDoc is no longer used; returns empty document. */
	private Document buildMeeDoc(String planTypeOrId, String optionId, List<Document> networks) {
		return new Document();
	}

	/** Compatibility overload: 6-param version for legacy test code (ignores meeDoc). */
	private void runHealthPlanDesignDataRequest(
			TBAServiceCall svc, List<Object> tbaResponseList,
			org.springframework.context.ApplicationContext ctx,
			org.springframework.core.env.Environment env,
			Document hpccDoc, Document meeDoc) throws Exception {
		runHealthPlanDesignDataRequest(svc, tbaResponseList, ctx, env, hpccDoc);
	}

	/**
	 * Run a MockMvc GET /healthPlanDesignData call, stubbing MongoDB aggregate().first()
	 * to return hpccDoc (may be null). Verifies HTTP 200.
	 */
	private void runHealthPlanDesignDataRequest(
			TBAServiceCall tBAServiceCall,
			List<Object> tbaResponseList,
			org.springframework.context.ApplicationContext appContext,
			org.springframework.core.env.Environment env,
			Document hpccDoc) throws Exception {

		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(appContext);
						when(appContext.getBean(MongoClient.class)).thenReturn(mongoClient);
						when(appContext.getEnvironment()).thenReturn(env);
						when(env.getProperty("app.udp.db")).thenReturn("test-db");
						when(env.getProperty("app.udp.provision-collection-name")).thenReturn("test-collection");
						when(mongoClient.getDatabase("test-db")).thenReturn(mongoDb);
						when(mongoDb.getCollection("test-collection")).thenReturn(mongoCollection);
						when(mongoCollection.aggregate(Mockito.anyList())).thenReturn(aggregateIterable);
						// fetchHpccDoc now uses aggregate().first() — stub both primary + fallback calls
						when(aggregateIterable.first()).thenReturn(hpccDoc);
					});) {
				Mockito.doReturn(tbaResponseList).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}
	}

	@Test
	public void testHealthPlanDesignDataGET() throws Exception {

		loadWireMock();

		// ── Shared: medical plan TBA response, option with compositePlanDesignId="11241" ──
		SAVVIPLANDESIGNDATAResponse mockResponse = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		mockResponse.getSv2uPlanArEntry(0).setSv2uPlanIdTx("3500");
		mockResponse.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("medical_plan");
		mockResponse.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		mockResponse.getSv2uPlanArEntry(0).setSv2uEfenddt(LocalDate.parse("2025-12-31"));
		mockResponse.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uOptId("11241");
		mockResponse.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
		List<Object> medicalList = new ArrayList<>();
		medicalList.add(mockResponse);

		TBAServiceCall tBAServiceCall = Mockito.mock(TBAServiceCall.class);
		org.springframework.context.ApplicationContext appContext =
				Mockito.mock(org.springframework.context.ApplicationContext.class);
		org.springframework.core.env.Environment env =
				Mockito.mock(org.springframework.core.env.Environment.class);

		// ── Shared HPCC doc: pddProvisionsData with compositePlanDesignId="11241" ──
		Document networkDoc = buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, buildServiceDocs(false));
		Document hpccMedicalDoc = buildHpccDoc("11241", networkDoc);

		// ── Case 1: medical_plan with HPCC network → TBA overlay path ──────────
		runHealthPlanDesignDataRequest(tBAServiceCall, medicalList, appContext, env, hpccMedicalDoc);

		// ── Case 2: dental_plan with HPCC network → HPCC-only (no overlay) ─────
		SAVVIPLANDESIGNDATAResponse dentalResponse = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		dentalResponse.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("dental_plan");
		dentalResponse.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		dentalResponse.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
		List<Object> dentalList = new ArrayList<>();
		dentalList.add(dentalResponse);
		Document dentalNetDoc = buildNetworkDoc("in-network", 10, 5.0, 500.0, false, buildServiceDocs(false));
		runHealthPlanDesignDataRequest(tBAServiceCall, dentalList, appContext, env, buildHpccDoc("11241", dentalNetDoc));

		// ── Case 3: vision_plan with HPCC network → HPCC-only (no overlay) ─────
		SAVVIPLANDESIGNDATAResponse visionResponse = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		visionResponse.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("vision_plan");
		visionResponse.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		visionResponse.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
		List<Object> visionList = new ArrayList<>();
		visionList.add(visionResponse);
		runHealthPlanDesignDataRequest(tBAServiceCall, visionList, appContext, env,
				buildHpccDoc("11241", buildNetworkDoc("in-network", 15, 8.0, 300.0, false, buildServiceDocs(false))));

		// ── Case 4: non-eligible plan type → network block skipped entirely ─────
		SAVVIPLANDESIGNDATAResponse fsaResponse = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		fsaResponse.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("fsa_plan");
		List<Object> fsaList = new ArrayList<>();
		fsaList.add(fsaResponse);
		runHealthPlanDesignDataRequest(tBAServiceCall, fsaList, appContext, env, hpccMedicalDoc);

		// ── Case 5: null HPCC doc (aggregate returns null) → no networks set ────
		runHealthPlanDesignDataRequest(tBAServiceCall, medicalList, appContext, env, null);

		// ── Case 6: compositePlanDesignId not found in optionArray → no networks ─
		runHealthPlanDesignDataRequest(tBAServiceCall, medicalList, appContext, env,
				buildHpccDoc("99999", networkDoc));

		// ── Case 7: all-zeros compositePlanDesignId → guard rejects, skip lookup ─
		SAVVIPLANDESIGNDATAResponse zeroResp = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		zeroResp.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("medical_plan");
		zeroResp.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("000000000");
		List<Object> zeroList = new ArrayList<>();
		zeroList.add(zeroResp);
		runHealthPlanDesignDataRequest(tBAServiceCall, zeroList, appContext, env, hpccMedicalDoc);

		// ── Case 8: padded compositePlanDesignId → trimToNull matches after trim ─
		SAVVIPLANDESIGNDATAResponse paddedResp = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		paddedResp.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("dental_plan");
		paddedResp.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		paddedResp.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241   ");
		List<Object> paddedList = new ArrayList<>();
		paddedList.add(paddedResp);
		runHealthPlanDesignDataRequest(tBAServiceCall, paddedList, appContext, env,
				buildHpccDoc("11241", dentalNetDoc));

		// ── Case 9: networkArray is null in matched option → Optional.empty ──────
		runHealthPlanDesignDataRequest(tBAServiceCall, dentalList, appContext, env,
				buildHpccDoc("11241", null));

		// ── Case 10: HPCC doc has null pddProvisionsData → Optional.empty ────────
		runHealthPlanDesignDataRequest(tBAServiceCall, medicalList, appContext, env, new Document());

		// ── Case 11: pddProvisionsData present but optionArray is null ───────────
		Document docNullOptArr = new Document();
		docNullOptArr.put("pddProvisionsData", new Document());
		runHealthPlanDesignDataRequest(tBAServiceCall, medicalList, appContext, env, docNullOptArr);

		// ── Case 12: null serviceArray in network doc ────────────────────────────
		runHealthPlanDesignDataRequest(tBAServiceCall, dentalList, appContext, env,
				buildHpccDoc("11241", buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, null)));

		// ── Case 13: null serviceAttributes in service ───────────────────────────
		runHealthPlanDesignDataRequest(tBAServiceCall, dentalList, appContext, env,
				buildHpccDoc("11241", buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, buildServiceDocs(true))));

		// ── Case 14: Integer field values in network doc → getDoubleValue Integer branch ─
		Document intNetDoc = new Document();
		intNetDoc.put("networkType", "in-network");
		intNetDoc.put("coinsurancePercent", Integer.valueOf(20));
		intNetDoc.put("copayAmount", Integer.valueOf(50));
		intNetDoc.put("individualAnnualDeductibleAmount", Integer.valueOf(2000));
		intNetDoc.put("serviceArray", new ArrayList<Document>());
		runHealthPlanDesignDataRequest(tBAServiceCall, dentalList, appContext, env,
				buildHpccDoc("11241", intNetDoc));

		// ── Case 15: zero plan count → MongoDB not queried ────────────────────────
		SAVVIPLANDESIGNDATAResponse emptyPlanResponse = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		emptyPlanResponse.setSv2uPlanArCt(0);
		List<Object> emptyPlanList = new ArrayList<>();
		emptyPlanList.add(emptyPlanResponse);
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
					});) {
				Mockito.doReturn(emptyPlanList).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 16: empty TBA response list ─────────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
					});) {
				Mockito.doReturn(new ArrayList<>()).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 17: null appContext → getMongoCollection returns null ─────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(null);
					});) {
				Mockito.doReturn(medicalList).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 18: null Environment ─────────────────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(appContext);
						when(appContext.getBean(MongoClient.class)).thenReturn(mongoClient);
						when(appContext.getEnvironment()).thenReturn(null);
					});) {
				Mockito.doReturn(medicalList).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 19: null MongoClient ─────────────────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(appContext);
						when(appContext.getBean(MongoClient.class)).thenReturn(null);
						when(appContext.getEnvironment()).thenReturn(env);
					});) {
				Mockito.doReturn(medicalList).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 20: null dbName ──────────────────────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(appContext);
						when(appContext.getBean(MongoClient.class)).thenReturn(mongoClient);
						when(appContext.getEnvironment()).thenReturn(env);
						when(env.getProperty("app.udp.db")).thenReturn(null);
						when(env.getProperty("app.udp.provision-collection-name")).thenReturn("test-collection");
					});) {
				Mockito.doReturn(medicalList).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 21: null collectionName ─────────────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(appContext);
						when(appContext.getBean(MongoClient.class)).thenReturn(mongoClient);
						when(appContext.getEnvironment()).thenReturn(env);
						when(env.getProperty("app.udp.db")).thenReturn("test-db");
						when(env.getProperty("app.udp.provision-collection-name")).thenReturn(null);
					});) {
				Mockito.doReturn(medicalList).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ═══════════════════════════════════════════════════════════════════════
		// Direct invocations — bypass MockMvc to hit buildResponseData branches
		// ═══════════════════════════════════════════════════════════════════════

		// setRequestData: covers request object creation
		ServiceHelperContext srCtx = Mockito.mock(ServiceHelperContext.class);
		TBAServiceCall srSvc = Mockito.mock(TBAServiceCall.class);
		when(srCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(srSvc);
		HealthPlanDesignDataAPIHelper.setRequestData(srCtx);

		// Shared TBA response for direct calls
		SAVVIPLANDESIGNDATAResponse dr = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		dr.getSv2uPlanArEntry(0).setSv2uPlanIdTx("3500");
		dr.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("medical_plan");
		dr.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		dr.getSv2uPlanArEntry(0).setSv2uEfenddt(LocalDate.parse("2025-12-31"));
		dr.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uOptId("11241");
		dr.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
		List<Object> drList = new ArrayList<>();
		drList.add(dr);

		TBAServiceCall drSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(drList).when(drSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");

		org.springframework.context.ApplicationContext drAppCtx =
				Mockito.mock(org.springframework.context.ApplicationContext.class);
		org.springframework.core.env.Environment drEnv =
				Mockito.mock(org.springframework.core.env.Environment.class);
		when(drAppCtx.getBean(MongoClient.class)).thenReturn(mongoClient);
		when(drAppCtx.getEnvironment()).thenReturn(drEnv);
		when(drEnv.getProperty("app.udp.db")).thenReturn("test-db");
		when(drEnv.getProperty("app.udp.provision-collection-name")).thenReturn("test-collection");
		when(mongoClient.getDatabase("test-db")).thenReturn(mongoDb);
		when(mongoDb.getCollection("test-collection")).thenReturn(mongoCollection);
		when(mongoCollection.aggregate(Mockito.anyList())).thenReturn(aggregateIterable);

		// ── Direct-A: medical plan + HPCC network found via .first() ─────────────
		when(aggregateIterable.first()).thenReturn(hpccMedicalDoc);
		ServiceHelperContext daCtx = Mockito.mock(ServiceHelperContext.class);
		when(daCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drSvc);
		when(daCtx.getApplicationContext()).thenReturn(drAppCtx);
		HealthPlanDesignDataAPIHelper.buildResponseData(daCtx);

		// ── Direct-B: dental plan + HPCC network ─────────────────────────────────
		SAVVIPLANDESIGNDATAResponse drDental = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		drDental.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("dental_plan");
		drDental.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
		List<Object> drDentalList = new ArrayList<>();
		drDentalList.add(drDental);
		TBAServiceCall drDentalSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(drDentalList).when(drDentalSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");
		when(aggregateIterable.first()).thenReturn(buildHpccDoc("11241", dentalNetDoc));
		ServiceHelperContext dbCtx = Mockito.mock(ServiceHelperContext.class);
		when(dbCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalSvc);
		when(dbCtx.getApplicationContext()).thenReturn(drAppCtx);
		HealthPlanDesignDataAPIHelper.buildResponseData(dbCtx);

		// ── Direct-C: aggregate().first() returns null → fetchHpccDoc fallback also null ─
		when(aggregateIterable.first()).thenReturn(null);
		ServiceHelperContext dcCtx = Mockito.mock(ServiceHelperContext.class);
		when(dcCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drSvc);
		when(dcCtx.getApplicationContext()).thenReturn(drAppCtx);
		HealthPlanDesignDataAPIHelper.buildResponseData(dcCtx);

		// ── Direct-D: empty TBA response list → empty plans result ───────────────
		TBAServiceCall emptyDrSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(new ArrayList<>()).when(emptyDrSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");
		ServiceHelperContext ddCtx = Mockito.mock(ServiceHelperContext.class);
		when(ddCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(emptyDrSvc);
		HealthPlanDesignDataAPIHelper.buildResponseData(ddCtx);

		// ── Direct-E: null appContext → getMongoCollection returns null ───────────
		ServiceHelperContext deCtx = Mockito.mock(ServiceHelperContext.class);
		when(deCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drSvc);
		when(deCtx.getApplicationContext()).thenReturn(null);
		HealthPlanDesignDataAPIHelper.buildResponseData(deCtx);

		// ── Direct-F: Integer value network fields ────────────────────────────────
		Document intNetFull = new Document();
		intNetFull.put("networkType", "in-network");
		intNetFull.put("coinsurancePercent", Integer.valueOf(30));
		intNetFull.put("copayAmount", Integer.valueOf(50));
		intNetFull.put("individualAnnualDeductibleAmount", Integer.valueOf(2000));
		intNetFull.put("singleAnnualDeductibleAmount", Integer.valueOf(1000));
		intNetFull.put("familyAnnualDeductibleAmount", Integer.valueOf(4000));
		intNetFull.put("individualOutOfPocketMaxAmount", Integer.valueOf(5000));
		intNetFull.put("singleOutOfPocketMaxAmount", Integer.valueOf(5000));
		intNetFull.put("familyOutOfPocketMaxAmount", Integer.valueOf(10000));
		intNetFull.put("individualAnnualLimit", Integer.valueOf(100000));
		intNetFull.put("familyAnnualLimit", Integer.valueOf(200000));
		intNetFull.put("lifeTimeLimit", Integer.valueOf(1000000));
		intNetFull.put("subscriberWellnessBenefit", Integer.valueOf(200));
		intNetFull.put("spouseWellnessBenefit", Integer.valueOf(100));
		intNetFull.put("childWellnessBenefit", Integer.valueOf(50));
		intNetFull.put("wellnessChildLimit", Integer.valueOf(10));
		intNetFull.put("hasPreventiveCare", true);
		intNetFull.put("serviceArray", buildServiceDocs(false));
		when(aggregateIterable.first()).thenReturn(buildHpccDoc("11241", intNetFull));
		ServiceHelperContext dfCtx = Mockito.mock(ServiceHelperContext.class);
		when(dfCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalSvc);
		when(dfCtx.getApplicationContext()).thenReturn(drAppCtx);
		HealthPlanDesignDataAPIHelper.buildResponseData(dfCtx);

		// ═══════════════════════════════════════════════════════════════════════
		// Direct calls with valid buildHpccRefId → exercises full HPCC fetch path,
		// network branches in buildOptionsList, extractPddNetworkDoc, mapNetwork,
		// isNetworkEligiblePlanType, getIdMappingForInternalIdAndClientId.
		//
		// MockedStatic<SessionTokenParserUtil> lets getBusinessDomainObject return
		// a controlled BusinessInstanceObject so buildHpccRefId succeeds and
		// fetchHpccDoc actually calls mongoCollection.aggregate().first().
		// ═══════════════════════════════════════════════════════════════════════

		// ── Shared setup for "valid refId" direct calls ────────────────────────

		// TBA_4X token: sourceSchemaName[6] = 'B' → TBA_4X
		PersonSessionToken tokenTba4x = new PersonSessionToken();
		tokenTba4x.setSessionId("participant");
		IdMapping idm4x = new IdMapping();
		idm4x.setPlatformType("TBA");
		idm4x.setPlatformInternalId("823530030");
		idm4x.setClientId("19941");
		idm4x.setSystemInstanceId(null);
		idm4x.setSourceSchemaName("T1PL030B");
		idm4x.setNormalizedClientId("19968");
		List<IdMapping> idMapList4x = new ArrayList<>();
		idMapList4x.add(idm4x);
		tokenTba4x.setIdMapping(idMapList4x);

		HttpServletRequest mockReq4x = Mockito.mock(HttpServletRequest.class);
		when(mockReq4x.getHeader("alightPersonSessionToken")).thenReturn(tokenTba4x.toJson());
		when(mockReq4x.getHeader("alightRequestHeader")).thenReturn(requestheader.toJson());

		// TBA_3X token: sourceSchemaName[6] = 'T' → TBA_3X
		PersonSessionToken tokenTba3x = new PersonSessionToken();
		tokenTba3x.setSessionId("participant");
		IdMapping idm3x = new IdMapping();
		idm3x.setPlatformType("TBA");
		idm3x.setPlatformInternalId("823530030");
		idm3x.setClientId("19941");
		idm3x.setSystemInstanceId(null);
		idm3x.setSourceSchemaName("T1PL03TB");  // char[6]='T' → TBA_3X
		idm3x.setNormalizedClientId("19968");
		List<IdMapping> idMapList3x = new ArrayList<>();
		idMapList3x.add(idm3x);
		tokenTba3x.setIdMapping(idMapList3x);

		HttpServletRequest mockReq3x = Mockito.mock(HttpServletRequest.class);
		when(mockReq3x.getHeader("alightPersonSessionToken")).thenReturn(tokenTba3x.toJson());
		when(mockReq3x.getHeader("alightRequestHeader")).thenReturn(requestheader.toJson());

		// Token where no IdMapping matches (platformType != TBA) → entry=null → NPE caught
		PersonSessionToken tokenNoTba = new PersonSessionToken();
		tokenNoTba.setSessionId("participant");
		IdMapping idmNoTba = new IdMapping();
		idmNoTba.setPlatformType("ORCA");
		idmNoTba.setPlatformInternalId("823530030");
		idmNoTba.setClientId("19941");
		idmNoTba.setSystemInstanceId(null);
		idmNoTba.setSourceSchemaName("T1PL030B");
		idmNoTba.setNormalizedClientId("19968");
		List<IdMapping> noTbaList = new ArrayList<>();
		noTbaList.add(idmNoTba);
		tokenNoTba.setIdMapping(noTbaList);

		HttpServletRequest mockReqNoTba = Mockito.mock(HttpServletRequest.class);
		when(mockReqNoTba.getHeader("alightPersonSessionToken")).thenReturn(tokenNoTba.toJson());
		when(mockReqNoTba.getHeader("alightRequestHeader")).thenReturn(requestheader.toJson());

		// Token with null idMapping list → getIdMappingForInternalIdAndClientId returns null
		PersonSessionToken tokenNullMap = new PersonSessionToken();
		tokenNullMap.setSessionId("participant");
		// idMapping not set → null
		HttpServletRequest mockReqNullMap = Mockito.mock(HttpServletRequest.class);
		when(mockReqNullMap.getHeader("alightPersonSessionToken")).thenReturn(tokenNullMap.toJson());
		when(mockReqNullMap.getHeader("alightRequestHeader")).thenReturn(requestheader.toJson());

		// Shared BusinessInstanceObject mock
		BusinessInstanceObject bizObj = Mockito.mock(BusinessInstanceObject.class);
		when(bizObj.getPlatformInternalId()).thenReturn("823530030");
		when(bizObj.getClientId()).thenReturn("19941");
		when(bizObj.getSystemInstanceId()).thenReturn(null);

		// Shared medical TBA response (plan type overridden per case)
		SAVVIPLANDESIGNDATAResponse drFull = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		drFull.getSv2uPlanArEntry(0).setSv2uPlanIdTx("3500");
		drFull.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("medical_plan");
		drFull.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uOptId("11241");
		drFull.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
		List<Object> drFullList = new ArrayList<>();
		drFullList.add(drFull);
		TBAServiceCall drFullSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(drFullList).when(drFullSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");

		// dental plan variant
		SAVVIPLANDESIGNDATAResponse drDentalFull = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		drDentalFull.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("dental_plan");
		drDentalFull.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		drDentalFull.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
		List<Object> drDentalFullList = new ArrayList<>();
		drDentalFullList.add(drDentalFull);
		TBAServiceCall drDentalFullSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(drDentalFullList).when(drDentalFullSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");

		// vision plan variant
		SAVVIPLANDESIGNDATAResponse drVisionFull = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		drVisionFull.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("vision_plan");
		drVisionFull.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		drVisionFull.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
		List<Object> drVisionFullList = new ArrayList<>();
		drVisionFullList.add(drVisionFull);
		TBAServiceCall drVisionFullSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(drVisionFullList).when(drVisionFullSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");

		// non-eligible plan type
		SAVVIPLANDESIGNDATAResponse drFsaFull = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		drFsaFull.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("fsa_plan");
		drFsaFull.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
		List<Object> drFsaFullList = new ArrayList<>();
		drFsaFullList.add(drFsaFull);
		TBAServiceCall drFsaFullSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(drFsaFullList).when(drFsaFullSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");

		// all-zeros compositePlanDesignId → guard rejects
		SAVVIPLANDESIGNDATAResponse drZeroFull = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		drZeroFull.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("medical_plan");
		drZeroFull.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("000000000");
		List<Object> drZeroFullList = new ArrayList<>();
		drZeroFullList.add(drZeroFull);
		TBAServiceCall drZeroFullSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(drZeroFullList).when(drZeroFullSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");

		// padded whitespace compositePlanDesignId → trimToNull → "11241"
		SAVVIPLANDESIGNDATAResponse drPadded = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		drPadded.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("dental_plan");
		drPadded.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		drPadded.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241   ");
		List<Object> drPaddedList = new ArrayList<>();
		drPaddedList.add(drPadded);
		TBAServiceCall drPaddedSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(drPaddedList).when(drPaddedSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");

		Document hpccFullDoc = buildHpccDoc("11241",
				buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, buildServiceDocs(false)));

		try (MockedStatic<SessionTokenParserUtil> mockedStpu =
				Mockito.mockStatic(SessionTokenParserUtil.class)) {
			mockedStpu.when(() -> SessionTokenParserUtil.getBusinessDomainObject(
					Mockito.anyString(), Mockito.anyString(), Mockito.eq("HM")))
					.thenReturn(bizObj);

			// ── Direct-G: medical_plan + HPCC network found → TBA overlay path ──────
			when(aggregateIterable.first()).thenReturn(hpccFullDoc);
			ServiceHelperContext dgCtx = Mockito.mock(ServiceHelperContext.class);
			when(dgCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drFullSvc);
			when(dgCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dgCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dgCtx);

			// ── Direct-H: dental_plan + HPCC network found → mapNetwork path ──────────
			when(aggregateIterable.first()).thenReturn(
					buildHpccDoc("11241", buildNetworkDoc("in-network", 10, 5.0, 500.0, false,
							buildServiceDocs(false))));
			ServiceHelperContext dhCtx = Mockito.mock(ServiceHelperContext.class);
			when(dhCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dhCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dhCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dhCtx);

			// ── Direct-I: vision_plan + HPCC network found → mapNetwork path ──────────
			when(aggregateIterable.first()).thenReturn(
					buildHpccDoc("11241", buildNetworkDoc("in-network", 15, 8.0, 300.0, false,
							buildServiceDocs(false))));
			ServiceHelperContext diCtx = Mockito.mock(ServiceHelperContext.class);
			when(diCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drVisionFullSvc);
			when(diCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(diCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(diCtx);

			// ── Direct-J: non-eligible plan type → isNetworkEligiblePlanType=false ─────
			when(aggregateIterable.first()).thenReturn(hpccFullDoc);
			ServiceHelperContext djCtx = Mockito.mock(ServiceHelperContext.class);
			when(djCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drFsaFullSvc);
			when(djCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(djCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(djCtx);

			// ── Direct-K: all-zeros compositePlanDesignId → guard rejects ────────────
			when(aggregateIterable.first()).thenReturn(hpccFullDoc);
			ServiceHelperContext dkCtx = Mockito.mock(ServiceHelperContext.class);
			when(dkCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drZeroFullSvc);
			when(dkCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dkCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dkCtx);

			// ── Direct-L: padded whitespace ID → trimToNull → "11241" → match ──────────
			when(aggregateIterable.first()).thenReturn(
					buildHpccDoc("11241", buildNetworkDoc("in-network", 10, 5.0, 500.0, false,
							buildServiceDocs(false))));
			ServiceHelperContext dlCtx = Mockito.mock(ServiceHelperContext.class);
			when(dlCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drPaddedSvc);
			when(dlCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dlCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dlCtx);

			// ── Direct-M: compositePlanDesignId not in optionArray → no networks ────────
			when(aggregateIterable.first()).thenReturn(buildHpccDoc("99999", networkDoc));
			ServiceHelperContext dmCtx = Mockito.mock(ServiceHelperContext.class);
			when(dmCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drFullSvc);
			when(dmCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dmCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dmCtx);

			// ── Direct-N: networkArray null in matched option → Optional.empty ──────────
			when(aggregateIterable.first()).thenReturn(buildHpccDoc("11241", null));
			ServiceHelperContext dnCtx = Mockito.mock(ServiceHelperContext.class);
			when(dnCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dnCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dnCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dnCtx);

			// ── Direct-O: pddProvisionsData absent → extractPddNetworkDoc returns empty ─
			when(aggregateIterable.first()).thenReturn(new Document());
			ServiceHelperContext doCtx = Mockito.mock(ServiceHelperContext.class);
			when(doCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drFullSvc);
			when(doCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(doCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(doCtx);

			// ── Direct-P: pddProvisionsData present but optionArray null ──────────────
			Document docNullOptArr2 = new Document();
			docNullOptArr2.put("pddProvisionsData", new Document());
			when(aggregateIterable.first()).thenReturn(docNullOptArr2);
			ServiceHelperContext dpCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drFullSvc);
			when(dpCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpCtx);

			// ── Direct-Q: fetchHpccDoc fallback path → primary null, fallback returns doc
			when(aggregateIterable.first())
					.thenReturn(null)       // primary call
					.thenReturn(hpccFullDoc);  // fallback call
			ServiceHelperContext dqCtx = Mockito.mock(ServiceHelperContext.class);
			when(dqCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drFullSvc);
			when(dqCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dqCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dqCtx);

			// ── Direct-R: TBA_3X sourceSystem path in buildHpccRefId ─────────────────
			when(aggregateIterable.first()).thenReturn(hpccFullDoc);
			ServiceHelperContext drCtx3 = Mockito.mock(ServiceHelperContext.class);
			when(drCtx3.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drFullSvc);
			when(drCtx3.get("httpServletRequest")).thenReturn(mockReq3x);
			when(drCtx3.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(drCtx3);

			// ── Direct-S: getIdMappingForInternalIdAndClientId — no TBA match ─────────
			// (platformType="ORCA" → loop finds no match → entry=null → NPE caught → refId=null)
			when(aggregateIterable.first()).thenReturn(hpccFullDoc);
			ServiceHelperContext dsCtx = Mockito.mock(ServiceHelperContext.class);
			when(dsCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drFullSvc);
			when(dsCtx.get("httpServletRequest")).thenReturn(mockReqNoTba);
			when(dsCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dsCtx);

			// ── Direct-T: getIdMappingForInternalIdAndClientId — null idMapping list ───
			// (idMapping=null → skips loop → returns null → entry NPE caught → refId=null)
			when(aggregateIterable.first()).thenReturn(hpccFullDoc);
			ServiceHelperContext dtCtx = Mockito.mock(ServiceHelperContext.class);
			when(dtCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drFullSvc);
			when(dtCtx.get("httpServletRequest")).thenReturn(mockReqNullMap);
			when(dtCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dtCtx);

			// ── Direct-U: dental plan + null serviceArray in network doc ─────────────
			when(aggregateIterable.first()).thenReturn(
					buildHpccDoc("11241", buildNetworkDoc("in-network", 10, 5.0, 500.0, false, null)));
			ServiceHelperContext duCtx = Mockito.mock(ServiceHelperContext.class);
			when(duCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(duCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(duCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(duCtx);

			// ── Direct-V: dental plan + null serviceAttributes in service ─────────────
			when(aggregateIterable.first()).thenReturn(
					buildHpccDoc("11241", buildNetworkDoc("in-network", 10, 5.0, 500.0, false,
							buildServiceDocs(true))));
			ServiceHelperContext dvCtx = Mockito.mock(ServiceHelperContext.class);
			when(dvCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dvCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dvCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dvCtx);

			// ── Direct-W: dental plan + Integer fields in networkDoc ──────────────────
			Document intDentalNetDoc = new Document();
			intDentalNetDoc.put("networkType", "in-network");
			intDentalNetDoc.put("coinsurancePercent", Integer.valueOf(15));
			intDentalNetDoc.put("copayAmount", Integer.valueOf(10));
			intDentalNetDoc.put("individualAnnualDeductibleAmount", Integer.valueOf(500));
			intDentalNetDoc.put("singleAnnualDeductibleAmount", Integer.valueOf(400));
			intDentalNetDoc.put("familyAnnualDeductibleAmount", Integer.valueOf(1000));
			intDentalNetDoc.put("individualOutOfPocketMaxAmount", Integer.valueOf(3000));
			intDentalNetDoc.put("singleOutOfPocketMaxAmount", Integer.valueOf(2500));
			intDentalNetDoc.put("familyOutOfPocketMaxAmount", Integer.valueOf(5000));
			intDentalNetDoc.put("individualAnnualLimit", Integer.valueOf(50000));
			intDentalNetDoc.put("familyAnnualLimit", Integer.valueOf(100000));
			intDentalNetDoc.put("lifeTimeLimit", Integer.valueOf(500000));
			intDentalNetDoc.put("subscriberWellnessBenefit", Integer.valueOf(200));
			intDentalNetDoc.put("spouseWellnessBenefit", Integer.valueOf(100));
			intDentalNetDoc.put("childWellnessBenefit", Integer.valueOf(50));
			intDentalNetDoc.put("wellnessChildLimit", Integer.valueOf(10));
			intDentalNetDoc.put("hasPreventiveCare", false);
			intDentalNetDoc.put("serviceArray", buildServiceDocs(false));
			when(aggregateIterable.first()).thenReturn(buildHpccDoc("11241", intDentalNetDoc));
			ServiceHelperContext dwCtx = Mockito.mock(ServiceHelperContext.class);
			when(dwCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dwCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dwCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dwCtx);

			// ── Direct-pddA: pddProvisionsData present but pddPlanDesigns null → empty ──
			// doc has "pddProvisionsData" but no "pddPlanDesigns" key → getList returns null → returns empty
			Document docNoPddDesigns = new Document();
			docNoPddDesigns.put("pddProvisionsData", new Document());
			when(aggregateIterable.first()).thenReturn(docNoPddDesigns);
			ServiceHelperContext dpaCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpaCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dpaCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpaCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpaCtx);

			// ── Direct-pddB: TBA effectiveBeginDate null → tbaDateStr null → no match ──
			SAVVIPLANDESIGNDATAResponse drNullDate = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
					.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
							SAVVIPLANDESIGNDATAResponse.class);
			drNullDate.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("dental_plan");
			drNullDate.getSv2uPlanArEntry(0).setSv2uEfbegdt(null);
			drNullDate.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("11241");
			List<Object> drNullDateList = new ArrayList<>();
			drNullDateList.add(drNullDate);
			TBAServiceCall drNullDateSvc = Mockito.mock(TBAServiceCall.class);
			Mockito.doReturn(drNullDateList).when(drNullDateSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");
			when(aggregateIterable.first()).thenReturn(buildHpccDocWithDate("11241",
					buildNetworkDoc("in-network", 10, 5.0, 500.0, false, buildServiceDocs(false)), "2025-01-01"));
			ServiceHelperContext dpbCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpbCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drNullDateSvc);
			when(dpbCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpbCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpbCtx);

			// ── Direct-pddC: TBA date before Mongo effectiveBeginDate → no match → empty ──
			// Mongo entry range "2026-01-01".."2299-12-31"; TBA date "2025-01-01" is before start → skip
			when(aggregateIterable.first()).thenReturn(buildHpccDocWithDate("11241",
					buildNetworkDoc("in-network", 10, 5.0, 500.0, false, buildServiceDocs(false)), "2026-01-01"));
			ServiceHelperContext dpcCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpcCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dpcCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpcCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpcCtx);

			// ── Direct-pddD: date range match but optionArray null → continue to next entry, none match → empty ──
			// pddPlanDesigns[0]: range matches TBA "2025-01-01", optionArray = null → continue
			Document pddDesignNullOpts = new Document();
			pddDesignNullOpts.put("effectiveBeginDate", "2025-01-01");
			pddDesignNullOpts.put("effectiveEndDate", "2299-12-31");
			pddDesignNullOpts.put("optionArray", null);
			List<Document> singleNullDesigns = new ArrayList<>();
			singleNullDesigns.add(pddDesignNullOpts);
			Document pddProvNullOpts = new Document();
			pddProvNullOpts.put("pddPlanDesigns", singleNullDesigns);
			Document docNullOptsThenMatch = new Document();
			docNullOptsThenMatch.put("pddProvisionsData", pddProvNullOpts);
			when(aggregateIterable.first()).thenReturn(docNullOptsThenMatch);
			ServiceHelperContext dpdCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpdCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dpdCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpdCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpdCtx);

			// ── Direct-pddE: two pddPlanDesigns entries; TBA date matches second → AE scenario ──
			// Entry 0: "2026-01-01".."2026-12-31" → TBA "2025-01-01" is before start → skip
			// Entry 1: "2025-01-01".."2299-12-31" + compositePlanDesignId "11241" → found
			Document optSkip = new Document();
			optSkip.put("compositePlanDesignId", "11241");
			optSkip.put("networkArray", new Document());
			List<Document> skipOptArr = new ArrayList<>();
			skipOptArr.add(optSkip);
			Document pddDesignWrongRange = new Document();
			pddDesignWrongRange.put("effectiveBeginDate", "2026-01-01");
			pddDesignWrongRange.put("effectiveEndDate", "2026-12-31");
			pddDesignWrongRange.put("optionArray", skipOptArr);
			Document optMatch = new Document();
			optMatch.put("compositePlanDesignId", "11241");
			optMatch.put("networkArray",
					buildNetworkDoc("in-network", 10, 5.0, 500.0, false, buildServiceDocs(false)));
			List<Document> multiOptArr = new ArrayList<>();
			multiOptArr.add(optMatch);
			Document pddDesignMatchRange = new Document();
			pddDesignMatchRange.put("effectiveBeginDate", "2025-01-01");
			pddDesignMatchRange.put("effectiveEndDate", "2299-12-31");
			pddDesignMatchRange.put("optionArray", multiOptArr);
			List<Document> aeDesigns = new ArrayList<>();
			aeDesigns.add(pddDesignWrongRange);
			aeDesigns.add(pddDesignMatchRange);
			Document pddProvMultiOpts = new Document();
			pddProvMultiOpts.put("pddPlanDesigns", aeDesigns);
			Document docMultiDates = new Document();
			docMultiDates.put("pddProvisionsData", pddProvMultiOpts);
			when(aggregateIterable.first()).thenReturn(docMultiDates);
			ServiceHelperContext dpeCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpeCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dpeCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpeCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpeCtx);

			// ── Direct-pddF: TBA date after Mongo effectiveEndDate → all entries skipped → empty ──
			// pddPlanDesigns[0]: "2024-01-01".."2024-12-31"; TBA "2025-01-01" is after end → skip
			Document pddDesignPastEnd = new Document();
			pddDesignPastEnd.put("effectiveBeginDate", "2024-01-01");
			pddDesignPastEnd.put("effectiveEndDate", "2024-12-31");
			pddDesignPastEnd.put("optionArray", null);
			List<Document> pastEndDesigns = new ArrayList<>();
			pastEndDesigns.add(pddDesignPastEnd);
			Document pddProvPastEnd = new Document();
			pddProvPastEnd.put("pddPlanDesigns", pastEndDesigns);
			Document docPastEnd = new Document();
			docPastEnd.put("pddProvisionsData", pddProvPastEnd);
			when(aggregateIterable.first()).thenReturn(docPastEnd);
			ServiceHelperContext dpfCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpfCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dpfCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpfCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpfCtx);

			// ── Direct-pddG: Mongo effectiveEndDate null → null check → entry skipped → returns empty ──
			Document pddDesignNullEnd = new Document();
			pddDesignNullEnd.put("effectiveBeginDate", "2025-01-01");
			// effectiveEndDate intentionally omitted → getString returns null → entry skipped
			pddDesignNullEnd.put("optionArray", null);
			List<Document> nullEndDesigns = new ArrayList<>();
			nullEndDesigns.add(pddDesignNullEnd);
			Document pddProvNullEnd = new Document();
			pddProvNullEnd.put("pddPlanDesigns", nullEndDesigns);
			Document docNullEnd = new Document();
			docNullEnd.put("pddProvisionsData", pddProvNullEnd);
			when(aggregateIterable.first()).thenReturn(docNullEnd);
			ServiceHelperContext dpgCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpgCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dpgCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpgCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpgCtx);

			// ── Direct-pddH: pddProvisionsData absent for dental → extractPddNetworkDoc Branch 1 ──
			// Document has no "pddProvisionsData" key → get() returns null → Optional.empty()
			when(aggregateIterable.first()).thenReturn(new Document());
			ServiceHelperContext dphCtx = Mockito.mock(ServiceHelperContext.class);
			when(dphCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dphCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dphCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dphCtx);

			// ── Direct-pddI: pddPlanDesigns empty list → loop not entered → returns empty ──
			Document pddProvEmpty = new Document();
			pddProvEmpty.put("pddPlanDesigns", new ArrayList<>());
			Document docEmptyDesigns = new Document();
			docEmptyDesigns.put("pddProvisionsData", pddProvEmpty);
			when(aggregateIterable.first()).thenReturn(docEmptyDesigns);
			ServiceHelperContext dpiCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpiCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dpiCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpiCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpiCtx);

			// ── Direct-pddJ: mongoBeginStr null → OR short-circuit → entry skipped → returns empty ──
			// effectiveBeginDate key absent → getString returns null → `mongoBeginStr == null` → continue
			Document pddDesignNullBegin = new Document();
			// "effectiveBeginDate" intentionally omitted → null → short-circuit OR → continue
			pddDesignNullBegin.put("effectiveEndDate", "2299-12-31");
			pddDesignNullBegin.put("optionArray", null);
			List<Document> nullBeginDesigns = new ArrayList<>();
			nullBeginDesigns.add(pddDesignNullBegin);
			Document pddProvNullBegin = new Document();
			pddProvNullBegin.put("pddPlanDesigns", nullBeginDesigns);
			Document docNullBegin = new Document();
			docNullBegin.put("pddProvisionsData", pddProvNullBegin);
			when(aggregateIterable.first()).thenReturn(docNullBegin);
			ServiceHelperContext dpjCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpjCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dpjCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpjCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpjCtx);

			// ── Direct-pddK: malformed date string → DateTimeParseException caught → continue → returns empty ──
			Document pddDesignBadDate = new Document();
			pddDesignBadDate.put("effectiveBeginDate", "not-a-date");
			pddDesignBadDate.put("effectiveEndDate", "2299-12-31");
			pddDesignBadDate.put("optionArray", null);
			List<Document> badDateDesigns = new ArrayList<>();
			badDateDesigns.add(pddDesignBadDate);
			Document pddProvBadDate = new Document();
			pddProvBadDate.put("pddPlanDesigns", badDateDesigns);
			Document docBadDate = new Document();
			docBadDate.put("pddProvisionsData", pddProvBadDate);
			when(aggregateIterable.first()).thenReturn(docBadDate);
			ServiceHelperContext dpkCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpkCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dpkCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpkCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpkCtx);

			// ── Direct-pddL: range matches, optionArray not null, ID not found → falls through → empty ──
			// TBA "2025-01-01" within "2025-01-01".."2299-12-31"; optionArray has "99999"+"88888",
			// TBA wants "11241" → no match in either → loop exhausted → returns empty
			Document optNoMatch1 = new Document();
			optNoMatch1.put("compositePlanDesignId", "99999");
			optNoMatch1.put("networkArray", new Document());
			Document optNoMatch2 = new Document();
			optNoMatch2.put("compositePlanDesignId", "88888");
			optNoMatch2.put("networkArray", new Document());
			List<Document> noMatchOptArr = new ArrayList<>();
			noMatchOptArr.add(optNoMatch1);
			noMatchOptArr.add(optNoMatch2);
			Document pddDesignIdMiss = new Document();
			pddDesignIdMiss.put("effectiveBeginDate", "2025-01-01");
			pddDesignIdMiss.put("effectiveEndDate", "2299-12-31");
			pddDesignIdMiss.put("optionArray", noMatchOptArr);
			List<Document> idMissDesigns = new ArrayList<>();
			idMissDesigns.add(pddDesignIdMiss);
			Document pddProvIdMiss = new Document();
			pddProvIdMiss.put("pddPlanDesigns", idMissDesigns);
			Document docIdMiss = new Document();
			docIdMiss.put("pddProvisionsData", pddProvIdMiss);
			when(aggregateIterable.first()).thenReturn(docIdMiss);
			ServiceHelperContext dplCtx = Mockito.mock(ServiceHelperContext.class);
			when(dplCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drDentalFullSvc);
			when(dplCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dplCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dplCtx);

			// ── Direct-pddM: whitespace-only compositePlanDesignId → trimToNull → null → guard skips ──
			// buildOptionsList: trimToNull("   ") = null → `currentCompositePlanDesignId != null` = false → no lookup
			SAVVIPLANDESIGNDATAResponse drWhitespaceId = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
					.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
							SAVVIPLANDESIGNDATAResponse.class);
			drWhitespaceId.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("dental_plan");
			drWhitespaceId.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
			drWhitespaceId.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uCmpsPldsId("   ");
			List<Object> drWhitespaceIdList = new ArrayList<>();
			drWhitespaceIdList.add(drWhitespaceId);
			TBAServiceCall drWhitespaceIdSvc = Mockito.mock(TBAServiceCall.class);
			Mockito.doReturn(drWhitespaceIdList).when(drWhitespaceIdSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");
			when(aggregateIterable.first()).thenReturn(hpccFullDoc);
			ServiceHelperContext dpmCtx = Mockito.mock(ServiceHelperContext.class);
			when(dpmCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drWhitespaceIdSvc);
			when(dpmCtx.get("httpServletRequest")).thenReturn(mockReq4x);
			when(dpmCtx.getApplicationContext()).thenReturn(drAppCtx);
			HealthPlanDesignDataAPIHelper.buildResponseData(dpmCtx);
		}

		// ═══════════════════════════════════════════════════════════════════════
		// Direct-X: parseAttributeValue branch coverage via TBA attribute data
		// medical_plan → buildNetworksFromTBA → parseAttributeValue per attribute,
		// covering: number(int/double/fallback), percentage(int/double/fallback),
		// currency(int/double/fallback), boolean(true/Y/false/N/unrecognised),
		// string, null fieldType, null value, blank value, unknown type
		// ═══════════════════════════════════════════════════════════════════════
		SAVVIPLANDESIGNDATAResponse dxResp = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		dxResp.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("medical_plan");

		PlandesigndataSv2uNtwrArItem dxNetwr = new PlandesigndataSv2uNtwrArItem();
		dxNetwr.setSv2uNtwrTypeTx("in-network");

		// Service 1: number type — integer, decimal, unparseable
		PlandesigndataSv2uSvArItem dxSv1 = new PlandesigndataSv2uSvArItem();
		dxSv1.setSv2uSvTypeTx("PrimaryCareCopay");
		PlandesigndataSv2uSvAtrbArItem dxA1a = new PlandesigndataSv2uSvAtrbArItem();
		dxA1a.setSv2uSvAtrbFldType("number"); dxA1a.setSv2uSvAtrbVl("42");
		dxSv1.addSv2uSvAtrbArEntry(dxA1a);
		PlandesigndataSv2uSvAtrbArItem dxA1b = new PlandesigndataSv2uSvAtrbArItem();
		dxA1b.setSv2uSvAtrbFldType("number"); dxA1b.setSv2uSvAtrbVl("10.5");
		dxSv1.addSv2uSvAtrbArEntry(dxA1b);
		PlandesigndataSv2uSvAtrbArItem dxA1c = new PlandesigndataSv2uSvAtrbArItem();
		dxA1c.setSv2uSvAtrbFldType("number"); dxA1c.setSv2uSvAtrbVl("N/A");
		dxSv1.addSv2uSvAtrbArEntry(dxA1c);
		dxNetwr.addSv2uSvArEntry(dxSv1);

		// Service 2: percentage type — integer, decimal, unparseable
		PlandesigndataSv2uSvArItem dxSv2 = new PlandesigndataSv2uSvArItem();
		PlandesigndataSv2uSvAtrbArItem dxA2a = new PlandesigndataSv2uSvAtrbArItem();
		dxA2a.setSv2uSvAtrbFldType("percentage"); dxA2a.setSv2uSvAtrbVl("20");
		dxSv2.addSv2uSvAtrbArEntry(dxA2a);
		PlandesigndataSv2uSvAtrbArItem dxA2b = new PlandesigndataSv2uSvAtrbArItem();
		dxA2b.setSv2uSvAtrbFldType("percentage"); dxA2b.setSv2uSvAtrbVl("12.5");
		dxSv2.addSv2uSvAtrbArEntry(dxA2b);
		PlandesigndataSv2uSvAtrbArItem dxA2c = new PlandesigndataSv2uSvAtrbArItem();
		dxA2c.setSv2uSvAtrbFldType("percentage"); dxA2c.setSv2uSvAtrbVl("unknown");
		dxSv2.addSv2uSvAtrbArEntry(dxA2c);
		dxNetwr.addSv2uSvArEntry(dxSv2);

		// Service 3: currency type — integer, decimal, unparseable
		PlandesigndataSv2uSvArItem dxSv3 = new PlandesigndataSv2uSvArItem();
		PlandesigndataSv2uSvAtrbArItem dxA3a = new PlandesigndataSv2uSvAtrbArItem();
		dxA3a.setSv2uSvAtrbFldType("currency"); dxA3a.setSv2uSvAtrbVl("500");
		dxSv3.addSv2uSvAtrbArEntry(dxA3a);
		PlandesigndataSv2uSvAtrbArItem dxA3b = new PlandesigndataSv2uSvAtrbArItem();
		dxA3b.setSv2uSvAtrbFldType("currency"); dxA3b.setSv2uSvAtrbVl("99.99");
		dxSv3.addSv2uSvAtrbArEntry(dxA3b);
		PlandesigndataSv2uSvAtrbArItem dxA3c = new PlandesigndataSv2uSvAtrbArItem();
		dxA3c.setSv2uSvAtrbFldType("currency"); dxA3c.setSv2uSvAtrbVl("free");
		dxSv3.addSv2uSvAtrbArEntry(dxA3c);
		dxNetwr.addSv2uSvArEntry(dxSv3);

		// Service 4: boolean type — true / Y / false / N / unrecognised
		PlandesigndataSv2uSvArItem dxSv4 = new PlandesigndataSv2uSvArItem();
		PlandesigndataSv2uSvAtrbArItem dxA4a = new PlandesigndataSv2uSvAtrbArItem();
		dxA4a.setSv2uSvAtrbFldType("boolean"); dxA4a.setSv2uSvAtrbVl("true");
		dxSv4.addSv2uSvAtrbArEntry(dxA4a);
		PlandesigndataSv2uSvAtrbArItem dxA4b = new PlandesigndataSv2uSvAtrbArItem();
		dxA4b.setSv2uSvAtrbFldType("boolean"); dxA4b.setSv2uSvAtrbVl("Y");
		dxSv4.addSv2uSvAtrbArEntry(dxA4b);
		PlandesigndataSv2uSvAtrbArItem dxA4c = new PlandesigndataSv2uSvAtrbArItem();
		dxA4c.setSv2uSvAtrbFldType("boolean"); dxA4c.setSv2uSvAtrbVl("false");
		dxSv4.addSv2uSvAtrbArEntry(dxA4c);
		PlandesigndataSv2uSvAtrbArItem dxA4d = new PlandesigndataSv2uSvAtrbArItem();
		dxA4d.setSv2uSvAtrbFldType("boolean"); dxA4d.setSv2uSvAtrbVl("N");
		dxSv4.addSv2uSvAtrbArEntry(dxA4d);
		PlandesigndataSv2uSvAtrbArItem dxA4e = new PlandesigndataSv2uSvAtrbArItem();
		dxA4e.setSv2uSvAtrbFldType("boolean"); dxA4e.setSv2uSvAtrbVl("maybe");
		dxSv4.addSv2uSvAtrbArEntry(dxA4e);
		dxNetwr.addSv2uSvArEntry(dxSv4);

		// Service 5: string type, null fieldType, null value, blank value, unknown type
		PlandesigndataSv2uSvArItem dxSv5 = new PlandesigndataSv2uSvArItem();
		PlandesigndataSv2uSvAtrbArItem dxA5a = new PlandesigndataSv2uSvAtrbArItem();
		dxA5a.setSv2uSvAtrbFldType("string"); dxA5a.setSv2uSvAtrbVl("PPO");      // "string" type
		dxSv5.addSv2uSvAtrbArEntry(dxA5a);
		PlandesigndataSv2uSvAtrbArItem dxA5b = new PlandesigndataSv2uSvAtrbArItem();
		dxA5b.setSv2uSvAtrbFldType(null); dxA5b.setSv2uSvAtrbVl("hello");         // null fieldType → String
		dxSv5.addSv2uSvAtrbArEntry(dxA5b);
		PlandesigndataSv2uSvAtrbArItem dxA5c = new PlandesigndataSv2uSvAtrbArItem();
		dxA5c.setSv2uSvAtrbFldType("number"); dxA5c.setSv2uSvAtrbVl(null);        // null value → null
		dxSv5.addSv2uSvAtrbArEntry(dxA5c);
		PlandesigndataSv2uSvAtrbArItem dxA5d = new PlandesigndataSv2uSvAtrbArItem();
		dxA5d.setSv2uSvAtrbFldType("percentage"); dxA5d.setSv2uSvAtrbVl("   ");  // blank value → null
		dxSv5.addSv2uSvAtrbArEntry(dxA5d);
		PlandesigndataSv2uSvAtrbArItem dxA5e = new PlandesigndataSv2uSvAtrbArItem();
		dxA5e.setSv2uSvAtrbFldType("customType"); dxA5e.setSv2uSvAtrbVl("xyz");  // unknown type → String fallback
		dxSv5.addSv2uSvAtrbArEntry(dxA5e);
		// default branch: "string" type with boolean-looking values → Boolean (new infer logic)
		PlandesigndataSv2uSvAtrbArItem dxA5f = new PlandesigndataSv2uSvAtrbArItem();
		dxA5f.setSv2uSvAtrbFldType("string"); dxA5f.setSv2uSvAtrbVl("true");     // default → Boolean.TRUE
		dxSv5.addSv2uSvAtrbArEntry(dxA5f);
		PlandesigndataSv2uSvAtrbArItem dxA5g = new PlandesigndataSv2uSvAtrbArItem();
		dxA5g.setSv2uSvAtrbFldType("string"); dxA5g.setSv2uSvAtrbVl("Y");        // default → Boolean.TRUE
		dxSv5.addSv2uSvAtrbArEntry(dxA5g);
		PlandesigndataSv2uSvAtrbArItem dxA5h = new PlandesigndataSv2uSvAtrbArItem();
		dxA5h.setSv2uSvAtrbFldType("string"); dxA5h.setSv2uSvAtrbVl("false");    // default → Boolean.FALSE
		dxSv5.addSv2uSvAtrbArEntry(dxA5h);
		PlandesigndataSv2uSvAtrbArItem dxA5i = new PlandesigndataSv2uSvAtrbArItem();
		dxA5i.setSv2uSvAtrbFldType("string"); dxA5i.setSv2uSvAtrbVl("N");        // default → Boolean.FALSE
		dxSv5.addSv2uSvAtrbArEntry(dxA5i);
		// default branch: "string" type with numeric values → Integer / Double
		PlandesigndataSv2uSvAtrbArItem dxA5j = new PlandesigndataSv2uSvAtrbArItem();
		dxA5j.setSv2uSvAtrbFldType("string"); dxA5j.setSv2uSvAtrbVl("42");       // default → Integer
		dxSv5.addSv2uSvAtrbArEntry(dxA5j);
		PlandesigndataSv2uSvAtrbArItem dxA5k = new PlandesigndataSv2uSvAtrbArItem();
		dxA5k.setSv2uSvAtrbFldType("string"); dxA5k.setSv2uSvAtrbVl("10.5");     // default → Double
		dxSv5.addSv2uSvAtrbArEntry(dxA5k);
		dxNetwr.addSv2uSvArEntry(dxSv5);

		List<PlandesigndataSv2uNtwrArItem> dxNtwrList = new ArrayList<>();
		dxNtwrList.add(dxNetwr);
		dxResp.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uNtwrAr(dxNtwrList);

		List<Object> dxList = new ArrayList<>();
		dxList.add(dxResp);
		TBAServiceCall dxSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(dxList).when(dxSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");
		ServiceHelperContext dxCtx = Mockito.mock(ServiceHelperContext.class);
		when(dxCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(dxSvc);
		HealthPlanDesignDataAPIHelper.buildResponseData(dxCtx);
	}


	@Test
	public void testHealthPlanDesignDataGETLegacy() throws Exception {

		loadWireMock();

		List<Object> list = new ArrayList<>();  // compatibility stub
		TBAServiceCall tBAServiceCall = Mockito.mock(TBAServiceCall.class);
		org.springframework.context.ApplicationContext appContext =
				Mockito.mock(org.springframework.context.ApplicationContext.class);
		org.springframework.core.env.Environment env =
				Mockito.mock(org.springframework.core.env.Environment.class);

		// ── HPCC base document ──────────────────────────────────────────────────
		List<Document> hpccNets = new ArrayList<>();
		hpccNets.add(buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, buildServiceDocs(false)));
		hpccNets.add(buildNetworkDoc("out-of-network", 40, 50.0, 3000.0, false, buildServiceDocs(false)));
		Document mockHpccDoc = buildHpccDoc("Medical", "11241", hpccNets);

		// ── MEE document (same networkType → triggers overlayNetworkFields) ────
		List<Document> meeNets = new ArrayList<>();
		Document meeNet = new Document();
		meeNet.put("networkType", "in-network");
		meeNet.put("coinsurancePercent", 50);       // overrides HPCC value 20
		meeNet.put("copayAmount", 30.0);
		meeNet.put("individualAnnualDeductibleAmount", 2000.0);
		meeNet.put("hasPreventiveCare", true);
		// MEE service overlaps one serviceType and adds a new one
		List<Document> meeServiceDocs = new ArrayList<>();
		Document meeService1 = new Document();
		meeService1.put("serviceType", "office-visit");           // overlaps HPCC
		meeService1.put("dataElementId", "MEE-SVC001");
		List<Document> meeAttrs = new ArrayList<>();
		Document meeAttr = new Document();
		meeAttr.put("attributeName", "copayment");
		meeAttr.put("attributeValue", 30.0);
		meeAttr.put("attributeType", "currency");
		meeAttrs.add(meeAttr);
		meeService1.put("serviceAttributes", meeAttrs);
		meeServiceDocs.add(meeService1);
		Document meeService2 = new Document();
		meeService2.put("serviceType", "specialist-visit");       // MEE-only service
		meeService2.put("dataElementId", "MEE-SVC002");
		meeService2.put("serviceAttributes", null);
		meeServiceDocs.add(meeService2);
		meeNet.put("serviceArray", meeServiceDocs);
		// Add a MEE-only networkType to cover the "MEE-only network" branch
		Document meeOnlyNet = new Document();
		meeOnlyNet.put("networkType", "out-of-area");
		meeOnlyNet.put("coinsurancePercent", 60);
		meeOnlyNet.put("serviceArray", new ArrayList<Document>());
		meeNets.add(meeNet);
		meeNets.add(meeOnlyNet);
		Document mockMeeDoc = buildMeeDoc("Medical", "11241", meeNets);

		// ── Case 1: medical plan with both HPCC + MEE → mergeNetworks + overlayNetworkFields ──
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, mockHpccDoc, mockMeeDoc);

		// ── Case 2: medical plan, MEE returns null → HPCC-only path ──────────
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, mockHpccDoc, null);

		// ── Case 3: medical plan, both docs null → empty networks ─────────────
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, null, null);

		// ── Case 4: medical plan, HPCC has empty networks, MEE has data → MEE-only ──
		Document hpccEmptyNets = buildHpccDoc("Medical", "11241", new ArrayList<>());
		List<Document> meeOnlyNets = new ArrayList<>();
		meeOnlyNets.add(buildNetworkDoc("in-network", 30, 10.0, 500.0, true, buildServiceDocs(false)));
		Document meeOnlyDoc = buildMeeDoc("Medical", "11241", meeOnlyNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccEmptyNets, meeOnlyDoc);

		// ── Case 5: medical plan, MEE has empty networks → HPCC-only ──────────
		Document meeEmptyNets = buildMeeDoc("Medical", "11241", new ArrayList<>());
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, mockHpccDoc, meeEmptyNets);

		// ── Case 6: non-medical plan → isMedical=false, MEE not fetched ───────
		SAVVIPLANDESIGNDATAResponse dentalResponse = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		dentalResponse.getSv2uPlanArEntry(0).setSv2uPlanIdTx("4000");
		dentalResponse.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("dental_plan");
		dentalResponse.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		dentalResponse.getSv2uPlanArEntry(0).setSv2uEfenddt(LocalDate.parse("2025-12-31"));
		dentalResponse.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uOptId("11241");
		List<Object> dentalList = new ArrayList<>();
		dentalList.add(dentalResponse);
		List<Document> dentalNets = new ArrayList<>();
		dentalNets.add(buildNetworkDoc("in-network", 15, 10.0, 500.0, false, buildServiceDocs(false)));
		Document dentalHpccDoc = buildHpccDoc("Dental", "11241", dentalNets);
		// For non-medical, aggregate is called only once (HPCC only); pass null as meeDoc placeholder
		runHealthPlanDesignDataRequest(tBAServiceCall, dentalList, appContext, env, dentalHpccDoc, null);

		// ── Case 7: null serviceArray in HPCC network ─────────────────────────
		List<Document> nullServiceNets = new ArrayList<>();
		nullServiceNets.add(buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, null));
		Document hpccNullService = buildHpccDoc("Medical", "11241", nullServiceNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccNullService, null);

		// ── Case 8: null serviceAttributes in service ─────────────────────────
		List<Document> nullAttrNets = new ArrayList<>();
		nullAttrNets.add(buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, buildServiceDocs(true)));
		Document hpccNullAttr = buildHpccDoc("Medical", "11241", nullAttrNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccNullAttr, null);

		// ── Case 9: Integer values in MongoDB (getDoubleValue Integer branch) ──
		List<Document> integerNets = new ArrayList<>();
		Document intNet = new Document();
		intNet.put("networkType", "in-network");
		intNet.put("coinsurancePercent", Integer.valueOf(30));
		intNet.put("copayAmount", Integer.valueOf(50));
		intNet.put("individualAnnualDeductibleAmount", Integer.valueOf(2000));
		intNet.put("hasPreventiveCare", true);
		intNet.put("serviceArray", new ArrayList<Document>());
		integerNets.add(intNet);
		Document hpccIntegerDoc = buildHpccDoc("Medical", "11241", integerNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccIntegerDoc, null);

		// ── Case 10: empty networkArray in option ─────────────────────────────
		Document hpccEmptyNetwork = buildHpccDoc("Medical", "11241", new ArrayList<>());
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccEmptyNetwork, null);

		// ── Case 11: null provisions list in document ─────────────────────────
		Document docNullProvisions = new Document();
		docNullProvisions.put("healthManagementPlanChoiceReferenceId", HPCC_REF_ID);
		docNullProvisions.put("hpccProvisions", null);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, docNullProvisions, null);

		// ── Case 12: planType mismatch (no matching provision found) ──────────
		Document hpccMismatchPlan = buildHpccDoc("Dental", "11241", new ArrayList<>());
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccMismatchPlan, null);

		// ── Case 13: null options array inside provision ──────────────────────
		Document docNullOptions = new Document();
		docNullOptions.put("healthManagementPlanChoiceReferenceId", HPCC_REF_ID);
		List<Document> provNullOpts = new ArrayList<>();
		Document provNullOptsEntry = new Document();
		provNullOptsEntry.put("planId", "3500");
		provNullOptsEntry.put("options", null);
		provNullOpts.add(provNullOptsEntry);
		docNullOptions.put("hpccProvisions", provNullOpts);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, docNullOptions, null);

		// ── Case 14: optionId mismatch ────────────────────────────────────────
		Document hpccMismatchOption = buildHpccDoc("Medical", "99999", new ArrayList<>());
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccMismatchOption, null);

		// ── Case 15: networkArray value is null inside matched option ─────────
		Document docNullNetworkArray = new Document();
		docNullNetworkArray.put("healthManagementPlanChoiceReferenceId", HPCC_REF_ID);
		List<Document> provNullNet = new ArrayList<>();
		Document provNullNetEntry = new Document();
		provNullNetEntry.put("planId", "3500");
		List<Document> optArrNullNet = new ArrayList<>();
		Document optNullNet = new Document();
		optNullNet.put("optionId", "11241");
		optNullNet.put("networkArray", null);
		optArrNullNet.add(optNullNet);
		provNullNetEntry.put("options", optArrNullNet);
		provNullNet.add(provNullNetEntry);
		docNullNetworkArray.put("hpccProvisions", provNullNet);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, docNullNetworkArray, null);

		// ── Case 16: zero plan count ──────────────────────────────────────────
		SAVVIPLANDESIGNDATAResponse emptyPlanResponse = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		emptyPlanResponse.setSv2uPlanArCt(0);
		List<Object> emptyPlanList = new ArrayList<>();
		emptyPlanList.add(emptyPlanResponse);
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
					});) {
				Mockito.doReturn(emptyPlanList).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 17: empty TBA response list ─────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
					});) {
				Mockito.doReturn(new ArrayList<>()).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 18: null appContext → getMongoCollection returns null ────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(null);
					});) {
				Mockito.doReturn(list).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 19: null Environment ─────────────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(appContext);
						when(appContext.getBean(MongoClient.class)).thenReturn(mongoClient);
						when(appContext.getEnvironment()).thenReturn(null);
					});) {
				Mockito.doReturn(list).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 20: null MongoClient ─────────────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(appContext);
						when(appContext.getBean(MongoClient.class)).thenReturn(null);
						when(appContext.getEnvironment()).thenReturn(env);
					});) {
				Mockito.doReturn(list).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 21: null dbName ──────────────────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(appContext);
						when(appContext.getBean(MongoClient.class)).thenReturn(mongoClient);
						when(appContext.getEnvironment()).thenReturn(env);
						when(env.getProperty("app.udp.db")).thenReturn(null);
						when(env.getProperty("app.udp.provision-collection-name")).thenReturn("test-collection");
					});) {
				Mockito.doReturn(list).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 22: null collectionName ─────────────────────────────────────
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedCtx = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						when(mock.getApplicationContext()).thenReturn(appContext);
						when(appContext.getBean(MongoClient.class)).thenReturn(mongoClient);
						when(appContext.getEnvironment()).thenReturn(env);
						when(env.getProperty("app.udp.db")).thenReturn("test-db");
						when(env.getProperty("app.udp.provision-collection-name")).thenReturn(null);
					});) {
				Mockito.doReturn(list).when(tBAServiceCall).getSubServiceResponse("SAVVIPLANDESIGNDATA");
				this.mockMvc.perform(MockMvcRequestBuilders.get("/healthPlanDesignData")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson()))
						.andExpect(status().isOk()).andReturn();
			}
		}

		// ── Case 23: HPCC has HPCC-only networkType not in MEE → included as-is ──
		List<Document> hpccWithExtraNets = new ArrayList<>();
		hpccWithExtraNets.add(buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, buildServiceDocs(false)));
		hpccWithExtraNets.add(buildNetworkDoc("hpcc-only-network", 10, 5.0, 200.0, true, buildServiceDocs(false)));
		Document hpccWithExtraDoc = buildHpccDoc("Medical", "11241", hpccWithExtraNets);
		List<Document> meeWithPartialNets = new ArrayList<>();
		meeWithPartialNets.add(buildNetworkDoc("in-network", 50, 30.0, 2000.0, true, buildServiceDocs(false)));
		Document meeWithPartialDoc = buildMeeDoc("Medical", "11241", meeWithPartialNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccWithExtraDoc, meeWithPartialDoc);

		// ── Case 24: mergeServiceAttributes — shared attr names (overlay) + HPCC-only attr ──
		List<Document> overlayServiceDocs = new ArrayList<>();
		Document overlayService = new Document();
		overlayService.put("serviceType", "office-visit");
		overlayService.put("dataElementId", "SVC001");
		List<Document> hpccAttrs = new ArrayList<>();
		Document hpccAttr1 = new Document();
		hpccAttr1.put("attributeName", "copayment");
		hpccAttr1.put("attributeValue", 25.0);
		hpccAttr1.put("attributeType", "currency");
		hpccAttrs.add(hpccAttr1);
		Document hpccAttr2 = new Document();
		hpccAttr2.put("attributeName", "hpcc-only-attr");
		hpccAttr2.put("attributeValue", 99.0);
		hpccAttr2.put("attributeType", "currency");
		hpccAttrs.add(hpccAttr2);
		overlayService.put("serviceAttributes", hpccAttrs);
		overlayServiceDocs.add(overlayService);
		List<Document> overlayNets = new ArrayList<>();
		overlayNets.add(buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, overlayServiceDocs));
		Document hpccOverlayDoc = buildHpccDoc("Medical", "11241", overlayNets);

		List<Document> meeOverlayServiceDocs = new ArrayList<>();
		Document meeOverlayService = new Document();
		meeOverlayService.put("serviceType", "office-visit");
		meeOverlayService.put("dataElementId", "MEE-SVC001");
		List<Document> meeAttrsList = new ArrayList<>();
		Document meeAttr1 = new Document();
		meeAttr1.put("attributeName", "copayment");
		meeAttr1.put("attributeValue", 30.0);
		meeAttr1.put("attributeType", "currency");
		meeAttrsList.add(meeAttr1);
		Document meeAttr2 = new Document();
		meeAttr2.put("attributeName", "mee-only-attr");
		meeAttr2.put("attributeValue", true);
		meeAttr2.put("attributeType", "boolean");
		meeAttrsList.add(meeAttr2);
		meeOverlayService.put("serviceAttributes", meeAttrsList);
		meeOverlayServiceDocs.add(meeOverlayService);
		List<Document> meeOverlayNets = new ArrayList<>();
		meeOverlayNets.add(buildNetworkDoc("in-network", 50, 30.0, 2000.0, true, meeOverlayServiceDocs));
		Document meeOverlayDoc = buildMeeDoc("Medical", "11241", meeOverlayNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccOverlayDoc, meeOverlayDoc);

		// ── Case 25: wrong top-level key (no "hpccProvisions") → no networks ─────
		Document docLegacyProvisions = new Document();
		docLegacyProvisions.put("healthManagementPlanChoiceReferenceId", HPCC_REF_ID);
		List<Document> legacyProvs = new ArrayList<>();
		Document legacyProv = new Document();
		legacyProv.put("planId", "3500");
		List<Document> legacyOptArr = new ArrayList<>();
		Document legacyOpt = new Document();
		legacyOpt.put("optionId", "11241");
		legacyOpt.put("networkArray", new ArrayList<Document>());
		legacyOptArr.add(legacyOpt);
		legacyProv.put("optionArray", legacyOptArr);
		legacyProvs.add(legacyProv);
		docLegacyProvisions.put("provisions", legacyProvs);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, docLegacyProvisions, null);

		// ── Case 26: correct "options" key inside provision → option found, empty networks ──
		Document docLegacyOptions = new Document();
		docLegacyOptions.put("healthManagementPlanChoiceReferenceId", HPCC_REF_ID);
		List<Document> legacyOptProvs = new ArrayList<>();
		Document legacyOptProv = new Document();
		legacyOptProv.put("planId", "3500");
		List<Document> legacyOptionsArr = new ArrayList<>();
		Document legacyOptionEntry = new Document();
		legacyOptionEntry.put("optionId", "11241");
		legacyOptionEntry.put("networkArray", new ArrayList<Document>());
		legacyOptionsArr.add(legacyOptionEntry);
		legacyOptProv.put("options", legacyOptionsArr); // old key
		legacyOptProvs.add(legacyOptProv);
		docLegacyOptions.put("hpccProvisions", legacyOptProvs);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, docLegacyOptions, null);

		// ── Case 27: wrong "networks" key instead of "networkArray" → null returned ─
		Document docLegacyNetworks = new Document();
		docLegacyNetworks.put("healthManagementPlanChoiceReferenceId", HPCC_REF_ID);
		List<Document> legacyNetProvs = new ArrayList<>();
		Document legacyNetProv = new Document();
		legacyNetProv.put("planId", "3500");
		List<Document> legacyNetOptArr = new ArrayList<>();
		Document legacyNetOpt = new Document();
		legacyNetOpt.put("optionId", "11241");
		// Wrong key "networks" instead of "networkArray" → getList returns null → graceful
		List<Document> legacyNetworkList = new ArrayList<>();
		legacyNetworkList.add(buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, buildServiceDocs(false)));
		legacyNetOpt.put("networks", legacyNetworkList);
		legacyNetOptArr.add(legacyNetOpt);
		legacyNetProv.put("options", legacyNetOptArr);
		legacyNetProvs.add(legacyNetProv);
		docLegacyNetworks.put("hpccProvisions", legacyNetProvs);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, docLegacyNetworks, null);

		// ── Case 28: "familityAnnualLimit" typo fallback in mapNetworkArray ──────
		List<Document> familityNets = new ArrayList<>();
		Document familityNet = new Document();
		familityNet.put("networkType", "in-network");
		familityNet.put("coinsurancePercent", 20);
		// Use typo key instead of "familyAnnualLimit"
		familityNet.put("familityAnnualLimit", 5000.0);
		// Use typo key instead of "childWellnessBenefit"
		familityNet.put("childrWellnessBenefit", 200.0);
		familityNet.put("hasPreventiveCare", false);
		familityNet.put("serviceArray", new ArrayList<Document>());
		familityNets.add(familityNet);
		Document hpccFamilityDoc = buildHpccDoc("Medical", "11241", familityNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccFamilityDoc, null);

		// ── Case 29: null networkType in HPCC network (merge indexing edge case) ─
		List<Document> nullNtNets = new ArrayList<>();
		Document nullNtNet = new Document();
		nullNtNet.put("networkType", null);  // null networkType
		nullNtNet.put("coinsurancePercent", 20);
		nullNtNet.put("serviceArray", new ArrayList<Document>());
		nullNtNets.add(nullNtNet);
		nullNtNets.add(buildNetworkDoc("in-network", 30, 10.0, 500.0, true, buildServiceDocs(false)));
		Document hpccNullNtDoc = buildHpccDoc("Medical", "11241", nullNtNets);
		List<Document> meeNullNtNets = new ArrayList<>();
		meeNullNtNets.add(buildNetworkDoc("in-network", 50, 20.0, 800.0, true, buildServiceDocs(false)));
		Document meeNullNtDoc = buildMeeDoc("Medical", "11241", meeNullNtNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccNullNtDoc, meeNullNtDoc);

		// ── Case 30: null serviceType in HPCC service (mergeServices index edge case) ─
		List<Document> nullStSvcDocs = new ArrayList<>();
		Document nullStSvc = new Document();
		nullStSvc.put("serviceType", null);  // null serviceType
		nullStSvc.put("dataElementId", "SVC-NULL");
		nullStSvc.put("serviceAttributes", new ArrayList<Document>());
		nullStSvcDocs.add(nullStSvc);
		nullStSvcDocs.add(buildServiceDocs(false).get(0)); // normal service
		List<Document> nullStNets = new ArrayList<>();
		nullStNets.add(buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, nullStSvcDocs));
		Document hpccNullStDoc = buildHpccDoc("Medical", "11241", nullStNets);
		List<Document> meeNullStSvcDocs = new ArrayList<>();
		meeNullStSvcDocs.add(buildServiceDocs(false).get(0));
		List<Document> meeNullStNets = new ArrayList<>();
		meeNullStNets.add(buildNetworkDoc("in-network", 50, 20.0, 800.0, true, meeNullStSvcDocs));
		Document meeNullStDoc = buildMeeDoc("Medical", "11241", meeNullStNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccNullStDoc, meeNullStDoc);

		// ── Case 31: null attributeName in HPCC attr (mergeServiceAttributes edge case) ─
		List<Document> nullAttrNameSvcDocs = new ArrayList<>();
		Document nullAttrNameSvc = new Document();
		nullAttrNameSvc.put("serviceType", "office-visit");
		nullAttrNameSvc.put("dataElementId", "SVC001");
		List<Document> hpccNullNameAttrs = new ArrayList<>();
		Document hpccNullNameAttr = new Document();
		hpccNullNameAttr.put("attributeName", null);  // null attributeName
		hpccNullNameAttr.put("attributeValue", 99.0);
		hpccNullNameAttr.put("attributeType", "currency");
		hpccNullNameAttrs.add(hpccNullNameAttr);
		nullAttrNameSvc.put("serviceAttributes", hpccNullNameAttrs);
		nullAttrNameSvcDocs.add(nullAttrNameSvc);
		List<Document> nullAttrNameNets = new ArrayList<>();
		nullAttrNameNets.add(buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, nullAttrNameSvcDocs));
		Document hpccNullAttrNameDoc = buildHpccDoc("Medical", "11241", nullAttrNameNets);
		List<Document> meeNullAttrNameSvcDocs = new ArrayList<>();
		Document meeNullAttrNameSvc = new Document();
		meeNullAttrNameSvc.put("serviceType", "office-visit");
		meeNullAttrNameSvc.put("dataElementId", "MEE-SVC001");
		List<Document> meeNullNameAttrs = new ArrayList<>();
		Document meeNullNameAttr = new Document();
		meeNullNameAttr.put("attributeName", "copayment");
		meeNullNameAttr.put("attributeValue", 30.0);
		meeNullNameAttr.put("attributeType", "currency");
		meeNullNameAttrs.add(meeNullNameAttr);
		meeNullAttrNameSvc.put("serviceAttributes", meeNullNameAttrs);
		meeNullAttrNameSvcDocs.add(meeNullAttrNameSvc);
		List<Document> meeNullAttrNameNets = new ArrayList<>();
		meeNullAttrNameNets.add(buildNetworkDoc("in-network", 50, 20.0, 800.0, true, meeNullAttrNameSvcDocs));
		Document meeNullAttrNameDoc = buildMeeDoc("Medical", "11241", meeNullAttrNameNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, hpccNullAttrNameDoc, meeNullAttrNameDoc);

		// ── Case 32: overlayNetworkFields — all MEE fields null → HPCC fallback on every field ─
		List<Document> allNullMeeNets = new ArrayList<>();
		Document allNullMeeNet = new Document();
		allNullMeeNet.put("networkType", "in-network");
		// all other fields null (omitted) to force HPCC fallback on every line
		allNullMeeNet.put("serviceArray", new ArrayList<Document>());
		allNullMeeNets.add(allNullMeeNet);
		Document meeAllNullDoc = buildMeeDoc("Medical", "11241", allNullMeeNets);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, mockHpccDoc, meeAllNullDoc);

		// ── Case 33: MEE has null serviceType (mergeServices MEE-side null key) ──
		List<Document> meeNullStSvcDocs2 = new ArrayList<>();
		Document meeNullStSvc = new Document();
		meeNullStSvc.put("serviceType", null);  // null serviceType in MEE service
		meeNullStSvc.put("dataElementId", "MEE-NULL");
		meeNullStSvc.put("serviceAttributes", new ArrayList<Document>());
		meeNullStSvcDocs2.add(meeNullStSvc);
		List<Document> meeNullStNets2 = new ArrayList<>();
		meeNullStNets2.add(buildNetworkDoc("in-network", 50, 20.0, 800.0, true, meeNullStSvcDocs2));
		Document meeNullStDoc2 = buildMeeDoc("Medical", "11241", meeNullStNets2);
		runHealthPlanDesignDataRequest(tBAServiceCall, list, appContext, env, mockHpccDoc, meeNullStDoc2);

		// ═══════════════════════════════════════════════════════════════════
		// Direct invocations — bypass MockMvc to cover all static methods
		// in HealthPlanDesignDataAPIHelper (merge / map paths).
		// ═══════════════════════════════════════════════════════════════════

		// Shared: medical TBA response (planId=3500, optionId=11241, dates 2025)
		SAVVIPLANDESIGNDATAResponse dr = (SAVVIPLANDESIGNDATAResponse) TBAServiceCallStub
				.loadObjectFromJsonTemplate("src/test/resources/json/TBA/SAVVIPLANDESIGNDATAResponse.json",
						SAVVIPLANDESIGNDATAResponse.class);
		dr.getSv2uPlanArEntry(0).setSv2uPlanIdTx("3500");
		dr.getSv2uPlanArEntry(0).setSv2uPrdcTypeTx("medical_plan");
		dr.getSv2uPlanArEntry(0).setSv2uEfbegdt(LocalDate.parse("2025-01-01"));
		dr.getSv2uPlanArEntry(0).setSv2uEfenddt(LocalDate.parse("2025-12-31"));
		dr.getSv2uPlanArEntry(0).getSv2uOptArEntry(0).setSv2uOptId("11241");
		List<Object> drList = new ArrayList<>();
		drList.add(dr);

		TBAServiceCall drSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(drList).when(drSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");

		org.springframework.context.ApplicationContext drAppCtx =
				Mockito.mock(org.springframework.context.ApplicationContext.class);
		org.springframework.core.env.Environment drEnv =
				Mockito.mock(org.springframework.core.env.Environment.class);
		when(drAppCtx.getBean(MongoClient.class)).thenReturn(mongoClient);
		when(drAppCtx.getEnvironment()).thenReturn(drEnv);
		when(drEnv.getProperty("app.udp.db")).thenReturn("test-db");
		when(drEnv.getProperty("app.udp.provision-collection-name")).thenReturn("test-collection");
		when(mongoClient.getDatabase("test-db")).thenReturn(mongoDb);
		when(mongoDb.getCollection("test-collection")).thenReturn(mongoCollection);
		when(mongoCollection.aggregate(Mockito.anyList())).thenReturn(aggregateIterable);

		// setRequestData direct: covers SAVVIPLANDESIGNDATARequest creation + addSubServiceToRequest
		ServiceHelperContext srCtx = Mockito.mock(ServiceHelperContext.class);
		TBAServiceCall srSvc = Mockito.mock(TBAServiceCall.class);
		when(srCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(srSvc);
		HealthPlanDesignDataAPIHelper.setRequestData(srCtx);

		// ── Direct-A: medical + HPCC first() → covers buildResponseData medical path ──
		when(aggregateIterable.first()).thenReturn(buildHpccDoc("11241",
				buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, buildServiceDocs(false))));
		ServiceHelperContext daCtx = Mockito.mock(ServiceHelperContext.class);
		when(daCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drSvc);
		when(daCtx.getApplicationContext()).thenReturn(drAppCtx);
		HealthPlanDesignDataAPIHelper.buildResponseData(daCtx);

		// ── Direct-B: first() returns null → no MongoDB doc gracefully ────────
		when(aggregateIterable.first()).thenReturn(null);
		ServiceHelperContext dbCtx = Mockito.mock(ServiceHelperContext.class);
		when(dbCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drSvc);
		when(dbCtx.getApplicationContext()).thenReturn(drAppCtx);
		HealthPlanDesignDataAPIHelper.buildResponseData(dbCtx);

		// ── Direct-C: HPCC doc null serviceArray ─────────────────────────────
		when(aggregateIterable.first()).thenReturn(buildHpccDoc("11241",
				buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, null)));
		ServiceHelperContext dcCtx = Mockito.mock(ServiceHelperContext.class);
		when(dcCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drSvc);
		when(dcCtx.getApplicationContext()).thenReturn(drAppCtx);
		HealthPlanDesignDataAPIHelper.buildResponseData(dcCtx);

		// ── Direct-D: HPCC doc null serviceAttributes ─────────────────────────
		when(aggregateIterable.first()).thenReturn(buildHpccDoc("11241",
				buildNetworkDoc("in-network", 20, 25.0, 1500.0, true, buildServiceDocs(true))));
		ServiceHelperContext ddCtx = Mockito.mock(ServiceHelperContext.class);
		when(ddCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drSvc);
		when(ddCtx.getApplicationContext()).thenReturn(drAppCtx);
		HealthPlanDesignDataAPIHelper.buildResponseData(ddCtx);

		// ── Direct-E: null appContext → getMongoCollection returns null gracefully ─
		ServiceHelperContext deCtx = Mockito.mock(ServiceHelperContext.class);
		when(deCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drSvc);
		when(deCtx.getApplicationContext()).thenReturn(null);
		HealthPlanDesignDataAPIHelper.buildResponseData(deCtx);

		// ── Direct-F: empty TBA response list → empty plans result ───────────
		TBAServiceCall emptyDrSvc = Mockito.mock(TBAServiceCall.class);
		Mockito.doReturn(new ArrayList<>()).when(emptyDrSvc).getSubServiceResponse("SAVVIPLANDESIGNDATA");
		ServiceHelperContext dfCtx = Mockito.mock(ServiceHelperContext.class);
		when(dfCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(emptyDrSvc);
		HealthPlanDesignDataAPIHelper.buildResponseData(dfCtx);

		// ── Direct-G: Integer field values → getDoubleValue(Integer) branch ──
		Document intNetLegacy = new Document();
		intNetLegacy.put("networkType", "in-network");
		intNetLegacy.put("coinsurancePercent", Integer.valueOf(30));
		intNetLegacy.put("copayAmount", Integer.valueOf(50));
		intNetLegacy.put("individualAnnualDeductibleAmount", Integer.valueOf(2000));
		intNetLegacy.put("serviceArray", buildServiceDocs(false));
		when(aggregateIterable.first()).thenReturn(buildHpccDoc("11241", intNetLegacy));
		ServiceHelperContext dgCtx = Mockito.mock(ServiceHelperContext.class);
		when(dgCtx.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(drSvc);
		when(dgCtx.getApplicationContext()).thenReturn(drAppCtx);
		HealthPlanDesignDataAPIHelper.buildResponseData(dgCtx);
	}


	@Test
	public void testComputeHealthcareCostSummaryGETwithSpacesAndNullValues() throws Exception {

		loadWireMock();

		List<Object> list = new ArrayList<>();
		list.add((HMHCCSDATAAPIResponse) TBAServiceCallStub.loadObjectFromJsonTemplate(
				"src/test/resources/json/TBA/HEALTHCARECOSTSUMMARYAPI2.json", HMHCCSDATAAPIResponse.class));

		TBAServiceCall tBAServiceCall = Mockito.mock(TBAServiceCall.class);
		try (MockedConstruction<TBAServiceCall> mockedTBAServiceCall = Mockito.mockConstruction(TBAServiceCall.class)) {
			try (MockedConstruction<ServiceHelperContext> mockedServiceHelperContext = Mockito
					.mockConstruction(ServiceHelperContext.class, (mock, context) -> {
						when(mock.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tBAServiceCall);
						when(mock.get(ServiceHelperContext.ALIGHT_RESPONSE_HEADER)).thenReturn(new ResponseHeader());
						when(mock.get(ServiceHelperContext.ALIGHT_REQUEST_HEADER)).thenReturn(new RequestHeader());
						when(mock.get(ServiceHelperContext.HTTP_STATUS_CODE)).thenReturn(HttpStatus.OK);
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-mm-dd");
						Date date = sdf.parse("1800-01-01");
						when(mock.get("effectiveDate")).thenReturn(date);
					});) {
				Mockito.doReturn(list).when(tBAServiceCall).getSubServiceResponse("HMHCCSDATAAPI");
				this.mockMvc.perform(MockMvcRequestBuilders.get(
						"/healthCareCostSummary?effectiveDate=1800-01-01")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
						.header("alightRequestHeader", requestheader.toJson())
						.header("alightPersonSessionToken", sessionToken.toJson())).andExpect(status().isOk())
				.andReturn();
			}
		}
	}
}
