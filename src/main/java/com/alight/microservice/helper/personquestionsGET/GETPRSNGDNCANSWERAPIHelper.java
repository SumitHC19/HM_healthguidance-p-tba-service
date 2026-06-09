package com.alight.microservice.helper.personquestionsGET;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alight.asg.helper.ServiceHelperContext;
import com.alight.logging.helpers.InfoTypeLogEventHelper;
import com.alight.upoint.model.QuestionsAndAnswersPersons;
import com.alight.upoint.model.QuestionsAndAnswersPersonAnswers;
import com.alight.upoint.model.QuestionsAndAnswersQuestions;
import com.alight.upoint.model.QuestionsAndAnswersQuestionsAndAnswers;
import com.alight.upoint.model.QuestionsAndAnswers;
import com.alight.prvd.helper.ServiceHelperTBA;
import com.alight.prvd.helper.TBAServiceCall;
import com.alight.prvd.helper.TBASubServiceHelper;
import com.alight.prvd.tba.model.personquestionsGET.GETPRSNGDNCANSWERAPIRequest;
import com.alight.prvd.tba.model.personquestionsGET.GETPRSNGDNCANSWERAPIResponse;
import org.springframework.util.ObjectUtils;

public class GETPRSNGDNCANSWERAPIHelper implements TBASubServiceHelper{
	static String service = "SVDRVRHM";
	static String subService = "GETPRSNGDNCANSWERAPI";
	private static Map<String,String> GENDER=new HashMap<>();
//	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	
	static{
		GENDER.put("M", "male");
		GENDER.put("F", "female");
		GENDER.put("A", "Androgynous");
		GENDER.put("B", "Binary/Bigender");
		GENDER.put("C", "Cisgender");
		GENDER.put("G", "Gender Nonconfirming");
		GENDER.put("I", "Intersex/Indeterminate");
		GENDER.put("N", "Non-Binary");
		GENDER.put("O", "Other");
		GENDER.put("P", "Pangender");
		GENDER.put("Q", "Gender Queer");
		GENDER.put("S", "Transsexual");
		GENDER.put("T", "Transgender");
		GENDER.put("U", "Unknown/Undisclosed");
		GENDER.put("X", "Not Specified");
	}
	
	private static void buildQuestionArray(GETPRSNGDNCANSWERAPIResponse response,  QuestionsAndAnswersQuestionsAndAnswers questArrayElemt){
		List<QuestionsAndAnswersQuestions> questionsList = new ArrayList<QuestionsAndAnswersQuestions>();
		for(int questArray = 0; questArray<response.getO7615082SvutilArCt(); questArray++){
			QuestionsAndAnswersQuestions questions = new QuestionsAndAnswersQuestions();
			questions.setQuestionsId(response.getO7615082SvutilAr().get(questArray).getO7615082CmQuesId().toString());
			questions.setServiceType(response.getO7615082SvutilAr().get(questArray).getO7615082QuesType());
			questions.setQuestionsLabel(response.getO7615082SvutilAr().get(questArray).getO7615082CmLblTx());
			questions.setAnswersType(response.getO7615082SvutilAr().get(questArray).getO7615082AnsType());
			
			List<QuestionsAndAnswersPersonAnswers> answersList = new ArrayList<QuestionsAndAnswersPersonAnswers>();
			for(int prsAnwArray = 0; prsAnwArray<response.getO7615082SvutilAr().get(questArray).getO7615082SvAnsArCt(); prsAnwArray++){
				QuestionsAndAnswersPersonAnswers answers = new QuestionsAndAnswersPersonAnswers();
				answers.setCoveredPersonInternalId(response.getO7615082SvutilAr().get(questArray).getO7615082SvAnsAr().get(prsAnwArray).getO7615082CvPrsnIntnId().toString());
				answers.setCustomAnswersValue(response.getO7615082SvutilAr().get(questArray).getO7615082SvAnsAr().get(prsAnwArray).getO7615082CstmSvQy().toString());
				answers.setPriorYearAnswersValue(response.getO7615082SvutilAr().get(questArray).getO7615082SvAnsAr().get(prsAnwArray).getO7615082PrevSvQy().toString());
				answers.setNationalAverageAnswersValue(response.getO7615082SvutilAr().get(questArray).getO7615082SvAnsAr().get(prsAnwArray).getO7615082NtnlSvQy().toString());
				answers.setEstimateType(response.getO7615082SvutilAr().get(questArray).getO7615082SvAnsAr().get(prsAnwArray).getO7615082MeeEstmCd());
				answersList.add(answers);
			}
			questions.setPersonAnswers(answersList);
			
			questionsList.add(questions);
		}
		
		questArrayElemt.setQuestions(questionsList);		
		
	}
	
	private static void buildPersonArray(GETPRSNGDNCANSWERAPIResponse response,  QuestionsAndAnswersQuestionsAndAnswers questArrayElemt){
		List<QuestionsAndAnswersPersons> personList = new ArrayList<QuestionsAndAnswersPersons>();
		
		for(int personArray = 0; personArray<response.getO7615082DpndArCt(); personArray++){
			QuestionsAndAnswersPersons personElemt = new QuestionsAndAnswersPersons();
			personElemt.setPersonInternalId(response.getO7615082DpndAr().get(personArray).getO7615082CovPrsnIntnId().toString());
			personElemt.setFirstName(response.getO7615082DpndAr().get(personArray).getO7615082FrstNm());
			personElemt.setMiddleName(response.getO7615082DpndAr().get(personArray).getO7615082MiddleNm());
			personElemt.setLastName(response.getO7615082DpndAr().get(personArray).getO7615082LastNm());
			personElemt.setSuffix(response.getO7615082DpndAr().get(personArray).getO7615082LastSuffix());
			personElemt.setRelationshipCode(response.getO7615082DpndAr().get(personArray).getO7615082RltnCd());
			personElemt.setRelationshipDescription(response.getO7615082DpndAr().get(personArray).getO7615082RltnDescTx());
			personElemt.setRelationshipType(response.getO7615082DpndAr().get(personArray).getO7615082RltnTrnlTx()); 
			personElemt.setAge(response.getO7615082DpndAr().get(personArray).getO7615082AgeQy().toString());
			personElemt.setBirthDate(response.getO7615082DpndAr().get(personArray).getO7615082BrthDt());
			personElemt.setGender(GENDER.get(response.getO7615082DpndAr().get(personArray).getO7615082SexCd()));
			personElemt.setIsPregnancyEligible(response.getO7615082DpndAr().get(personArray).getO7615082MtrnEligCd());
			
			personList.add(personElemt);
		}
		questArrayElemt.setPersons(personList);
	}

	public static void setRequestData(ServiceHelperContext aContext) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);
		
		GETPRSNGDNCANSWERAPIRequest req = new GETPRSNGDNCANSWERAPIRequest();
		if(!ObjectUtils.isEmpty(aContext.get("planId"))){
			req.setI7615082PlanId(Integer.valueOf(aContext.get("planId").toString()));
		}
		if(!ObjectUtils.isEmpty(aContext.get("referenceId"))){
			req.setI7615082ActRefNmbrId(Integer.valueOf(aContext.get("referenceId").toString()));
		}
		if(!ObjectUtils.isEmpty(aContext.get("guidanceType"))){
			req.setI7615082MeeGdncCd(aContext.get("guidanceType").toString());
		}
		
		InfoTypeLogEventHelper.logInfoEvent("Inputs to STBA", req.toString());
		
		tbaSvcCall.addSubServiceToRequest(service, subService, req);
	}

	public static void buildResponseData(ServiceHelperContext aContext) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);
		List<Object> responseList = tbaSvcCall.getSubServiceResponse(subService);
		GETPRSNGDNCANSWERAPIResponse response = null;
		
		QuestionsAndAnswers questMainObj = new QuestionsAndAnswers();
		if(!ObjectUtils.isEmpty(responseList)){
			List<QuestionsAndAnswersQuestionsAndAnswers> questList = new ArrayList<QuestionsAndAnswersQuestionsAndAnswers>();
			for(int outAry=0; outAry<responseList.size(); outAry++){
				response = (GETPRSNGDNCANSWERAPIResponse)responseList.get(outAry);
				InfoTypeLogEventHelper.logInfoEvent("STBA response", response.toString());
				QuestionsAndAnswersQuestionsAndAnswers questArrayElemt = new QuestionsAndAnswersQuestionsAndAnswers();
				questArrayElemt.setBusinessProcessReferenceId(response.getO7615082EnrlActRefId().toString());
				questArrayElemt.setPlanId(response.getO7615082PlanId().toString());
				questArrayElemt.setQuestionnaireCompletionDate(response.getO7615082QuesCpltDt());
				questArrayElemt.setIsCoveredInPriorYear(response.getO7615082IsPriorCvCd());
				GETPRSNGDNCANSWERAPIHelper.buildQuestionArray(response, questArrayElemt);
				GETPRSNGDNCANSWERAPIHelper.buildPersonArray(response, questArrayElemt);
				
				questList.add(questArrayElemt);
			}
			questMainObj.setQuestionsAndAnswers(questList);
		}		
		aContext.set(ServiceHelperContext.RESPONSE_BODY, questMainObj);
	}

}
