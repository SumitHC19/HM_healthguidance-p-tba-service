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
import com.alight.util.data.marshall.meta.RequestAggregate;
import com.alight.util.data.marshall.meta.StringElement;

@Aggregate()
@RequestAggregate(name="GETPRSNGDNCANSWERAPI", version=1)
public class GETPRSNGDNCANSWERAPIRequest
{
// *************
// Single Fields
// *************
// ------------  i7615082ActRefNmbrId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=9, signed=false)
	private Integer i7615082ActRefNmbrId;
	public Integer getI7615082ActRefNmbrId() {
		return i7615082ActRefNmbrId;
	}
	public void setI7615082ActRefNmbrId(Integer aValue) {
		this.i7615082ActRefNmbrId = aValue;
	}

	// ------------  i7615082PlanId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=2, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=2, length=4, signed=false)
	private Integer i7615082PlanId;
	public Integer getI7615082PlanId() {
		return i7615082PlanId;
	}
	public void setI7615082PlanId(Integer aValue) {
		this.i7615082PlanId = aValue;
	}

	// ------------  i7615082MeeGdncCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=30)
	private String i7615082MeeGdncCd;
	public String getI7615082MeeGdncCd() {
		return i7615082MeeGdncCd;
	}
	public void setI7615082MeeGdncCd(String aValue) {
		this.i7615082MeeGdncCd = aValue;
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