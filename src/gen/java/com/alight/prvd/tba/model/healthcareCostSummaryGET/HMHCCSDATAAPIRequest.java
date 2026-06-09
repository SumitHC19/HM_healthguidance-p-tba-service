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
@RequestAggregate(name="HMHCCSDATAAPI", version=1)
public class HMHCCSDATAAPIRequest
{
// *************
// Single Fields
// *************
// ------------  i6557082Efdt    ----------------------------
	@com.alight.util.data.marshall.meta.LocalDateElement(order=1, length=10)
	@com.alight.util.data.marshall.meta.r3.LocalDateElement(order=1, length=10)
	private LocalDate i6557082Efdt;
	public LocalDate getI6557082Efdt() {
		return i6557082Efdt;
	}
	public void setI6557082Efdt(LocalDate aValue) {
		this.i6557082Efdt = aValue;
	}

	// ------------  i6557082Filler1Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=2, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=2, length=4)
	private Integer i6557082Filler1Ct;
	public Integer getI6557082Filler1Ct() {
		return i6557082Filler1Ct;
	}
	public void setI6557082Filler1Ct(Integer aValue) {
		this.i6557082Filler1Ct = aValue;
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