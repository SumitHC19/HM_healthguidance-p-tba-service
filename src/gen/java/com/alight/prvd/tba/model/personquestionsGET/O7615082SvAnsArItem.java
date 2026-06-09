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

import com.alight.util.data.marshall.meta.Aggregate;
import com.alight.util.data.marshall.meta.IntegerElement;
import com.alight.util.data.marshall.meta.SkipCountElement;
import com.alight.util.data.marshall.meta.StringElement;

@Aggregate()
public class O7615082SvAnsArItem
{
// *************
// Single Fields
// *************
// ------------  o7615082CvPrsnIntnId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=9, signed=false)
	private Integer o7615082CvPrsnIntnId;
	public Integer getO7615082CvPrsnIntnId() {
		return o7615082CvPrsnIntnId;
	}
	public void setO7615082CvPrsnIntnId(Integer aValue) {
		this.o7615082CvPrsnIntnId = aValue;
	}

	// ------------  o7615082CstmSvQy    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=2, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=2, length=4, signed=false)
	private Integer o7615082CstmSvQy;
	public Integer getO7615082CstmSvQy() {
		return o7615082CstmSvQy;
	}
	public void setO7615082CstmSvQy(Integer aValue) {
		this.o7615082CstmSvQy = aValue;
	}

	// ------------  o7615082PrevSvQy    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=3, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=3, length=4, signed=false)
	private Integer o7615082PrevSvQy;
	public Integer getO7615082PrevSvQy() {
		return o7615082PrevSvQy;
	}
	public void setO7615082PrevSvQy(Integer aValue) {
		this.o7615082PrevSvQy = aValue;
	}

	// ------------  o7615082NtnlSvQy    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=4, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=4, length=4, signed=false)
	private Integer o7615082NtnlSvQy;
	public Integer getO7615082NtnlSvQy() {
		return o7615082NtnlSvQy;
	}
	public void setO7615082NtnlSvQy(Integer aValue) {
		this.o7615082NtnlSvQy = aValue;
	}

	// ------------  o7615082MeeEstmCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=5, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=5, length=30)
	private String o7615082MeeEstmCd;
	public String getO7615082MeeEstmCd() {
		return o7615082MeeEstmCd;
	}
	public void setO7615082MeeEstmCd(String aValue) {
		this.o7615082MeeEstmCd = aValue;
	}

	// ------------  o7615082Filler3Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=6, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=6, length=4)
	private Integer o7615082Filler3Ct;
	public Integer getO7615082Filler3Ct() {
		return o7615082Filler3Ct;
	}
	public void setO7615082Filler3Ct(Integer aValue) {
		this.o7615082Filler3Ct = aValue;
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