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
import com.alight.prvd.tba.model.healthcareCostSummaryGET.O6557082DtlfldapiArItem;


@Aggregate()
public class O6557082HccsplandataapiArItem
{
// *************
// Single Fields
// *************
// ------------  o6557082PlanId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=4, signed=false)
	private Integer o6557082PlanId;
	public Integer getO6557082PlanId() {
		return o6557082PlanId;
	}
	public void setO6557082PlanId(Integer aValue) {
		this.o6557082PlanId = aValue;
	}

	// ------------  o6557082NoCvOptCd    ----------------------------
	@com.alight.util.data.marshall.meta.BooleanElement(order=2)
	@com.alight.util.data.marshall.meta.r3.BooleanElement(order=2)
	private Boolean o6557082NoCvOptCd;
	public Boolean getO6557082NoCvOptCd() {
		return o6557082NoCvOptCd;
	}
	public void setO6557082NoCvOptCd(Boolean aValue) {
		this.o6557082NoCvOptCd = aValue;
	}

	// ------------  o6557082HccvbnfttypecdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=60)
	private String o6557082HccvbnfttypecdTx;
	public String getO6557082HccvbnfttypecdTx() {
		return o6557082HccvbnfttypecdTx;
	}
	public void setO6557082HccvbnfttypecdTx(String aValue) {
		this.o6557082HccvbnfttypecdTx = aValue;
	}

	// ------------  o6557082CarrCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=4, length=6)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=4, length=6)
	private String o6557082CarrCd;
	public String getO6557082CarrCd() {
		return o6557082CarrCd;
	}
	public void setO6557082CarrCd(String aValue) {
		this.o6557082CarrCd = aValue;
	}

	// ------------  o6557082CarrPrcsNm    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=5, length=50)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=5, length=50)
	private String o6557082CarrPrcsNm;
	public String getO6557082CarrPrcsNm() {
		return o6557082CarrPrcsNm;
	}
	public void setO6557082CarrPrcsNm(String aValue) {
		this.o6557082CarrPrcsNm = aValue;
	}

	// ------------  o6557082PrfdVndrCd    ----------------------------
	@com.alight.util.data.marshall.meta.BooleanElement(order=6)
	@com.alight.util.data.marshall.meta.r3.BooleanElement(order=6)
	private Boolean o6557082PrfdVndrCd;
	public Boolean getO6557082PrfdVndrCd() {
		return o6557082PrfdVndrCd;
	}
	public void setO6557082PrfdVndrCd(Boolean aValue) {
		this.o6557082PrfdVndrCd = aValue;
	}

	// ------------  o6557082PlanSsoVlTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=7, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=7, length=60)
	private String o6557082PlanSsoVlTx;
	public String getO6557082PlanSsoVlTx() {
		return o6557082PlanSsoVlTx;
	}
	public void setO6557082PlanSsoVlTx(String aValue) {
		this.o6557082PlanSsoVlTx = aValue;
	}

	// ------------  o6557082PlanWebUrlTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=8, length=200)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=8, length=200)
	private String o6557082PlanWebUrlTx;
	public String getO6557082PlanWebUrlTx() {
		return o6557082PlanWebUrlTx;
	}
	public void setO6557082PlanWebUrlTx(String aValue) {
		this.o6557082PlanWebUrlTx = aValue;
	}

	// ------------  o6557082PlanFtnt1Cd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=9, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=9, length=60)
	private String o6557082PlanFtnt1Cd;
	public String getO6557082PlanFtnt1Cd() {
		return o6557082PlanFtnt1Cd;
	}
	public void setO6557082PlanFtnt1Cd(String aValue) {
		this.o6557082PlanFtnt1Cd = aValue;
	}

	// ------------  o6557082YourPlanPrAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=10, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=10, length=13, precision=2, signed=true)
	private Double o6557082YourPlanPrAt;
	public Double getO6557082YourPlanPrAt() {
		return o6557082YourPlanPrAt;
	}
	public void setO6557082YourPlanPrAt(Double aValue) {
		this.o6557082YourPlanPrAt = aValue;
	}

	// ------------  o6557082PlanPrDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=11, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=11, length=60)
	private String o6557082PlanPrDsplCdTx;
	public String getO6557082PlanPrDsplCdTx() {
		return o6557082PlanPrDsplCdTx;
	}
	public void setO6557082PlanPrDsplCdTx(String aValue) {
		this.o6557082PlanPrDsplCdTx = aValue;
	}

	// ------------  o6557082YourPrFtnt1Cd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=12, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=12, length=60)
	private String o6557082YourPrFtnt1Cd;
	public String getO6557082YourPrFtnt1Cd() {
		return o6557082YourPrFtnt1Cd;
	}
	public void setO6557082YourPrFtnt1Cd(String aValue) {
		this.o6557082YourPrFtnt1Cd = aValue;
	}

	// ------------  o6557082OopDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=13, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=13, length=60)
	private String o6557082OopDsplCdTx;
	public String getO6557082OopDsplCdTx() {
		return o6557082OopDsplCdTx;
	}
	public void setO6557082OopDsplCdTx(String aValue) {
		this.o6557082OopDsplCdTx = aValue;
	}

	// ------------  o6557082OopFtnt1Cd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=14, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=14, length=60)
	private String o6557082OopFtnt1Cd;
	public String getO6557082OopFtnt1Cd() {
		return o6557082OopFtnt1Cd;
	}
	public void setO6557082OopFtnt1Cd(String aValue) {
		this.o6557082OopFtnt1Cd = aValue;
	}

	// ------------  o6557082AsOfDt    ----------------------------
	@com.alight.util.data.marshall.meta.LocalDateElement(order=15, length=10)
	@com.alight.util.data.marshall.meta.r3.LocalDateElement(order=15, length=10)
	private LocalDate o6557082AsOfDt;
	public LocalDate getO6557082AsOfDt() {
		return o6557082AsOfDt;
	}
	public void setO6557082AsOfDt(LocalDate aValue) {
		this.o6557082AsOfDt = aValue;
	}

	// ------------  o6557082AnnDedAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=16, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=16, length=13, precision=2, signed=true)
	private Double o6557082AnnDedAt;
	public Double getO6557082AnnDedAt() {
		return o6557082AnnDedAt;
	}
	public void setO6557082AnnDedAt(Double aValue) {
		this.o6557082AnnDedAt = aValue;
	}

	// ------------  o6557082AnnDedDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=17, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=17, length=60)
	private String o6557082AnnDedDsplCdTx;
	public String getO6557082AnnDedDsplCdTx() {
		return o6557082AnnDedDsplCdTx;
	}
	public void setO6557082AnnDedDsplCdTx(String aValue) {
		this.o6557082AnnDedDsplCdTx = aValue;
	}

	// ------------  o6557082TotCpayAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=18, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=18, length=13, precision=2, signed=true)
	private Double o6557082TotCpayAt;
	public Double getO6557082TotCpayAt() {
		return o6557082TotCpayAt;
	}
	public void setO6557082TotCpayAt(Double aValue) {
		this.o6557082TotCpayAt = aValue;
	}

	// ------------  o6557082TotcpayDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=19, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=19, length=60)
	private String o6557082TotcpayDsplCdTx;
	public String getO6557082TotcpayDsplCdTx() {
		return o6557082TotcpayDsplCdTx;
	}
	public void setO6557082TotcpayDsplCdTx(String aValue) {
		this.o6557082TotcpayDsplCdTx = aValue;
	}

	// ------------  o6557082EePryrTotAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=20, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=20, length=13, precision=2, signed=true)
	private Double o6557082EePryrTotAt;
	public Double getO6557082EePryrTotAt() {
		return o6557082EePryrTotAt;
	}
	public void setO6557082EePryrTotAt(Double aValue) {
		this.o6557082EePryrTotAt = aValue;
	}

	// ------------  o6557082EePryrDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=21, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=21, length=60)
	private String o6557082EePryrDsplCdTx;
	public String getO6557082EePryrDsplCdTx() {
		return o6557082EePryrDsplCdTx;
	}
	public void setO6557082EePryrDsplCdTx(String aValue) {
		this.o6557082EePryrDsplCdTx = aValue;
	}

	// ------------  o6557082EePryrFtnt1Cd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=22, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=22, length=60)
	private String o6557082EePryrFtnt1Cd;
	public String getO6557082EePryrFtnt1Cd() {
		return o6557082EePryrFtnt1Cd;
	}
	public void setO6557082EePryrFtnt1Cd(String aValue) {
		this.o6557082EePryrFtnt1Cd = aValue;
	}

	// ------------  o6557082ErPryrTotAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=23, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=23, length=13, precision=2, signed=true)
	private Double o6557082ErPryrTotAt;
	public Double getO6557082ErPryrTotAt() {
		return o6557082ErPryrTotAt;
	}
	public void setO6557082ErPryrTotAt(Double aValue) {
		this.o6557082ErPryrTotAt = aValue;
	}

	// ------------  o6557082ErPryrDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=24, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=24, length=60)
	private String o6557082ErPryrDsplCdTx;
	public String getO6557082ErPryrDsplCdTx() {
		return o6557082ErPryrDsplCdTx;
	}
	public void setO6557082ErPryrDsplCdTx(String aValue) {
		this.o6557082ErPryrDsplCdTx = aValue;
	}

	// ------------  o6557082EeooppryrdsplcdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=25, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=25, length=60)
	private String o6557082EeooppryrdsplcdTx;
	public String getO6557082EeooppryrdsplcdTx() {
		return o6557082EeooppryrdsplcdTx;
	}
	public void setO6557082EeooppryrdsplcdTx(String aValue) {
		this.o6557082EeooppryrdsplcdTx = aValue;
	}

	// ------------  o6557082ErPdAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=26, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=26, length=13, precision=2, signed=true)
	private Double o6557082ErPdAt;
	public Double getO6557082ErPdAt() {
		return o6557082ErPdAt;
	}
	public void setO6557082ErPdAt(Double aValue) {
		this.o6557082ErPdAt = aValue;
	}

	// ------------  o6557082ErPdDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=27, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=27, length=60)
	private String o6557082ErPdDsplCdTx;
	public String getO6557082ErPdDsplCdTx() {
		return o6557082ErPdDsplCdTx;
	}
	public void setO6557082ErPdDsplCdTx(String aValue) {
		this.o6557082ErPdDsplCdTx = aValue;
	}

	// ------------  o6557082ErPdFtnt1Cd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=28, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=28, length=60)
	private String o6557082ErPdFtnt1Cd;
	public String getO6557082ErPdFtnt1Cd() {
		return o6557082ErPdFtnt1Cd;
	}
	public void setO6557082ErPdFtnt1Cd(String aValue) {
		this.o6557082ErPdFtnt1Cd = aValue;
	}

	// ------------  o6557082ErPdFtnt2Cd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=29, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=29, length=60)
	private String o6557082ErPdFtnt2Cd;
	public String getO6557082ErPdFtnt2Cd() {
		return o6557082ErPdFtnt2Cd;
	}
	public void setO6557082ErPdFtnt2Cd(String aValue) {
		this.o6557082ErPdFtnt2Cd = aValue;
	}

	// ------------  o6557082ErPremAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=30, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=30, length=13, precision=2, signed=true)
	private Double o6557082ErPremAt;
	public Double getO6557082ErPremAt() {
		return o6557082ErPremAt;
	}
	public void setO6557082ErPremAt(Double aValue) {
		this.o6557082ErPremAt = aValue;
	}

	// ------------  o6557082ErPremDsplCdTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=31, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=31, length=60)
	private String o6557082ErPremDsplCdTx;
	public String getO6557082ErPremDsplCdTx() {
		return o6557082ErPremDsplCdTx;
	}
	public void setO6557082ErPremDsplCdTx(String aValue) {
		this.o6557082ErPremDsplCdTx = aValue;
	}

	// ------------  o6557082DtlfldapiArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=32, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=32, length=4, signed=false)
	private Integer o6557082DtlfldapiArCt;
	public Integer getO6557082DtlfldapiArCt() {
		return o6557082DtlfldapiArCt;
	}
	public void setO6557082DtlfldapiArCt(Integer aValue) {
		this.o6557082DtlfldapiArCt = aValue;
	}

	// ------------  o6557082Filler3Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=33, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=33, length=4)
	private Integer o6557082Filler3Ct;
	public Integer getO6557082Filler3Ct() {
		return o6557082Filler3Ct;
	}
	public void setO6557082Filler3Ct(Integer aValue) {
		this.o6557082Filler3Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  o6557082DtlfldapiAr    ----------------------------
	@ChildAggregate(order=34, maxOccurs=12, counterFld="O6557082DtlfldapiArCt", variable=true)
	private List<O6557082DtlfldapiArItem> o6557082DtlfldapiAr;
	public List<O6557082DtlfldapiArItem> getO6557082DtlfldapiAr() {
		return o6557082DtlfldapiAr;
	}
	public void setO6557082DtlfldapiAr(List<O6557082DtlfldapiArItem> aValue) {
		this.o6557082DtlfldapiAr = aValue;
	}
	public void addO6557082DtlfldapiArEntry(O6557082DtlfldapiArItem anItem) {
		if (this.o6557082DtlfldapiAr == null) {
			this.o6557082DtlfldapiAr = new ArrayList<O6557082DtlfldapiArItem>();
		}
		this.o6557082DtlfldapiAr.add(anItem);
	}
	public O6557082DtlfldapiArItem getO6557082DtlfldapiArEntry(int aIndex) {
		return o6557082DtlfldapiAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}