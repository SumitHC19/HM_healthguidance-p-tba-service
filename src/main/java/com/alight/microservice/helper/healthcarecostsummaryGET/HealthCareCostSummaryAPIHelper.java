package com.alight.microservice.helper.healthcarecostsummaryGET;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

import com.alight.asg.helper.ServiceHelperContext;
import com.alight.microservice.application.util.LocalDateUtility;
import com.alight.upoint.model.HealthCareCostSummary;
import com.alight.upoint.model.HealthCareCostSummaryCustomText;
import com.alight.upoint.model.HealthCareCostSummaryDetailFieldArray;
import com.alight.upoint.model.HealthCareCostSummaryPlanArray;

import com.alight.prvd.helper.ServiceHelperTBA;
import com.alight.prvd.helper.TBAServiceCall;
import com.alight.prvd.helper.TBASubServiceHelper;
import com.alight.prvd.tba.model.healthcareCostSummaryGET.HMHCCSDATAAPIRequest;
import com.alight.prvd.tba.model.healthcareCostSummaryGET.HMHCCSDATAAPIResponse;
import org.springframework.util.ObjectUtils;

public class HealthCareCostSummaryAPIHelper implements TBASubServiceHelper{
	static String service = "SVDRVRHM";
	static String subService = "HMHCCSDATAAPI";	
		
	public static void setRequestData(ServiceHelperContext aContext) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);
		HMHCCSDATAAPIRequest req = new HMHCCSDATAAPIRequest();
		
		//effectiveDate - I6557082Efdt
		Date effectiveDate;
		effectiveDate = (Date) aContext.get("effectiveDate");
		
		if(!ObjectUtils.isEmpty(effectiveDate))	
			req.setI6557082Efdt(LocalDateUtility.getLocalDate(effectiveDate));
		
		req.setI6557082Filler1Ct(0);
		
		tbaSvcCall.addSubServiceToRequest(service, subService, req);
	}

	public static void buildResponseData(ServiceHelperContext aContext) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);		
		List<Object> responseList = tbaSvcCall.getSubServiceResponse(subService);
		
		/*
		 * Process the sTBA structure here. Use it to create a new Json
		 * structure and populate the Json elements.
		 */
		
		HMHCCSDATAAPIResponse response = null;		
		HealthCareCostSummary healthCareCostSummaryObj = new HealthCareCostSummary();
		if(!ObjectUtils.isEmpty(responseList)){
				response = (HMHCCSDATAAPIResponse)responseList.get(0);
				
				//EmployerClaimsLayoutType - O6557082ErDsplCdTx
				if(!ObjectUtils.isEmpty(response.getO6557082ErDsplCdTx())) {
					healthCareCostSummaryObj.setEmployerClaimsLayoutType(response.getO6557082ErDsplCdTx());	
				} else {
					healthCareCostSummaryObj.setEmployerClaimsLayoutType("");	
				}
				
				//VisionMessageType - O6557082VsnDsplCdTx
				if(!ObjectUtils.isEmpty(response.getO6557082VsnDsplCdTx())) {
					healthCareCostSummaryObj.setVisionMessageType(response.getO6557082VsnDsplCdTx());	
				} else {
					healthCareCostSummaryObj.setVisionMessageType("");	
				}
				
				//HealthCareSpendingAccountMessageType - O6557082HcsaDsplCdTx
				if(!ObjectUtils.isEmpty(response.getO6557082HcsaDsplCdTx())) {
					healthCareCostSummaryObj.setHealthCareSpendingAccountMessageType(response.getO6557082HcsaDsplCdTx());
				} else {
					healthCareCostSummaryObj.setHealthCareSpendingAccountMessageType("");
				}
				
				//HistoryLayoutType - O6557082HstrDsplCdTx
				if(!ObjectUtils.isEmpty(response.getO6557082HstrDsplCdTx())) {
					healthCareCostSummaryObj.setHistoryLayoutType(response.getO6557082HstrDsplCdTx());
				} else {
					healthCareCostSummaryObj.setHistoryLayoutType("");
				}
				
				//customText - o6557082CstmtextapiAr
				buildCustomTextArray(response,healthCareCostSummaryObj);			
	
				
				//planArray - o6557082HccsplandataapiAr - This method will build PlanArray
				buildPlanArray(response,healthCareCostSummaryObj);			
		}
		aContext.set(ServiceHelperContext.RESPONSE_BODY, healthCareCostSummaryObj);
	}
	private static void buildCustomTextArray(HMHCCSDATAAPIResponse response,HealthCareCostSummary healthCareCostSummaryObj){
		HealthCareCostSummaryCustomText customTextArray = null;		
		List<HealthCareCostSummaryCustomText> customTextArrayList = new ArrayList<HealthCareCostSummaryCustomText>();
		for(int outAry=0; outAry<response.getO6557082CstmtextArCt(); outAry++) {
			customTextArray = new HealthCareCostSummaryCustomText();
			
			//customTextId - o6557082CstmTextId
			if(!ObjectUtils.isEmpty(response.getO6557082CstmtextapiAr().get(outAry).getO6557082CstmTextId())) {
				customTextArray.setCustomTextId(response.getO6557082CstmtextapiAr().get(outAry).getO6557082CstmTextId().toString());
			} else {
				customTextArray.setCustomTextId("");
			}
			
			//customTextValue - o6557082CstmVlTx
			if(!ObjectUtils.isEmpty(response.getO6557082CstmtextapiAr().get(outAry).getO6557082CstmVlTx())) {
				customTextArray.setCustomTextValue(response.getO6557082CstmtextapiAr().get(outAry).getO6557082CstmVlTx().toString());
			} else {
				customTextArray.setCustomTextValue("");
			}
			customTextArrayList.add(customTextArray);
		}
		if(customTextArrayList.size()>0) {
			healthCareCostSummaryObj.setCustomText(customTextArrayList);					
		}
			
	}
		 
	private static void buildPlanArray(HMHCCSDATAAPIResponse response,HealthCareCostSummary healthCareCostSummaryObj){
		HealthCareCostSummaryPlanArray planArray = null;		
		List<HealthCareCostSummaryPlanArray> planArrayList = new ArrayList<HealthCareCostSummaryPlanArray>();
				for(int outAry=0; outAry<response.getO6557082HccsplandataarCt(); outAry++){
					planArray = new HealthCareCostSummaryPlanArray();	
					
					//planId - O6557082PlanId
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanId())) {
						planArray.setPlanId(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanId().toString());
					}
					else {
						planArray.setPlanId("");
					}
					
					//HasNoCoverageOption - O6557082NoCvOptCd
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082NoCvOptCd()) && 
							!response.getO6557082HccsplandataapiAr().get(outAry).getO6557082NoCvOptCd().toString().isEmpty()) {
						planArray.setHasNoCoverageOption(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082NoCvOptCd());
					}
					else {
						planArray.setHasNoCoverageOption(false);
					}
					
					//HealthCoverageBenefitType - O6557082HccvbnfttypecdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082HccvbnfttypecdTx())) {
						planArray.setHealthCoverageBenefitType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082HccvbnfttypecdTx());
					}
					else {
						planArray.setHealthCoverageBenefitType("");
					}
					
					//Carrier - O6557082CarrCd
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082CarrCd())) {
						planArray.setCarrier(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082CarrCd());
					}
					
					//CarrierProcesserName - O6557082CarrPrcsNm
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082CarrPrcsNm())) {
						planArray.setCarrierProcesserName(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082CarrPrcsNm());
					}
					
					//IsPreferredVendor - O6557082PrfdVndrCd
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PrfdVndrCd()) &&
							!response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PrfdVndrCd().toString().isEmpty()) {
						planArray.setIsPreferredVendor(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PrfdVndrCd());
					} else {
						planArray.setIsPreferredVendor(false);
					}
					
					//PlanSingleSignOnValue - 6557082PlanSsoVlTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanSsoVlTx())) {
						planArray.setPlanSingleSignOnValue(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanSsoVlTx());
					}
					
					//PlanWebURL - O6557082PlanWebUrlTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanWebUrlTx())) {
						planArray.setPlanWebURL(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanWebUrlTx());
					}
					
					//PlanFootnotePrimary - O6557082PlanFtnt1Cd
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanFtnt1Cd())) {
						planArray.setPlanFootnotePrimary(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanFtnt1Cd());
					}
					
					//PlanPriceAmount - O6557082YourPlanPrAt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082YourPlanPrAt())) {
						planArray.setYourPlanPriceAmount(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082YourPlanPrAt());
					} else {
						planArray.setYourPlanPriceAmount(0.0);
					}
					
					//PlanPriceFormatType - O6557082PlanPrDsplCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanPrDsplCdTx())) {
						planArray.setPlanPriceFormatType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082PlanPrDsplCdTx());
					} else {
						planArray.setPlanPriceFormatType("");
					}
					
					//YourPriceFootnotePrimary - O6557082YourPrFtnt1Cd
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082YourPrFtnt1Cd())) {
						planArray.setYourPriceFootnotePrimary(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082YourPrFtnt1Cd());
					}
					
					//OutOfPocketFormatType - O6557082OopDsplCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082OopDsplCdTx())) {
						planArray.setOutOfPocketFormatType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082OopDsplCdTx()); 
					} else {
						planArray.setOutOfPocketFormatType("");
					}
					
					//OutOfPocketFootnotePrimary - O6557082OopFtnt1Cd
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082OopFtnt1Cd()) ) {
						planArray.setOutOfPocketFootnotePrimary(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082OopFtnt1Cd());
					}
					
					//AsOfDate - O6557082AsOfDt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082AsOfDt()) &&
							!response.getO6557082HccsplandataapiAr().get(outAry).getO6557082AsOfDt().toString().isEmpty()) {
						planArray.setAsOfDate(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082AsOfDt().toString()); 
					} else {
						planArray.setAsOfDate("");
					}
					
					//AnnualDeductibleAmount - O6557082AnnDedAt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082AnnDedAt())) {
						planArray.setAnnualDeductibleAmount(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082AnnDedAt()); 
					} else {
						planArray.setAnnualDeductibleAmount(0.0);
					}
					
					//AnnualDeductibleFormatType - O6557082AnnDedDsplCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082AnnDedDsplCdTx())) {
						planArray.setAnnualDeductibleFormatType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082AnnDedDsplCdTx()); 
					} else {
						planArray.setAnnualDeductibleFormatType("");
					}
					
					//TotalCopayAmount - O6557082TotCpayAt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082TotCpayAt())) {
						planArray.setTotalCopayAmount(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082TotCpayAt()); 
					} else {
						planArray.setTotalCopayAmount(0.0);
					}
					
					//TotalCopayFormatType - O6557082TotcpayDsplCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082TotcpayDsplCdTx())) {
						planArray.setTotalCopayFormatType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082TotcpayDsplCdTx()); 
					} else {
						planArray.setTotalCopayFormatType("");
					}
					
					//EmployeePriorYearTotalAmount - O6557082EePryrTotAt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082EePryrTotAt())) {
						planArray.setEmployeePriorYearTotalAmount(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082EePryrTotAt()); 
					} else {
						planArray.setEmployeePriorYearTotalAmount(0.0);
					}
					
					//EmployeePriorYearFormatType - O6557082EePryrDsplCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082EePryrDsplCdTx())) {
						planArray.setEmployeePriorYearFormatType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082EePryrDsplCdTx()); 
					} else {
						planArray.setEmployeePriorYearFormatType("");
					}
					
					//EmployeePriorYearFootnote - O6557082EePryrFtnt1Cd
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082EePryrFtnt1Cd())) {
						planArray.setEmployeePriorYearFootnote(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082EePryrFtnt1Cd()); 
					}
					
					//EmployerPriorYearTotalAmount - O6557082ErPryrTotAt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPryrTotAt())) {
						planArray.setEmployerPriorYearTotalAmount(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPryrTotAt()); 
					} else {
						planArray.setEmployerPriorYearTotalAmount(0.0); 
					}
					
					//EmployerPriorYearFormatType - O6557082ErPryrDsplCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPryrDsplCdTx())) {
						planArray.setEmployerPriorYearFormatType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPryrDsplCdTx()); 
					} else {
						planArray.setEmployerPriorYearFormatType(""); 
					}
					
					//EmployeeOutOfPocketPriorYearFormatType - o6557082EeooppryrdsplcdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082EeooppryrdsplcdTx())) {
						planArray.setEmployeeOutOfPocketPriorYearFormatType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082EeooppryrdsplcdTx()); 
					} else {
						planArray.setEmployeeOutOfPocketPriorYearFormatType("");
					}
					
					//EmployerPaidAmount - O6557082ErPdAt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPdAt())) {
						planArray.setEmployerPaidAmount(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPdAt()); 
					} else {
						planArray.setEmployerPaidAmount(0.0);
					}
					
					//EmployerPaidFormatType - O6557082ErPdDsplCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPdDsplCdTx())) {
						planArray.setEmployerPaidFormatType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPdDsplCdTx()); 
					} else {
						planArray.setEmployerPaidFormatType("");
					}
					
					//EmployerPaidFootnotePrimary - O6557082ErPdFtnt1Cd
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPdFtnt1Cd())) {
						planArray.setEmployerPaidFootnotePrimary(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPdFtnt1Cd()); 
					} 
					
					//EmployerPaidFootnoteSecondary - O6557082ErPdFtnt2Cd
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPdFtnt2Cd())) {
						planArray.setEmployerPaidFootnoteSecondary(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPdFtnt2Cd()); 
					} 
					
					//EmployerPremiumAmount - O6557082ErPremAt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPremAt())) {
						planArray.setEmployerPremiumAmount(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPremAt()); 
					} else {
						planArray.setEmployerPaidAmount(0.0);
					}
					
					//EmployerPremiumFormatType - O6557082ErPremDsplCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPremDsplCdTx())) {
						planArray.setEmployerPremiumFormatType(response.getO6557082HccsplandataapiAr().get(outAry).getO6557082ErPremDsplCdTx()); 
					} else {
						planArray.setEmployerPremiumFormatType("");
					}
					
					//DetailFieldArray -o6557082DtlfldapiAr
					buildDetailFieldArray(response,planArray,outAry);

					planArrayList.add(planArray);
				}				
				if(planArrayList.size()>0) {
					healthCareCostSummaryObj.setPlanArray(planArrayList);					
				}
	}
	private static void buildDetailFieldArray(HMHCCSDATAAPIResponse response,HealthCareCostSummaryPlanArray planArray, int planArrayIndex){
		HealthCareCostSummaryDetailFieldArray detailFieldArray = null;		
		List<HealthCareCostSummaryDetailFieldArray> detailFieldArrayList = new ArrayList<HealthCareCostSummaryDetailFieldArray>();
				for(int outAry2=0; outAry2<response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiArCt(); outAry2++){
					detailFieldArray = new HealthCareCostSummaryDetailFieldArray();	
					
					//DetailType - O6557082DtlFldCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082DtlFldCdTx())) {
						detailFieldArray.setDetailType(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082DtlFldCdTx());
					} else {
						detailFieldArray.setDetailType("");
					}
					
					//DetailFieldAmount - O6557082DtlFldAt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082DtlFldAt())) {
						detailFieldArray.setDetailFieldAmount(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082DtlFldAt());
					}
					else {
						detailFieldArray.setDetailFieldAmount(0.0);
					}
					
					//DetailFieldFormatType - o6557082DtlFldDsplCdTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082DtlFldDsplCdTx())) {
						detailFieldArray.setDetailFieldFormatType(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082DtlFldDsplCdTx());
					}
					else {
						detailFieldArray.setDetailFieldFormatType("");
					}
					
					//DetailFieldPriorYearAmount - O6557082HstrDtlFldAt
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082HstrDtlFldAt())) {
						detailFieldArray.setDetailFieldPriorYearAmount(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082HstrDtlFldAt());
					}
					else {
						detailFieldArray.setDetailFieldPriorYearAmount(0.0);
					}
					
					//DetailFieldPriorYearFormatType - O6557082HstrdtlfldDsplTx
					if(!ObjectUtils.isEmpty(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082HstrdtlfldDsplTx())) {
						detailFieldArray.setDetailFieldPriorYearFormatType(response.getO6557082HccsplandataapiAr().get(planArrayIndex).getO6557082DtlfldapiAr().get(outAry2).getO6557082HstrdtlfldDsplTx());
					}
					else {
						detailFieldArray.setDetailFieldPriorYearFormatType("");
					}
					
					detailFieldArrayList.add(detailFieldArray);
				}
				if(detailFieldArrayList.size()>0) {
					planArray.setDetailFieldArray(detailFieldArrayList);					
				}
	}	
	
}