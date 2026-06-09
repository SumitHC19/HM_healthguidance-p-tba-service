package com.alight.microservice.application.util;import org.springframework.util.ObjectUtils;




public class HealthGuidanceUtil {
	
	private static final String MEDICAL_GUIDANCE_ESTIMATOR = "medicalGuidanceEstimator";  
	private static final String STANDARD_GUIDANCE = "standardGuidance";
	
	public static String computeGuidanceType(String guidanceType) {
		if (!ObjectUtils.isEmpty(guidanceType) && !guidanceType.isEmpty() && (guidanceType.equalsIgnoreCase(STANDARD_GUIDANCE) || guidanceType.equalsIgnoreCase(MEDICAL_GUIDANCE_ESTIMATOR)))
			return guidanceType;			
		else if(!ObjectUtils.isEmpty(guidanceType) && guidanceType.isEmpty())
			return MEDICAL_GUIDANCE_ESTIMATOR;
		else if(ObjectUtils.isEmpty(guidanceType))
			return MEDICAL_GUIDANCE_ESTIMATOR;
		else
			throw new IllegalArgumentException("Invalid guidanceType");
			
	}

}
