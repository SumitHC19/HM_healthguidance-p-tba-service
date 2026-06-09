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

@Aggregate()
@RequestAggregate(name="SAVVIPLANDESIGNDATA", version=1)
public class SAVVIPLANDESIGNDATARequest
{
// *************
// Single Fields
// *************
// ------------  filler1Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=1, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=1, length=4)
	private Integer filler1Ct;
	public Integer getFiller1Ct() {
		return filler1Ct;
	}
	public void setFiller1Ct(Integer aValue) {
		this.filler1Ct = aValue;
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