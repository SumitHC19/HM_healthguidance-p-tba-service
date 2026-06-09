package com.alight.microservice.helper.personanswersPOST;

import com.alight.asg.IntegrationException;
import com.alight.asg.helper.ServiceHelperContext;
import com.alight.prvd.helper.ServiceHelperTBA;
import com.alight.upoint.model.Answers;
import com.alight.upoint.model.AnswersAnswers;

public class PersonAnswersDataHelperPOST extends ServiceHelperTBA {

	

	public PersonAnswersDataHelperPOST(ServiceHelperContext aContext) throws IntegrationException {
		super(aContext);
	}

	@Override
	public void execute() throws IntegrationException {

		Answers ans = (Answers) mContext.get("healthAnswers");
		UPDTBNFTGDNCANSAPIHelper helper = new UPDTBNFTGDNCANSAPIHelper();
		for (AnswersAnswers ansElement : ans.getAnswers()) {
			/*
			 * Set up request data for all subservices that should be called
			 * for this service
			 */

			helper.setRequestData(mContext, ansElement);

			/*
			 * Now, execute the call to TBA
			 */
			mTbaSvc.executeCall(FOC_VERSION_2);

			/*
			 * Now, process each subservice response returned from TBA
			 */
			helper.buildResponseData(mContext);

		}
	}
	
	public Answers getClientAndPlanId() throws IntegrationException {

		return (Answers) mContext.get("healthAnswers");		
	}
}
