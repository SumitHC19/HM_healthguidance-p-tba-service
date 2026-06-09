package com.alight.microservice.helper.personanswersPOST;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.alight.asg.helper.ServiceHelperContext;
import com.alight.asg.model.header.v1_0.ResponseHeader;
import com.alight.logging.helpers.InfoTypeLogEventHelper;
import com.alight.prvd.helper.ServiceHelperTBA;
import com.alight.prvd.helper.TBAServiceCall;
import com.alight.prvd.helper.TBASubServiceHelper;
import com.alight.prvd.tba.model.personanswersPOST.Cm02ApiDpndsvutilarItem;
import com.alight.prvd.tba.model.personanswersPOST.UPDTBNFTGDNCANSAPIRequest;
import com.alight.upoint.model.AnswersAnswers;
import org.springframework.util.ObjectUtils;

@Component
public class UPDTBNFTGDNCANSAPIHelper implements TBASubServiceHelper {
	private static String SERVICENAME = "SVDRVRHM";
	private static String SUBSERVICENAME = "UPDTBNFTGDNCANSAPI";

	public void setRequestData(ServiceHelperContext aContext, AnswersAnswers ans) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);

		UPDTBNFTGDNCANSAPIRequest req = new UPDTBNFTGDNCANSAPIRequest();

		

		req.setCm02ApiPlanId(Integer.parseInt(ans.getPlanId()));
		req.setCm02ApiCpltDt(ans.getQuestionnaireCompletionDate());
		req.setCm02ApiActRefNmbrId(Integer.parseInt(ans.getBusinessProcessReferenceId()));
		req.setCm02ApiMeeGdncCd(ans.getGuidanceType()); 
		
			List<Cm02ApiDpndsvutilarItem> ques = new ArrayList<Cm02ApiDpndsvutilarItem>();
			req.setCm02ApiDpndsvutilarCt(ans.getQuestions().size());

			for (int j = 0; j < ans.getQuestions().size(); j++) {

				Cm02ApiDpndsvutilarItem quesElem = new Cm02ApiDpndsvutilarItem();

				quesElem.setCm02ApiCmSvId(Integer.parseInt(ans.getQuestions().get(j).getQuestionsId()));
				quesElem.setCm02ApiCvPrsnIntnId(Integer.parseInt(ans.getQuestions().get(j).getPersonInternalId()));
				if(!ObjectUtils.isEmpty(ans.getQuestions().get(j).getEstimateType())){
					quesElem.setCm02ApiMeeEstmCd(ans.getQuestions().get(j).getEstimateType());
				}else{
					quesElem.setCm02ApiMeeEstmCd("participantAnswers");
				}
				quesElem.setCm02ApiSvQy(Integer.parseInt(ans.getQuestions().get(j).getAnswersValue()));

				ques.add(quesElem);
			}
			req.setCm02ApiDpndsvutilar(ques);
		
		InfoTypeLogEventHelper.logInfoEvent("Inputs to STBA", req.toString());

		tbaSvcCall.addSubServiceToRequest(SERVICENAME, SUBSERVICENAME, req);
	}

	public void buildResponseData(ServiceHelperContext aContext) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);
		ResponseHeader response = tbaSvcCall.getResponseHeader();

		if (ObjectUtils.isEmpty(response.getEditMessages())) {

			aContext.set("responseBody", "Successful POST.");
		} else {
			aContext.set("responseBody", "Verify the EditMessages in ResponseHeader.");
		}

	}

}
