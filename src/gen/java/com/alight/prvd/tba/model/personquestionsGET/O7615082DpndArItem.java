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
 * Copybook = /home/HEWITT-NA/a1003267/git/healthguidance-p-tba-service/src/main/resources/copybooks/c7615api_personQuestionsGET.cpy 
 * Date = Tue Aug 04 13:23:02 IST 2020
 *
 */
package com.alight.prvd.tba.model.personquestionsGET;

import java.time.LocalDate;
import com.alight.util.data.marshall.meta.*;

@Aggregate()
public class O7615082DpndArItem
{
// *************
// Single Fields
// *************
// ------------  o7615082CovPrsnIntnId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=9, signed=false)
	private Integer o7615082CovPrsnIntnId;
	public Integer getO7615082CovPrsnIntnId() {
		return o7615082CovPrsnIntnId;
	}
	public void setO7615082CovPrsnIntnId(Integer aValue) {
		this.o7615082CovPrsnIntnId = aValue;
	}

	// ------------  o7615082FrstNm    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=2, length=20)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=2, length=20)
	private String o7615082FrstNm;
	public String getO7615082FrstNm() {
		return o7615082FrstNm;
	}
	public void setO7615082FrstNm(String aValue) {
		this.o7615082FrstNm = aValue;
	}

	// ------------  o7615082MiddleNm    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=20)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=20)
	private String o7615082MiddleNm;
	public String getO7615082MiddleNm() {
		return o7615082MiddleNm;
	}
	public void setO7615082MiddleNm(String aValue) {
		this.o7615082MiddleNm = aValue;
	}

	// ------------  o7615082LastNm    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=4, length=20)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=4, length=20)
	private String o7615082LastNm;
	public String getO7615082LastNm() {
		return o7615082LastNm;
	}
	public void setO7615082LastNm(String aValue) {
		this.o7615082LastNm = aValue;
	}

	// ------------  o7615082LastSuffix    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=5, length=10)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=5, length=10)
	private String o7615082LastSuffix;
	public String getO7615082LastSuffix() {
		return o7615082LastSuffix;
	}
	public void setO7615082LastSuffix(String aValue) {
		this.o7615082LastSuffix = aValue;
	}

	// ------------  o7615082RltnCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=6, length=2)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=6, length=2)
	private String o7615082RltnCd;
	public String getO7615082RltnCd() {
		return o7615082RltnCd;
	}
	public void setO7615082RltnCd(String aValue) {
		this.o7615082RltnCd = aValue;
	}

	// ------------  o7615082RltnDescTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=7, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=7, length=60)
	private String o7615082RltnDescTx;
	public String getO7615082RltnDescTx() {
		return o7615082RltnDescTx;
	}
	public void setO7615082RltnDescTx(String aValue) {
		this.o7615082RltnDescTx = aValue;
	}

	// ------------  o7615082RltnTrnlTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=8, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=8, length=60)
	private String o7615082RltnTrnlTx;
	public String getO7615082RltnTrnlTx() {
		return o7615082RltnTrnlTx;
	}
	public void setO7615082RltnTrnlTx(String aValue) {
		this.o7615082RltnTrnlTx = aValue;
	}

	// ------------  o7615082AgeQy    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=9, length=10, precision=5, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=9, length=10, precision=5, signed=true)
	private Double o7615082AgeQy;
	public Double getO7615082AgeQy() {
		return o7615082AgeQy;
	}
	public void setO7615082AgeQy(Double aValue) {
		this.o7615082AgeQy = aValue;
	}

	// ------------  o7615082BrthDt    ----------------------------
	@com.alight.util.data.marshall.meta.LocalDateElement(order=10, length=10)
	@com.alight.util.data.marshall.meta.r3.LocalDateElement(order=10, length=10)
	private LocalDate o7615082BrthDt;
	public LocalDate getO7615082BrthDt() {
		return o7615082BrthDt;
	}
	public void setO7615082BrthDt(LocalDate aValue) {
		this.o7615082BrthDt = aValue;
	}

	// ------------  o7615082SexCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=11, length=1)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=11, length=1)
	private String o7615082SexCd;
	public String getO7615082SexCd() {
		return o7615082SexCd;
	}
	public void setO7615082SexCd(String aValue) {
		this.o7615082SexCd = aValue;
	}

	// ------------  o7615082MtrnEligCd    ----------------------------
	@com.alight.util.data.marshall.meta.BooleanElement(order=12)
	@com.alight.util.data.marshall.meta.r3.BooleanElement(order=12)
	private Boolean o7615082MtrnEligCd;
	public Boolean getO7615082MtrnEligCd() {
		return o7615082MtrnEligCd;
	}
	public void setO7615082MtrnEligCd(Boolean aValue) {
		this.o7615082MtrnEligCd = aValue;
	}

	// ------------  o7615082Filler5Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=13, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=13, length=4)
	private Integer o7615082Filler5Ct;
	public Integer getO7615082Filler5Ct() {
		return o7615082Filler5Ct;
	}
	public void setO7615082Filler5Ct(Integer aValue) {
		this.o7615082Filler5Ct = aValue;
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