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
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uPlanArItem;


@Aggregate()
@ResponseAggregate(name="SAVVIPLANDESIGNDATA", version=1)
public class SAVVIPLANDESIGNDATAResponse
{
// *************
// Single Fields
// *************
// ------------  sv2uPlanArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=4, signed=false)
	private Integer sv2uPlanArCt;
	public Integer getSv2uPlanArCt() {
		return sv2uPlanArCt;
	}
	public void setSv2uPlanArCt(Integer aValue) {
		this.sv2uPlanArCt = aValue;
	}

	// ------------  sv2uFiller1Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=2, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=2, length=4)
	private Integer sv2uFiller1Ct;
	public Integer getSv2uFiller1Ct() {
		return sv2uFiller1Ct;
	}
	public void setSv2uFiller1Ct(Integer aValue) {
		this.sv2uFiller1Ct = aValue;
	}

	// ------------  sv2uFiller11Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=4, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=4, length=4)
	private Integer sv2uFiller11Ct;
	public Integer getSv2uFiller11Ct() {
		return sv2uFiller11Ct;
	}
	public void setSv2uFiller11Ct(Integer aValue) {
		this.sv2uFiller11Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  sv2uPlanAr    ----------------------------
	@ChildAggregate(order=3, maxOccurs=10, counterFld="Sv2uPlanArCt", variable=true)
	private List<PlandesigndataSv2uPlanArItem> sv2uPlanAr;
	public List<PlandesigndataSv2uPlanArItem> getSv2uPlanAr() {
		return sv2uPlanAr;
	}
	public void setSv2uPlanAr(List<PlandesigndataSv2uPlanArItem> aValue) {
		this.sv2uPlanAr = aValue;
	}
	public void addSv2uPlanArEntry(PlandesigndataSv2uPlanArItem anItem) {
		if (this.sv2uPlanAr == null) {
			this.sv2uPlanAr = new ArrayList<PlandesigndataSv2uPlanArItem>();
		}
		this.sv2uPlanAr.add(anItem);
	}
	public PlandesigndataSv2uPlanArItem getSv2uPlanArEntry(int aIndex) {
		return sv2uPlanAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}