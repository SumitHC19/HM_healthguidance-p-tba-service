package com.alight.microservice.helper.healthcarecostGET;

import com.alight.asg.IntegrationException;
import com.alight.asg.helper.ServiceHelperContext;
import com.alight.prvd.helper.ServiceHelperTBA;

public class HealthGuidanceDataHelperGETHealthCareCost extends ServiceHelperTBA{

	public HealthGuidanceDataHelperGETHealthCareCost(ServiceHelperContext aContext) throws IntegrationException {
		super(aContext);
	}

	@Override
	public void execute() throws IntegrationException {
	
		/*
		 * Set up request data for all subservices that should be called for
		 * this service
		 */
		COMPUTEHEALTHCARECOSTSAPIGET.setRequestData(mContext);
		/*
		 * Now, execute the call to TBA
		 */
		mTbaSvc.executeCall(FOC_VERSION_2);
		
		/*
		 * Now, process each subservice response returned from TBA
		 */
		COMPUTEHEALTHCARECOSTSAPIGET.buildResponseData(mContext);
	}

}
