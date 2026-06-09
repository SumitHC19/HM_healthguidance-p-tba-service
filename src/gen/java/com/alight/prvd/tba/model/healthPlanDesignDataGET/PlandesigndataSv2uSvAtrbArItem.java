/*
 * =============================================================================
 *
 * Copyright (c) 2003-2018 Alight Solutions
 * 100 Half Day Road, Lincolnshire, Illinois, 60069, U.S.A.
 * All rights reserved.
 *
 * This program contains proprietary and confidential information and trade
 * secrets of Hewitt Associates LLC. This program may not be duplicated,
 * disclosed or provided to any third parties without the prior written consent
 * of Hewitt Associates LLC. Disassembly or decompilation of the software and
 * reverse engineering of the object code are prohibited.
 *
 * =============================================================================
 *
 * Class auto-generated:
 * Copybook = /home/a1093608/git/develop/NextGen/HM_healthguidance-p-tba-service/src/main/resources/copybooks/healthplandesigndata.cpy 
 * Date = Fri Mar 13 09:22:12 IST 2026
 *
 */
package com.alight.prvd.tba.model.healthPlanDesignDataGET;

import java.util.ArrayList;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import com.alight.util.data.marshall.meta.*;
import com.alight.util.data.marshall.MarshallerConstants;

@Aggregate()
public class PlandesigndataSv2uSvAtrbArItem
{
// *************
// Single Fields
// *************
// ------------  sv2uSvAtrbNm    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=1, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=1, length=30)
	private String sv2uSvAtrbNm;
	public String getSv2uSvAtrbNm() {
		return sv2uSvAtrbNm;
	}
	public void setSv2uSvAtrbNm(String aValue) {
		this.sv2uSvAtrbNm = aValue;
	}

	// ------------  sv2uSvAtrbVl    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=2, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=2, length=30)
	private String sv2uSvAtrbVl;
	public String getSv2uSvAtrbVl() {
		return sv2uSvAtrbVl;
	}
	public void setSv2uSvAtrbVl(String aValue) {
		this.sv2uSvAtrbVl = aValue;
	}

	// ------------  sv2uSvAtrbFldType    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=60)
	private String sv2uSvAtrbFldType;
	public String getSv2uSvAtrbFldType() {
		return sv2uSvAtrbFldType;
	}
	public void setSv2uSvAtrbFldType(String aValue) {
		this.sv2uSvAtrbFldType = aValue;
	}

	// ------------  sv2uFiller6Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=4, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=4, length=4)
	private Integer sv2uFiller6Ct;
	public Integer getSv2uFiller6Ct() {
		return sv2uFiller6Ct;
	}
	public void setSv2uFiller6Ct(Integer aValue) {
		this.sv2uFiller6Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// **********************
// End of Array Fields
// **********************



}