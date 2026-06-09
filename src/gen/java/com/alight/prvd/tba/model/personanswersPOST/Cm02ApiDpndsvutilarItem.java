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
 * Copybook = /home/HEWITT-NA/a1003267/git/healthguidance-p-tba-service/src/main/resources/copybooks/c7615Papi_personAnswersPOST.cpy 
 * Date = Tue Aug 04 13:25:38 IST 2020
 *
 */
package com.alight.prvd.tba.model.personanswersPOST;

import com.alight.util.data.marshall.meta.Aggregate;
import com.alight.util.data.marshall.meta.BooleanElement;
import com.alight.util.data.marshall.meta.IntegerElement;
import com.alight.util.data.marshall.meta.StringElement;

@Aggregate()
public class Cm02ApiDpndsvutilarItem
{
// *************
// Single Fields
// *************
// ------------  cm02ApiCvPrsnIntnId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=9, signed=false)
	private Integer cm02ApiCvPrsnIntnId;
	public Integer getCm02ApiCvPrsnIntnId() {
		return cm02ApiCvPrsnIntnId;
	}
	public void setCm02ApiCvPrsnIntnId(Integer aValue) {
		this.cm02ApiCvPrsnIntnId = aValue;
	}

	// ------------  cm02ApiCmSvId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=2, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=2, length=4, signed=false)
	private Integer cm02ApiCmSvId;
	public Integer getCm02ApiCmSvId() {
		return cm02ApiCmSvId;
	}
	public void setCm02ApiCmSvId(Integer aValue) {
		this.cm02ApiCmSvId = aValue;
	}

	// ------------  cm02ApiSvQy    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=3, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=3, length=4, signed=false)
	private Integer cm02ApiSvQy;
	public Integer getCm02ApiSvQy() {
		return cm02ApiSvQy;
	}
	public void setCm02ApiSvQy(Integer aValue) {
		this.cm02ApiSvQy = aValue;
	}

	// ------------  cm02ApiMeeEstmCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=4, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=4, length=30)
	private String cm02ApiMeeEstmCd;
	public String getCm02ApiMeeEstmCd() {
		return cm02ApiMeeEstmCd;
	}
	public void setCm02ApiMeeEstmCd(String aValue) {
		this.cm02ApiMeeEstmCd = aValue;
	}

	// ------------  cm02ApiFiller1Cd    ----------------------------
	@com.alight.util.data.marshall.meta.BooleanElement(order=5)
	@com.alight.util.data.marshall.meta.r3.BooleanElement(order=5)
	private Boolean cm02ApiFiller1Cd;
	public Boolean getCm02ApiFiller1Cd() {
		return cm02ApiFiller1Cd;
	}
	public void setCm02ApiFiller1Cd(Boolean aValue) {
		this.cm02ApiFiller1Cd = aValue;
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