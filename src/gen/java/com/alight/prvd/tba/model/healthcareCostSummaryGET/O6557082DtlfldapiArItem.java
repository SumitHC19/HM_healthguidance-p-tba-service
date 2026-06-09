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
public class O6557082DtlfldapiArItem
{
// *************
// Single Fields
// *************
// ------------  o6557082DtlFldCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=1, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=1, length=60)
	private String o6557082DtlFldCdTx;
	public String getO6557082DtlFldCdTx() {
		return o6557082DtlFldCdTx;
	}
	public void setO6557082DtlFldCdTx(String aValue) {
		this.o6557082DtlFldCdTx = aValue;
	}

	// ------------  o6557082DtlFldAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=2, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=2, length=13, precision=2, signed=true)
	private Double o6557082DtlFldAt;
	public Double getO6557082DtlFldAt() {
		return o6557082DtlFldAt;
	}
	public void setO6557082DtlFldAt(Double aValue) {
		this.o6557082DtlFldAt = aValue;
	}

	// ------------  o6557082DtlFldDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=60)
	private String o6557082DtlFldDsplCdTx;
	public String getO6557082DtlFldDsplCdTx() {
		return o6557082DtlFldDsplCdTx;
	}
	public void setO6557082DtlFldDsplCdTx(String aValue) {
		this.o6557082DtlFldDsplCdTx = aValue;
	}

	// ------------  o6557082HstrDtlFldAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=4, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=4, length=13, precision=2, signed=true)
	private Double o6557082HstrDtlFldAt;
	public Double getO6557082HstrDtlFldAt() {
		return o6557082HstrDtlFldAt;
	}
	public void setO6557082HstrDtlFldAt(Double aValue) {
		this.o6557082HstrDtlFldAt = aValue;
	}

	// ------------  o6557082HstrdtlfldDsplTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=5, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=5, length=60)
	private String o6557082HstrdtlfldDsplTx;
	public String getO6557082HstrdtlfldDsplTx() {
		return o6557082HstrdtlfldDsplTx;
	}
	public void setO6557082HstrdtlfldDsplTx(String aValue) {
		this.o6557082HstrdtlfldDsplTx = aValue;
	}

	// ------------  o6557082Filler4Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=6, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=6, length=4)
	private Integer o6557082Filler4Ct;
	public Integer getO6557082Filler4Ct() {
		return o6557082Filler4Ct;
	}
	public void setO6557082Filler4Ct(Integer aValue) {
		this.o6557082Filler4Ct = aValue;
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