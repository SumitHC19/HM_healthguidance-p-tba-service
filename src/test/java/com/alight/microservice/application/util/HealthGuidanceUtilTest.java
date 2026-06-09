package com.alight.microservice.application.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HealthGuidanceUtilTest {

	  @Test
	    void testComputeGuidanceType_withStandardGuidance() {
	        String result = HealthGuidanceUtil.computeGuidanceType("standardGuidance");
	        assertEquals("standardGuidance", result);
	    }

	    @Test
	    void testComputeGuidanceType_withMedicalGuidanceEstimator() {
	        String result = HealthGuidanceUtil.computeGuidanceType("medicalGuidanceEstimator");
	        assertEquals("medicalGuidanceEstimator", result);
	    }

	    @Test
	    void testComputeGuidanceType_withStandardGuidance_caseInsensitive() {
	        String result = HealthGuidanceUtil.computeGuidanceType("STANDARDGUIDANCE");
	        assertEquals("STANDARDGUIDANCE", result);
	    }

	    @Test
	    void testComputeGuidanceType_withMedicalGuidanceEstimator_caseInsensitive() {
	        String result = HealthGuidanceUtil.computeGuidanceType("MEDICALGUIDANCEESTIMATOR");
	        assertEquals("MEDICALGUIDANCEESTIMATOR", result);
	    }

	    @Test
	    void testComputeGuidanceType_withEmptyString() {
	        String result = HealthGuidanceUtil.computeGuidanceType("");
	        assertEquals("medicalGuidanceEstimator", result);
	    }

	    @Test
	    void testComputeGuidanceType_withNull() {
	        String result = HealthGuidanceUtil.computeGuidanceType(null);
	        assertEquals("medicalGuidanceEstimator", result);
	    }

	    @Test
	    void testComputeGuidanceType_withInvalidValue() {
	        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
	            HealthGuidanceUtil.computeGuidanceType("invalidType");
	        });
	        assertEquals("Invalid guidanceType", exception.getMessage());
	    }
}
