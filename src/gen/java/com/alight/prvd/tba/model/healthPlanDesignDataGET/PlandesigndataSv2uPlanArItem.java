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
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uOptArItem;


@Aggregate()
public class PlandesigndataSv2uPlanArItem
{
// *************
// Single Fields
// *************
// ------------  sv2uPlanIdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=1, length=14)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=1, length=14)
	private String sv2uPlanIdTx;
	public String getSv2uPlanIdTx() {
		return sv2uPlanIdTx;
	}
	public void setSv2uPlanIdTx(String aValue) {
		this.sv2uPlanIdTx = aValue;
	}

	// ------------  sv2uPrdcTypeTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=2, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=2, length=60)
	private String sv2uPrdcTypeTx;
	public String getSv2uPrdcTypeTx() {
		return sv2uPrdcTypeTx;
	}
	public void setSv2uPrdcTypeTx(String aValue) {
		this.sv2uPrdcTypeTx = aValue;
	}

	// ------------  sv2uEfbegdt    ----------------------------
	@com.alight.util.data.marshall.meta.LocalDateElement(order=3, length=10)
	@com.alight.util.data.marshall.meta.r3.LocalDateElement(order=3, length=10)
	private LocalDate sv2uEfbegdt;
	public LocalDate getSv2uEfbegdt() {
		return sv2uEfbegdt;
	}
	public void setSv2uEfbegdt(LocalDate aValue) {
		this.sv2uEfbegdt = aValue;
	}

	// ------------  sv2uEfenddt    ----------------------------
	@com.alight.util.data.marshall.meta.LocalDateElement(order=4, length=10)
	@com.alight.util.data.marshall.meta.r3.LocalDateElement(order=4, length=10)
	private LocalDate sv2uEfenddt;
	public LocalDate getSv2uEfenddt() {
		return sv2uEfenddt;
	}
	public void setSv2uEfenddt(LocalDate aValue) {
		this.sv2uEfenddt = aValue;
	}

	// ------------  sv2uOptArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=5, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=5, length=4, signed=false)
	private Integer sv2uOptArCt;
	public Integer getSv2uOptArCt() {
		return sv2uOptArCt;
	}
	public void setSv2uOptArCt(Integer aValue) {
		this.sv2uOptArCt = aValue;
	}

	// ------------  sv2uFiller2Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=6, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=6, length=4)
	private Integer sv2uFiller2Ct;
	public Integer getSv2uFiller2Ct() {
		return sv2uFiller2Ct;
	}
	public void setSv2uFiller2Ct(Integer aValue) {
		this.sv2uFiller2Ct = aValue;
	}

	// ------------  sv2uFiller10Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=8, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=8, length=4)
	private Integer sv2uFiller10Ct;
	public Integer getSv2uFiller10Ct() {
		return sv2uFiller10Ct;
	}
	public void setSv2uFiller10Ct(Integer aValue) {
		this.sv2uFiller10Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  sv2uOptAr    ----------------------------
	@ChildAggregate(order=7, maxOccurs=50, counterFld="Sv2uOptArCt", variable=true)
	private List<PlandesigndataSv2uOptArItem> sv2uOptAr;
	public List<PlandesigndataSv2uOptArItem> getSv2uOptAr() {
		return sv2uOptAr;
	}
	public void setSv2uOptAr(List<PlandesigndataSv2uOptArItem> aValue) {
		this.sv2uOptAr = aValue;
	}
	public void addSv2uOptArEntry(PlandesigndataSv2uOptArItem anItem) {
		if (this.sv2uOptAr == null) {
			this.sv2uOptAr = new ArrayList<PlandesigndataSv2uOptArItem>();
		}
		this.sv2uOptAr.add(anItem);
	}
	public PlandesigndataSv2uOptArItem getSv2uOptArEntry(int aIndex) {
		return sv2uOptAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}