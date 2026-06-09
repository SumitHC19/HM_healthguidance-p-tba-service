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
 * Copybook = /home/HEWITT-NA/a1003267/git/healthguidance-p-tba-service/resources/copybooks/COMPUTEHEALTHCARECOSTSAPI.cpy 
 * Date = Fri Jan 10 19:19:39 IST 2020
 *
 */
package com.alight.prvd.tba.model.healthcareCostsGET;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;
import com.alight.util.data.marshall.meta.*;


@Aggregate()
@ResponseAggregate(name="COMPUTEHEALTHCARECOSTSAPI", version=1)
public class COMPUTEHEALTHCARECOSTSAPIResponse
{
// *************
// Single Fields
// *************
// ------------  oapi04ZipCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=1, length=9)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=1, length=9)
	private String oapi04ZipCd;
	public String getOapi04ZipCd() {
		return oapi04ZipCd;
	}
	public void setOapi04ZipCd(String aValue) {
		this.oapi04ZipCd = aValue;
	}

	// ------------  oapi04PlanId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=2, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=2, length=4, signed=false)
	private Integer oapi04PlanId;
	public Integer getOapi04PlanId() {
		return oapi04PlanId;
	}
	public void setOapi04PlanId(Integer aValue) {
		this.oapi04PlanId = aValue;
	}

	// ------------  oapi04QuesCpltDt    ----------------------------
	@com.alight.util.data.marshall.meta.LocalDateElement(order=3, length=10)
	@com.alight.util.data.marshall.meta.r3.LocalDateElement(order=3, length=10)
	private LocalDate oapi04QuesCpltDt;
	public LocalDate getOapi04QuesCpltDt() {
		return oapi04QuesCpltDt;
	}
	public void setOapi04QuesCpltDt(LocalDate aValue) {
		this.oapi04QuesCpltDt = aValue;
	}

	// ------------  oapi04MeeEstmCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=4, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=4, length=60)
	private String oapi04MeeEstmCd;
	public String getOapi04MeeEstmCd() {
		return oapi04MeeEstmCd;
	}
	public void setOapi04MeeEstmCd(String aValue) {
		this.oapi04MeeEstmCd = aValue;
	}

	// ------------  oapi04PlanYyBegdt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=5, length=10)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=5, length=10)
	private String oapi04PlanYyBegdt;
	public String getOapi04PlanYyBegdt() {
		return oapi04PlanYyBegdt;
	}
	public void setOapi04PlanYyBegdt(String aValue) {
		this.oapi04PlanYyBegdt = aValue;
	}

	// ------------  oapi04OptArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=6, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=6, length=4, signed=false)
	private Integer oapi04OptArCt;
	public Integer getOapi04OptArCt() {
		return oapi04OptArCt;
	}
	public void setOapi04OptArCt(Integer aValue) {
		this.oapi04OptArCt = aValue;
	}

	// ------------  oapi04Filler1Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=7, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=7, length=4)
	private Integer oapi04Filler1Ct;
	public Integer getOapi04Filler1Ct() {
		return oapi04Filler1Ct;
	}
	public void setOapi04Filler1Ct(Integer aValue) {
		this.oapi04Filler1Ct = aValue;
	}

	// ------------  oapi04Filler3Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=9, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=9, length=4)
	private Integer oapi04Filler3Ct;
	public Integer getOapi04Filler3Ct() {
		return oapi04Filler3Ct;
	}
	public void setOapi04Filler3Ct(Integer aValue) {
		this.oapi04Filler3Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  oapi04OptAr    ----------------------------
	@ChildAggregate(order=8, maxOccurs=50, counterFld="Oapi04OptArCt")
	private List<O7615084Oapi04OptArItem> oapi04OptAr;
	public List<O7615084Oapi04OptArItem> getOapi04OptAr() {
		return oapi04OptAr;
	}
	public void setOapi04OptAr(List<O7615084Oapi04OptArItem> aValue) {
		this.oapi04OptAr = aValue;
	}
	public void addOapi04OptArEntry(O7615084Oapi04OptArItem anItem) {
		if (this.oapi04OptAr == null) {
			this.oapi04OptAr = new ArrayList<O7615084Oapi04OptArItem>();
		}
		this.oapi04OptAr.add(anItem);
	}
	public O7615084Oapi04OptArItem getOapi04OptArEntry(int aIndex) {
		return oapi04OptAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}