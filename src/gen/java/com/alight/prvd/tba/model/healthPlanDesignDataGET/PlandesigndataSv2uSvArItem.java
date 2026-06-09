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
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvAtrbArItem;


@Aggregate()
public class PlandesigndataSv2uSvArItem
{
// *************
// Single Fields
// *************
// ------------  sv2uSvTypeTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=1, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=1, length=30)
	private String sv2uSvTypeTx;
	public String getSv2uSvTypeTx() {
		return sv2uSvTypeTx;
	}
	public void setSv2uSvTypeTx(String aValue) {
		this.sv2uSvTypeTx = aValue;
	}

	// ------------  sv2uDataId    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=2, length=9)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=2, length=9)
	private String sv2uDataId;
	public String getSv2uDataId() {
		return sv2uDataId;
	}
	public void setSv2uDataId(String aValue) {
		this.sv2uDataId = aValue;
	}

	// ------------  sv2uDataElmTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=200)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=200)
	private String sv2uDataElmTx;
	public String getSv2uDataElmTx() {
		return sv2uDataElmTx;
	}
	public void setSv2uDataElmTx(String aValue) {
		this.sv2uDataElmTx = aValue;
	}

	// ------------  sv2uSvAtrbArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=4, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=4, length=4, signed=false)
	private Integer sv2uSvAtrbArCt;
	public Integer getSv2uSvAtrbArCt() {
		return sv2uSvAtrbArCt;
	}
	public void setSv2uSvAtrbArCt(Integer aValue) {
		this.sv2uSvAtrbArCt = aValue;
	}

	// ------------  sv2uFiller5Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=5, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=5, length=4)
	private Integer sv2uFiller5Ct;
	public Integer getSv2uFiller5Ct() {
		return sv2uFiller5Ct;
	}
	public void setSv2uFiller5Ct(Integer aValue) {
		this.sv2uFiller5Ct = aValue;
	}

	// ------------  sv2uFiller7Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=7, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=7, length=4)
	private Integer sv2uFiller7Ct;
	public Integer getSv2uFiller7Ct() {
		return sv2uFiller7Ct;
	}
	public void setSv2uFiller7Ct(Integer aValue) {
		this.sv2uFiller7Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  sv2uSvAtrbAr    ----------------------------
	@ChildAggregate(order=6, maxOccurs=100, counterFld="Sv2uSvAtrbArCt", variable=true)
	private List<PlandesigndataSv2uSvAtrbArItem> sv2uSvAtrbAr;
	public List<PlandesigndataSv2uSvAtrbArItem> getSv2uSvAtrbAr() {
		return sv2uSvAtrbAr;
	}
	public void setSv2uSvAtrbAr(List<PlandesigndataSv2uSvAtrbArItem> aValue) {
		this.sv2uSvAtrbAr = aValue;
	}
	public void addSv2uSvAtrbArEntry(PlandesigndataSv2uSvAtrbArItem anItem) {
		if (this.sv2uSvAtrbAr == null) {
			this.sv2uSvAtrbAr = new ArrayList<PlandesigndataSv2uSvAtrbArItem>();
		}
		this.sv2uSvAtrbAr.add(anItem);
	}
	public PlandesigndataSv2uSvAtrbArItem getSv2uSvAtrbArEntry(int aIndex) {
		return sv2uSvAtrbAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}