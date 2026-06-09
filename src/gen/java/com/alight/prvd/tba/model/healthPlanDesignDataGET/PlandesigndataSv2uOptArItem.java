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
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uNtwrArItem;


@Aggregate()
public class PlandesigndataSv2uOptArItem
{
// *************
// Single Fields
// *************
// ------------  sv2uOptId    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=1, length=9)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=1, length=9)
	private String sv2uOptId;
	public String getSv2uOptId() {
		return sv2uOptId;
	}
	public void setSv2uOptId(String aValue) {
		this.sv2uOptId = aValue;
	}

	// ------------  sv2uOptTypeTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=2, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=2, length=60)
	private String sv2uOptTypeTx;
	public String getSv2uOptTypeTx() {
		return sv2uOptTypeTx;
	}
	public void setSv2uOptTypeTx(String aValue) {
		this.sv2uOptTypeTx = aValue;
	}

	// ------------  sv2uCvId    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=9)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=9)
	private String sv2uCvId;
	public String getSv2uCvId() {
		return sv2uCvId;
	}
	public void setSv2uCvId(String aValue) {
		this.sv2uCvId = aValue;
	}

	// ------------  sv2uCmpsPldsId    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=4, length=9)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=4, length=9)
	private String sv2uCmpsPldsId;
	public String getSv2uCmpsPldsId() {
		return sv2uCmpsPldsId;
	}
	public void setSv2uCmpsPldsId(String aValue) {
		this.sv2uCmpsPldsId = aValue;
	}

	// ------------  sv2uHcCarrPrcsId    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=5, length=9)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=5, length=9)
	private String sv2uHcCarrPrcsId;
	public String getSv2uHcCarrPrcsId() {
		return sv2uHcCarrPrcsId;
	}
	public void setSv2uHcCarrPrcsId(String aValue) {
		this.sv2uHcCarrPrcsId = aValue;
	}

	// ------------  sv2uNtwrArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=6, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=6, length=4, signed=false)
	private Integer sv2uNtwrArCt;
	public Integer getSv2uNtwrArCt() {
		return sv2uNtwrArCt;
	}
	public void setSv2uNtwrArCt(Integer aValue) {
		this.sv2uNtwrArCt = aValue;
	}

	// ------------  sv2uFiller3Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=7, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=7, length=4)
	private Integer sv2uFiller3Ct;
	public Integer getSv2uFiller3Ct() {
		return sv2uFiller3Ct;
	}
	public void setSv2uFiller3Ct(Integer aValue) {
		this.sv2uFiller3Ct = aValue;
	}

	// ------------  sv2uFiller9Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=9, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=9, length=4)
	private Integer sv2uFiller9Ct;
	public Integer getSv2uFiller9Ct() {
		return sv2uFiller9Ct;
	}
	public void setSv2uFiller9Ct(Integer aValue) {
		this.sv2uFiller9Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  sv2uNtwrAr    ----------------------------
	@ChildAggregate(order=8, maxOccurs=2, counterFld="Sv2uNtwrArCt", variable=true)
	private List<PlandesigndataSv2uNtwrArItem> sv2uNtwrAr;
	public List<PlandesigndataSv2uNtwrArItem> getSv2uNtwrAr() {
		return sv2uNtwrAr;
	}
	public void setSv2uNtwrAr(List<PlandesigndataSv2uNtwrArItem> aValue) {
		this.sv2uNtwrAr = aValue;
	}
	public void addSv2uNtwrArEntry(PlandesigndataSv2uNtwrArItem anItem) {
		if (this.sv2uNtwrAr == null) {
			this.sv2uNtwrAr = new ArrayList<PlandesigndataSv2uNtwrArItem>();
		}
		this.sv2uNtwrAr.add(anItem);
	}
	public PlandesigndataSv2uNtwrArItem getSv2uNtwrArEntry(int aIndex) {
		return sv2uNtwrAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}