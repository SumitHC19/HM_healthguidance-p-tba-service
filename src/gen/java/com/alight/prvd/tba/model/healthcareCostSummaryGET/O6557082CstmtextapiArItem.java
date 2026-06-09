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
 * Copybook = /home/a1084370/git/HM_healthguidance-p-tba-service/src/main/resources/copybooks/C6557api_HealthCareCostSummaryGET.cpy 
 * Date = Thu Mar 27 15:52:16 IST 2025
 *
 */
package com.alight.prvd.tba.model.healthcareCostSummaryGET;

import java.util.ArrayList;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import com.alight.util.data.marshall.meta.*;
import com.alight.util.data.marshall.MarshallerConstants;

@Aggregate()
public class O6557082CstmtextapiArItem
{
// *************
// Single Fields
// *************
// ------------  o6557082CstmTextId    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=1, length=18)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=1, length=18)
	private String o6557082CstmTextId;
	public String getO6557082CstmTextId() {
		return o6557082CstmTextId;
	}
	public void setO6557082CstmTextId(String aValue) {
		this.o6557082CstmTextId = aValue;
	}

	// ------------  o6557082CstmVlTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=2, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=2, length=30)
	private String o6557082CstmVlTx;
	public String getO6557082CstmVlTx() {
		return o6557082CstmVlTx;
	}
	public void setO6557082CstmVlTx(String aValue) {
		this.o6557082CstmVlTx = aValue;
	}

	// ------------  o6557082Filler5Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=3, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=3, length=4)
	private Integer o6557082Filler5Ct;
	public Integer getO6557082Filler5Ct() {
		return o6557082Filler5Ct;
	}
	public void setO6557082Filler5Ct(Integer aValue) {
		this.o6557082Filler5Ct = aValue;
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