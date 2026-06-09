package com.alight.microservice.helper.personquestionsGET;

import com.alight.asg.IntegrationException;
import com.alight.asg.helper.ServiceHelperContext;
import com.alight.prvd.helper.ServiceHelperTBA;

public class HealthGuidanceDataHelperGET extends ServiceHelperTBA{

	public HealthGuidanceDataHelperGET(ServiceHelperContext aContext) throws IntegrationException {
		super(aContext);
	}

	@Override
	public void execute() throws IntegrationException {
	
		/*
		 * Set up request data for all subservices that should be called for
		 * this service
		 */
		GETPRSNGDNCANSWERAPIHelper.setRequestData(mContext);
		/*
		 * Now, execute the call to TBA
		 */
		mTbaSvc.executeCall(FOC_VERSION_2);
		
		/*
		 * Now, process each subservice response returned from TBA
		 */
		GETPRSNGDNCANSWERAPIHelper.buildResponseData(mContext);
	}

}
