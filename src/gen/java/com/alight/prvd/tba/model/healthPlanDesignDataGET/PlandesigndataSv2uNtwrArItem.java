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
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvArItem;


@Aggregate()
public class PlandesigndataSv2uNtwrArItem
{
// *************
// Single Fields
// *************
// ------------  sv2uNtwrTypeTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=1, length=15)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=1, length=15)
	private String sv2uNtwrTypeTx;
	public String getSv2uNtwrTypeTx() {
		return sv2uNtwrTypeTx;
	}
	public void setSv2uNtwrTypeTx(String aValue) {
		this.sv2uNtwrTypeTx = aValue;
	}

	// ------------  sv2uAddldataId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=2, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=2, length=4, signed=false)
	private Integer sv2uAddldataId;
	public Integer getSv2uAddldataId() {
		return sv2uAddldataId;
	}
	public void setSv2uAddldataId(Integer aValue) {
		this.sv2uAddldataId = aValue;
	}

	// ------------  sv2uAddldataTitlTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=60)
	private String sv2uAddldataTitlTx;
	public String getSv2uAddldataTitlTx() {
		return sv2uAddldataTitlTx;
	}
	public void setSv2uAddldataTitlTx(String aValue) {
		this.sv2uAddldataTitlTx = aValue;
	}

	// ------------  sv2uHasPvcrCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=4, length=1)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=4, length=1)
	private String sv2uHasPvcrCd;
	public String getSv2uHasPvcrCd() {
		return sv2uHasPvcrCd;
	}
	public void setSv2uHasPvcrCd(String aValue) {
		this.sv2uHasPvcrCd = aValue;
	}

	// ------------  sv2uIsCopayDed    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=5, length=1)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=5, length=1)
	private String sv2uIsCopayDed;
	public String getSv2uIsCopayDed() {
		return sv2uIsCopayDed;
	}
	public void setSv2uIsCopayDed(String aValue) {
		this.sv2uIsCopayDed = aValue;
	}

	// ------------  sv2uOnlyCvEnumSv    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=6, length=1)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=6, length=1)
	private String sv2uOnlyCvEnumSv;
	public String getSv2uOnlyCvEnumSv() {
		return sv2uOnlyCvEnumSv;
	}
	public void setSv2uOnlyCvEnumSv(String aValue) {
		this.sv2uOnlyCvEnumSv = aValue;
	}

	// ------------  sv2uCinsPt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=7, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=7, length=30)
	private String sv2uCinsPt;
	public String getSv2uCinsPt() {
		return sv2uCinsPt;
	}
	public void setSv2uCinsPt(String aValue) {
		this.sv2uCinsPt = aValue;
	}

	// ------------  sv2uCopayAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=8, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=8, length=30)
	private String sv2uCopayAt;
	public String getSv2uCopayAt() {
		return sv2uCopayAt;
	}
	public void setSv2uCopayAt(String aValue) {
		this.sv2uCopayAt = aValue;
	}

	// ------------  sv2uIndvAnnDedAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=9, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=9, length=30)
	private String sv2uIndvAnnDedAt;
	public String getSv2uIndvAnnDedAt() {
		return sv2uIndvAnnDedAt;
	}
	public void setSv2uIndvAnnDedAt(String aValue) {
		this.sv2uIndvAnnDedAt = aValue;
	}

	// ------------  sv2uSnglAnnDedAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=10, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=10, length=30)
	private String sv2uSnglAnnDedAt;
	public String getSv2uSnglAnnDedAt() {
		return sv2uSnglAnnDedAt;
	}
	public void setSv2uSnglAnnDedAt(String aValue) {
		this.sv2uSnglAnnDedAt = aValue;
	}

	// ------------  sv2uFmlyAnnDedAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=11, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=11, length=30)
	private String sv2uFmlyAnnDedAt;
	public String getSv2uFmlyAnnDedAt() {
		return sv2uFmlyAnnDedAt;
	}
	public void setSv2uFmlyAnnDedAt(String aValue) {
		this.sv2uFmlyAnnDedAt = aValue;
	}

	// ------------  sv2uIndvOopMaxAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=12, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=12, length=30)
	private String sv2uIndvOopMaxAt;
	public String getSv2uIndvOopMaxAt() {
		return sv2uIndvOopMaxAt;
	}
	public void setSv2uIndvOopMaxAt(String aValue) {
		this.sv2uIndvOopMaxAt = aValue;
	}

	// ------------  sv2uSnglOopMaxAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=13, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=13, length=30)
	private String sv2uSnglOopMaxAt;
	public String getSv2uSnglOopMaxAt() {
		return sv2uSnglOopMaxAt;
	}
	public void setSv2uSnglOopMaxAt(String aValue) {
		this.sv2uSnglOopMaxAt = aValue;
	}

	// ------------  sv2uFmlyOopMaxAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=14, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=14, length=30)
	private String sv2uFmlyOopMaxAt;
	public String getSv2uFmlyOopMaxAt() {
		return sv2uFmlyOopMaxAt;
	}
	public void setSv2uFmlyOopMaxAt(String aValue) {
		this.sv2uFmlyOopMaxAt = aValue;
	}

	// ------------  sv2uIndvAnnLmtAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=15, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=15, length=30)
	private String sv2uIndvAnnLmtAt;
	public String getSv2uIndvAnnLmtAt() {
		return sv2uIndvAnnLmtAt;
	}
	public void setSv2uIndvAnnLmtAt(String aValue) {
		this.sv2uIndvAnnLmtAt = aValue;
	}

	// ------------  sv2uFmlyAnnLmtAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=16, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=16, length=30)
	private String sv2uFmlyAnnLmtAt;
	public String getSv2uFmlyAnnLmtAt() {
		return sv2uFmlyAnnLmtAt;
	}
	public void setSv2uFmlyAnnLmtAt(String aValue) {
		this.sv2uFmlyAnnLmtAt = aValue;
	}

	// ------------  sv2uSubsWlnsBnftAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=17, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=17, length=30)
	private String sv2uSubsWlnsBnftAt;
	public String getSv2uSubsWlnsBnftAt() {
		return sv2uSubsWlnsBnftAt;
	}
	public void setSv2uSubsWlnsBnftAt(String aValue) {
		this.sv2uSubsWlnsBnftAt = aValue;
	}

	// ------------  sv2uChldWlnsBnftAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=18, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=18, length=30)
	private String sv2uChldWlnsBnftAt;
	public String getSv2uChldWlnsBnftAt() {
		return sv2uChldWlnsBnftAt;
	}
	public void setSv2uChldWlnsBnftAt(String aValue) {
		this.sv2uChldWlnsBnftAt = aValue;
	}

	// ------------  sv2uSpsWlnsBnftAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=19, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=19, length=30)
	private String sv2uSpsWlnsBnftAt;
	public String getSv2uSpsWlnsBnftAt() {
		return sv2uSpsWlnsBnftAt;
	}
	public void setSv2uSpsWlnsBnftAt(String aValue) {
		this.sv2uSpsWlnsBnftAt = aValue;
	}

	// ------------  sv2uWlnsBnftLmtAt    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=20, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=20, length=30)
	private String sv2uWlnsBnftLmtAt;
	public String getSv2uWlnsBnftLmtAt() {
		return sv2uWlnsBnftLmtAt;
	}
	public void setSv2uWlnsBnftLmtAt(String aValue) {
		this.sv2uWlnsBnftLmtAt = aValue;
	}

	// ------------  sv2uHasPrvntCr    ----------------------------
	@com.alight.util.data.marshall.meta.BooleanElement(order=21)
	@com.alight.util.data.marshall.meta.r3.BooleanElement(order=21)
	private Boolean sv2uHasPrvntCr;
	public Boolean getSv2uHasPrvntCr() {
		return sv2uHasPrvntCr;
	}
	public void setSv2uHasPrvntCr(Boolean aValue) {
		this.sv2uHasPrvntCr = aValue;
	}

	// ------------  sv2uIsCopayDeduct    ----------------------------
	@com.alight.util.data.marshall.meta.BooleanElement(order=22)
	@com.alight.util.data.marshall.meta.r3.BooleanElement(order=22)
	private Boolean sv2uIsCopayDeduct;
	public Boolean getSv2uIsCopayDeduct() {
		return sv2uIsCopayDeduct;
	}
	public void setSv2uIsCopayDeduct(Boolean aValue) {
		this.sv2uIsCopayDeduct = aValue;
	}

	// ------------  sv2uCvEnumSrv    ----------------------------
	@com.alight.util.data.marshall.meta.BooleanElement(order=23)
	@com.alight.util.data.marshall.meta.r3.BooleanElement(order=23)
	private Boolean sv2uCvEnumSrv;
	public Boolean getSv2uCvEnumSrv() {
		return sv2uCvEnumSrv;
	}
	public void setSv2uCvEnumSrv(Boolean aValue) {
		this.sv2uCvEnumSrv = aValue;
	}

	// ------------  sv2uPayOutStrtOn    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=24, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=24, length=13, precision=2, signed=true)
	private Double sv2uPayOutStrtOn;
	public Double getSv2uPayOutStrtOn() {
		return sv2uPayOutStrtOn;
	}
	public void setSv2uPayOutStrtOn(Double aValue) {
		this.sv2uPayOutStrtOn = aValue;
	}

	// ------------  sv2uSvArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=25, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=25, length=4, signed=false)
	private Integer sv2uSvArCt;
	public Integer getSv2uSvArCt() {
		return sv2uSvArCt;
	}
	public void setSv2uSvArCt(Integer aValue) {
		this.sv2uSvArCt = aValue;
	}

	// ------------  sv2uFiller4Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=26, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=26, length=4)
	private Integer sv2uFiller4Ct;
	public Integer getSv2uFiller4Ct() {
		return sv2uFiller4Ct;
	}
	public void setSv2uFiller4Ct(Integer aValue) {
		this.sv2uFiller4Ct = aValue;
	}

	// ------------  sv2uFiller8Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=28, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=28, length=4)
	private Integer sv2uFiller8Ct;
	public Integer getSv2uFiller8Ct() {
		return sv2uFiller8Ct;
	}
	public void setSv2uFiller8Ct(Integer aValue) {
		this.sv2uFiller8Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  sv2uSvAr    ----------------------------
	@ChildAggregate(order=27, maxOccurs=25, counterFld="Sv2uSvArCt", variable=true)
	private List<PlandesigndataSv2uSvArItem> sv2uSvAr;
	public List<PlandesigndataSv2uSvArItem> getSv2uSvAr() {
		return sv2uSvAr;
	}
	public void setSv2uSvAr(List<PlandesigndataSv2uSvArItem> aValue) {
		this.sv2uSvAr = aValue;
	}
	public void addSv2uSvArEntry(PlandesigndataSv2uSvArItem anItem) {
		if (this.sv2uSvAr == null) {
			this.sv2uSvAr = new ArrayList<PlandesigndataSv2uSvArItem>();
		}
		this.sv2uSvAr.add(anItem);
	}
	public PlandesigndataSv2uSvArItem getSv2uSvArEntry(int aIndex) {
		return sv2uSvAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}