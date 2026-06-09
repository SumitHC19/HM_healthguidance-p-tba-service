package com.alight.microservice.helper.healthcarecostGET;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.alight.asg.helper.ServiceHelperContext;
import com.alight.logging.helpers.InfoTypeLogEventHelper;
import com.alight.upoint.model.Estimates;
import com.alight.upoint.model.EstimatesEstimate;
import com.alight.upoint.model.EstimatesEstimateOptionEstimates;
import com.alight.prvd.helper.ServiceHelperTBA;
import com.alight.prvd.helper.TBAServiceCall;
import com.alight.prvd.helper.TBASubServiceHelper;
import com.alight.prvd.tba.model.healthcareCostsGET.COMPUTEHEALTHCARECOSTSAPIRequest;
import com.alight.prvd.tba.model.healthcareCostsGET.COMPUTEHEALTHCARECOSTSAPIResponse;
import org.springframework.util.ObjectUtils;

public class COMPUTEHEALTHCARECOSTSAPIGET implements TBASubServiceHelper{
	static String service = "SVDRVRHM";
	static String subService = "COMPUTEHEALTHCARECOSTSAPI";	
		
	public static void setRequestData(ServiceHelperContext aContext) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);		
		COMPUTEHEALTHCARECOSTSAPIRequest req = new COMPUTEHEALTHCARECOSTSAPIRequest();
		if(!ObjectUtils.isEmpty(aContext.get("planId")))
			req.setIapi04PlanId(Integer.parseInt(aContext.get("planId").toString()));
		if(!ObjectUtils.isEmpty(aContext.get("guidanceType")))
			req.setIapi04MeeGdncCd(aContext.get("guidanceType").toString());
		
		tbaSvcCall.addSubServiceToRequest(service, subService, req);
	}

	public static void buildResponseData(ServiceHelperContext aContext) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);		
		List<Object> responseList = tbaSvcCall.getSubServiceResponse(subService);
		COMPUTEHEALTHCARECOSTSAPIResponse response = null;		
		Estimates estimateMainObj = new Estimates();
		EstimatesEstimate estimateElemt = new EstimatesEstimate();
		if(!ObjectUtils.isEmpty(responseList)){
				response = (COMPUTEHEALTHCARECOSTSAPIResponse)responseList.get(0);
				estimateElemt.setZipCode(response.getOapi04ZipCd());
				if(!ObjectUtils.isEmpty(response.getOapi04PlanId()))
					estimateElemt.setPlanId(response.getOapi04PlanId().toString());				
				estimateElemt.setEstimateType(response.getOapi04MeeEstmCd());
				estimateElemt.setPlanYear(response.getOapi04PlanYyBegdt());				
				estimateElemt.setQuestionnaireCompletionDate(response.getOapi04QuesCpltDt());						
				
				buildOptionEstimates(response,estimateElemt);			
				estimateMainObj.setEstimate(estimateElemt);
				InfoTypeLogEventHelper.logInfoEvent("Output from sTBA", response.toString());
		}
		aContext.set(ServiceHelperContext.RESPONSE_BODY, estimateMainObj);
	}
	
	 
	private static void buildOptionEstimates(COMPUTEHEALTHCARECOSTSAPIResponse response,EstimatesEstimate estimateElemt){
		EstimatesEstimateOptionEstimates optionEstmt = null;		
		List<EstimatesEstimateOptionEstimates> optionEstmtList = new ArrayList<EstimatesEstimateOptionEstimates>();
				for(int outAry=0; outAry<response.getOapi04OptArCt(); outAry++){
					optionEstmt = new EstimatesEstimateOptionEstimates();					
					optionEstmt.setOptionId(response.getOapi04OptAr().get(outAry).getOapi04OptId().toString());
					optionEstmt.setCoverageCategoryId(response.getOapi04OptAr().get(outAry).getOapi04CvCatId().toString());										
					optionEstmt.setPriceAmount(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04TotPrAt()));
					optionEstmt.setCreditAmount(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04TotCrAt()));
					optionEstmt.setEmployerContribution(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04PptSaAvlbBalAt()));
					optionEstmt.setDeductible(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04DedAt()));
					optionEstmt.setOfficeVisitCost(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04CpayOfcAt()));
					optionEstmt.setPrescriptionDrugExpenses(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04RxUsgAt()));
					optionEstmt.setPrescriptionDrugCost(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04CpayRxAt()));
					optionEstmt.setHospitalizationCost(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04CpayEcAt()));
					optionEstmt.setMedicalCost(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04MdclUsgAt())); 					
					optionEstmt.setOtherCost(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04OthrExpnAt()));
					optionEstmt.setAnnualPaycheckCost(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04NetPrAt()));
					optionEstmt.setSubTotalEstimatedOutOfPocketCost(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04OopStblAt()));
					optionEstmt.setTotalEstimatedCost(BigDecimal.valueOf(response.getOapi04OptAr().get(outAry).getOapi04TotEeCostAt()));
					optionEstmtList.add(optionEstmt);					
			}	
				estimateElemt.setOptionEstimates(optionEstmtList);		
	}
}
