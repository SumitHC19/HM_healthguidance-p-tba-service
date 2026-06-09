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
 * Copybook = /home/HEWITT-NA/a1004639/git/healthguidance-p-tba-service/src/main/resources/copybooks/c7615ap1_computeHealthcareCostsAPI.cpy 
 * Date = Wed Aug 12 21:11:48 IST 2020
 *
 */
package com.alight.prvd.tba.model.healthcareCostsGET;

import com.alight.util.data.marshall.meta.*;

@Aggregate()
@RequestAggregate(name="COMPUTEHEALTHCARECOSTSAPI", version=1)
public class COMPUTEHEALTHCARECOSTSAPIRequest
{
// *************
// Single Fields
// *************
// ------------  iapi04PlanId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=4, signed=false)
	private Integer iapi04PlanId;
	public Integer getIapi04PlanId() {
		return iapi04PlanId;
	}
	public void setIapi04PlanId(Integer aValue) {
		this.iapi04PlanId = aValue;
	}

	// ------------  iapi04MeeGdncCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=2, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=2, length=30)
	private String iapi04MeeGdncCd;
	public String getIapi04MeeGdncCd() {
		return iapi04MeeGdncCd;
	}
	public void setIapi04MeeGdncCd(String aValue) {
		this.iapi04MeeGdncCd = aValue;
	}

	// ------------  iapi04FillerCd    ----------------------------
	@com.alight.util.data.marshall.meta.FillerElement(order=3, length=1)
	@com.alight.util.data.marshall.meta.r3.FillerElement(order=3, length=1)
	private String iapi04FillerCd;
	public String getIapi04FillerCd() {
		return iapi04FillerCd;
	}
	public void setIapi04FillerCd(String aValue) {
		this.iapi04FillerCd = aValue;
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