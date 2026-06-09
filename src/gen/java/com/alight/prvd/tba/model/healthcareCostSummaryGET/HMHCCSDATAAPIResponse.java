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
import com.alight.prvd.tba.model.healthcareCostSummaryGET.O6557082CstmtextapiArItem;
import com.alight.prvd.tba.model.healthcareCostSummaryGET.O6557082HccsplandataapiArItem;


@Aggregate()
@ResponseAggregate(name="HMHCCSDATAAPI", version=1)
public class HMHCCSDATAAPIResponse
{
// *************
// Single Fields
// *************
// ------------  o6557082ErDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=1, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=1, length=60)
	private String o6557082ErDsplCdTx;
	public String getO6557082ErDsplCdTx() {
		return o6557082ErDsplCdTx;
	}
	public void setO6557082ErDsplCdTx(String aValue) {
		this.o6557082ErDsplCdTx = aValue;
	}

	// ------------  o6557082VsnDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=2, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=2, length=60)
	private String o6557082VsnDsplCdTx;
	public String getO6557082VsnDsplCdTx() {
		return o6557082VsnDsplCdTx;
	}
	public void setO6557082VsnDsplCdTx(String aValue) {
		this.o6557082VsnDsplCdTx = aValue;
	}

	// ------------  o6557082HcsaDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=60)
	private String o6557082HcsaDsplCdTx;
	public String getO6557082HcsaDsplCdTx() {
		return o6557082HcsaDsplCdTx;
	}
	public void setO6557082HcsaDsplCdTx(String aValue) {
		this.o6557082HcsaDsplCdTx = aValue;
	}

	// ------------  o6557082HstrDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=4, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=4, length=60)
	private String o6557082HstrDsplCdTx;
	public String getO6557082HstrDsplCdTx() {
		return o6557082HstrDsplCdTx;
	}
	public void setO6557082HstrDsplCdTx(String aValue) {
		this.o6557082HstrDsplCdTx = aValue;
	}

	// ------------  o6557082HccsplandataarCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=5, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=5, length=4, signed=false)
	private Integer o6557082HccsplandataarCt;
	public Integer getO6557082HccsplandataarCt() {
		return o6557082HccsplandataarCt;
	}
	public void setO6557082HccsplandataarCt(Integer aValue) {
		this.o6557082HccsplandataarCt = aValue;
	}

	// ------------  o6557082SkipCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=6, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=6, length=4, signed=false)
	private Integer o6557082SkipCt;
	public Integer getO6557082SkipCt() {
		return o6557082SkipCt;
	}
	public void setO6557082SkipCt(Integer aValue) {
		this.o6557082SkipCt = aValue;
	}

	// ------------  o6557082CstmtextArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=7, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=7, length=4, signed=false)
	private Integer o6557082CstmtextArCt;
	public Integer getO6557082CstmtextArCt() {
		return o6557082CstmtextArCt;
	}
	public void setO6557082CstmtextArCt(Integer aValue) {
		this.o6557082CstmtextArCt = aValue;
	}

	// ------------  o6557082Filler2Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=9, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=9, length=4)
	private Integer o6557082Filler2Ct;
	public Integer getO6557082Filler2Ct() {
		return o6557082Filler2Ct;
	}
	public void setO6557082Filler2Ct(Integer aValue) {
		this.o6557082Filler2Ct = aValue;
	}

	// ------------  o6557082Filler8Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=11, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=11, length=4)
	private Integer o6557082Filler8Ct;
	public Integer getO6557082Filler8Ct() {
		return o6557082Filler8Ct;
	}
	public void setO6557082Filler8Ct(Integer aValue) {
		this.o6557082Filler8Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  o6557082CstmtextapiAr    ----------------------------
	@ChildAggregate(order=8, maxOccurs=10, counterFld="O6557082CstmtextArCt", variable=true)
	private List<O6557082CstmtextapiArItem> o6557082CstmtextapiAr;
	public List<O6557082CstmtextapiArItem> getO6557082CstmtextapiAr() {
		return o6557082CstmtextapiAr;
	}
	public void setO6557082CstmtextapiAr(List<O6557082CstmtextapiArItem> aValue) {
		this.o6557082CstmtextapiAr = aValue;
	}
	public void addO6557082CstmtextapiArEntry(O6557082CstmtextapiArItem anItem) {
		if (this.o6557082CstmtextapiAr == null) {
			this.o6557082CstmtextapiAr = new ArrayList<O6557082CstmtextapiArItem>();
		}
		this.o6557082CstmtextapiAr.add(anItem);
	}
	public O6557082CstmtextapiArItem getO6557082CstmtextapiArEntry(int aIndex) {
		return o6557082CstmtextapiAr.get(aIndex);
	}


	// ------------  o6557082HccsplandataapiAr    ----------------------------
	@ChildAggregate(order=10, maxOccurs=10, counterFld="O6557082HccsplandataarCt", variable=true)
	private List<O6557082HccsplandataapiArItem> o6557082HccsplandataapiAr;
	public List<O6557082HccsplandataapiArItem> getO6557082HccsplandataapiAr() {
		return o6557082HccsplandataapiAr;
	}
	public void setO6557082HccsplandataapiAr(List<O6557082HccsplandataapiArItem> aValue) {
		this.o6557082HccsplandataapiAr = aValue;
	}
	public void addO6557082HccsplandataapiArEntry(O6557082HccsplandataapiArItem anItem) {
		if (this.o6557082HccsplandataapiAr == null) {
			this.o6557082HccsplandataapiAr = new ArrayList<O6557082HccsplandataapiArItem>();
		}
		this.o6557082HccsplandataapiAr.add(anItem);
	}
	public O6557082HccsplandataapiArItem getO6557082HccsplandataapiArEntry(int aIndex) {
		return o6557082HccsplandataapiAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}