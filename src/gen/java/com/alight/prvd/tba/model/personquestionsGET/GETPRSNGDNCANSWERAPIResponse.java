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
 * Copybook = /home/HEWITT-NA/a1004639/git/healthguidance-p-tba-service/src/main/resources/copybooks/c7615api_personQuestionsGET.cpy 
 * Date = Tue Dec 15 14:39:44 IST 2020
 *
 */
package com.alight.prvd.tba.model.personquestionsGET;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;
import com.alight.util.data.marshall.meta.*;


@Aggregate()
@ResponseAggregate(name="GETPRSNGDNCANSWERAPI", version=1)
public class GETPRSNGDNCANSWERAPIResponse
{
// *************
// Single Fields
// *************
// ------------  o7615082PlanId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=4, signed=false)
	private Integer o7615082PlanId;
	public Integer getO7615082PlanId() {
		return o7615082PlanId;
	}
	public void setO7615082PlanId(Integer aValue) {
		this.o7615082PlanId = aValue;
	}

	// ------------  o7615082EnrlActRefId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=2, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=2, length=9, signed=false)
	private Integer o7615082EnrlActRefId;
	public Integer getO7615082EnrlActRefId() {
		return o7615082EnrlActRefId;
	}
	public void setO7615082EnrlActRefId(Integer aValue) {
		this.o7615082EnrlActRefId = aValue;
	}

	// ------------  o7615082QuesCpltDt    ----------------------------
	@com.alight.util.data.marshall.meta.LocalDateElement(order=3, length=10)
	@com.alight.util.data.marshall.meta.r3.LocalDateElement(order=3, length=10)
	private LocalDate o7615082QuesCpltDt;
	public LocalDate getO7615082QuesCpltDt() {
		return o7615082QuesCpltDt;
	}
	public void setO7615082QuesCpltDt(LocalDate aValue) {
		this.o7615082QuesCpltDt = aValue;
	}

	// ------------  o7615082IsPriorCvCd    ----------------------------
	@com.alight.util.data.marshall.meta.BooleanElement(order=4)
	@com.alight.util.data.marshall.meta.r3.BooleanElement(order=4)
	private Boolean o7615082IsPriorCvCd;
	public Boolean getO7615082IsPriorCvCd() {
		return o7615082IsPriorCvCd;
	}
	public void setO7615082IsPriorCvCd(Boolean aValue) {
		this.o7615082IsPriorCvCd = aValue;
	}

	// ------------  o7615082SvutilArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=5, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=5, length=4, signed=false)
	private Integer o7615082SvutilArCt;
	public Integer getO7615082SvutilArCt() {
		return o7615082SvutilArCt;
	}
	public void setO7615082SvutilArCt(Integer aValue) {
		this.o7615082SvutilArCt = aValue;
	}

	// ------------  o7615082DpndArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=6, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=6, length=4, signed=false)
	private Integer o7615082DpndArCt;
	public Integer getO7615082DpndArCt() {
		return o7615082DpndArCt;
	}
	public void setO7615082DpndArCt(Integer aValue) {
		this.o7615082DpndArCt = aValue;
	}

	// ------------  o7615082Filler1Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=7, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=7, length=4)
	private Integer o7615082Filler1Ct;
	public Integer getO7615082Filler1Ct() {
		return o7615082Filler1Ct;
	}
	public void setO7615082Filler1Ct(Integer aValue) {
		this.o7615082Filler1Ct = aValue;
	}

	// ------------  o7615082Filler6Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=10, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=10, length=4)
	private Integer o7615082Filler6Ct;
	public Integer getO7615082Filler6Ct() {
		return o7615082Filler6Ct;
	}
	public void setO7615082Filler6Ct(Integer aValue) {
		this.o7615082Filler6Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  o7615082SvutilAr    ----------------------------
	@ChildAggregate(order=8, maxOccurs=28, counterFld="O7615082SvutilArCt")
	private List<O7615082SvutilArItem> o7615082SvutilAr;
	public List<O7615082SvutilArItem> getO7615082SvutilAr() {
		return o7615082SvutilAr;
	}
	public void setO7615082SvutilAr(List<O7615082SvutilArItem> aValue) {
		this.o7615082SvutilAr = aValue;
	}
	public void addO7615082SvutilArEntry(O7615082SvutilArItem anItem) {
		if (this.o7615082SvutilAr == null) {
			this.o7615082SvutilAr = new ArrayList<O7615082SvutilArItem>();
		}
		this.o7615082SvutilAr.add(anItem);
	}
	public O7615082SvutilArItem getO7615082SvutilArEntry(int aIndex) {
		return o7615082SvutilAr.get(aIndex);
	}


	// ------------  o7615082DpndAr    ----------------------------
	@ChildAggregate(order=9, maxOccurs=21, counterFld="O7615082DpndArCt")
	private List<O7615082DpndArItem> o7615082DpndAr;
	public List<O7615082DpndArItem> getO7615082DpndAr() {
		return o7615082DpndAr;
	}
	public void setO7615082DpndAr(List<O7615082DpndArItem> aValue) {
		this.o7615082DpndAr = aValue;
	}
	public void addO7615082DpndArEntry(O7615082DpndArItem anItem) {
		if (this.o7615082DpndAr == null) {
			this.o7615082DpndAr = new ArrayList<O7615082DpndArItem>();
		}
		this.o7615082DpndAr.add(anItem);
	}
	public O7615082DpndArItem getO7615082DpndArEntry(int aIndex) {
		return o7615082DpndAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}