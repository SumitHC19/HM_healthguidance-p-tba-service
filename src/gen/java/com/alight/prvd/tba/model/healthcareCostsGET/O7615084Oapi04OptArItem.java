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
 * Copybook = /home/HEWITT-NA/a1003267/git/healthguidance-p-tba-service/resources/copybooks/COMPUTEHEALTHCARECOSTSAPI.cpy 
 * Date = Fri Jan 10 19:19:39 IST 2020
 *
 */
package com.alight.prvd.tba.model.healthcareCostsGET;

import com.alight.util.data.marshall.meta.Aggregate;
import com.alight.util.data.marshall.meta.DoubleElement;
import com.alight.util.data.marshall.meta.IntegerElement;
import com.alight.util.data.marshall.meta.SkipCountElement;

@Aggregate()
public class O7615084Oapi04OptArItem
{
// *************
// Single Fields
// *************
// ------------  oapi04OptId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=4, signed=false)
	private Integer oapi04OptId;
	public Integer getOapi04OptId() {
		return oapi04OptId;
	}
	public void setOapi04OptId(Integer aValue) {
		this.oapi04OptId = aValue;
	}

	// ------------  oapi04CvCatId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=2, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=2, length=4, signed=false)
	private Integer oapi04CvCatId;
	public Integer getOapi04CvCatId() {
		return oapi04CvCatId;
	}
	public void setOapi04CvCatId(Integer aValue) {
		this.oapi04CvCatId = aValue;
	}

	// ------------  oapi04TotPrAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=3, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=3, length=13, precision=2, signed=true)
	private Double oapi04TotPrAt;
	public Double getOapi04TotPrAt() {
		return oapi04TotPrAt;
	}
	public void setOapi04TotPrAt(Double aValue) {
		this.oapi04TotPrAt = aValue;
	}

	// ------------  oapi04TotCrAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=4, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=4, length=13, precision=2, signed=true)
	private Double oapi04TotCrAt;
	public Double getOapi04TotCrAt() {
		return oapi04TotCrAt;
	}
	public void setOapi04TotCrAt(Double aValue) {
		this.oapi04TotCrAt = aValue;
	}

	// ------------  oapi04PptSaAvlbBalAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=5, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=5, length=13, precision=2, signed=true)
	private Double oapi04PptSaAvlbBalAt;
	public Double getOapi04PptSaAvlbBalAt() {
		return oapi04PptSaAvlbBalAt;
	}
	public void setOapi04PptSaAvlbBalAt(Double aValue) {
		this.oapi04PptSaAvlbBalAt = aValue;
	}

	// ------------  oapi04DedAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=6, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=6, length=13, precision=2, signed=true)
	private Double oapi04DedAt;
	public Double getOapi04DedAt() {
		return oapi04DedAt;
	}
	public void setOapi04DedAt(Double aValue) {
		this.oapi04DedAt = aValue;
	}

	// ------------  oapi04CpayOfcAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=7, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=7, length=13, precision=2, signed=true)
	private Double oapi04CpayOfcAt;
	public Double getOapi04CpayOfcAt() {
		return oapi04CpayOfcAt;
	}
	public void setOapi04CpayOfcAt(Double aValue) {
		this.oapi04CpayOfcAt = aValue;
	}

	// ------------  oapi04CpayRxAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=8, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=8, length=13, precision=2, signed=true)
	private Double oapi04CpayRxAt;
	public Double getOapi04CpayRxAt() {
		return oapi04CpayRxAt;
	}
	public void setOapi04CpayRxAt(Double aValue) {
		this.oapi04CpayRxAt = aValue;
	}

	// ------------  oapi04CpayEcAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=9, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=9, length=13, precision=2, signed=true)
	private Double oapi04CpayEcAt;
	public Double getOapi04CpayEcAt() {
		return oapi04CpayEcAt;
	}
	public void setOapi04CpayEcAt(Double aValue) {
		this.oapi04CpayEcAt = aValue;
	}

	// ------------  oapi04MdclUsgAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=10, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=10, length=13, precision=2, signed=true)
	private Double oapi04MdclUsgAt;
	public Double getOapi04MdclUsgAt() {
		return oapi04MdclUsgAt;
	}
	public void setOapi04MdclUsgAt(Double aValue) {
		this.oapi04MdclUsgAt = aValue;
	}

	// ------------  oapi04RxUsgAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=11, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=11, length=13, precision=2, signed=true)
	private Double oapi04RxUsgAt;
	public Double getOapi04RxUsgAt() {
		return oapi04RxUsgAt;
	}
	public void setOapi04RxUsgAt(Double aValue) {
		this.oapi04RxUsgAt = aValue;
	}

	// ------------  oapi04OthrExpnAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=12, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=12, length=13, precision=2, signed=true)
	private Double oapi04OthrExpnAt;
	public Double getOapi04OthrExpnAt() {
		return oapi04OthrExpnAt;
	}
	public void setOapi04OthrExpnAt(Double aValue) {
		this.oapi04OthrExpnAt = aValue;
	}

	// ------------  oapi04TotEeCostAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=13, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=13, length=13, precision=2, signed=true)
	private Double oapi04TotEeCostAt;
	public Double getOapi04TotEeCostAt() {
		return oapi04TotEeCostAt;
	}
	public void setOapi04TotEeCostAt(Double aValue) {
		this.oapi04TotEeCostAt = aValue;
	}

	// ------------  oapi04OopStblAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=14, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=14, length=13, precision=2, signed=true)
	private Double oapi04OopStblAt;
	public Double getOapi04OopStblAt() {
		return oapi04OopStblAt;
	}
	public void setOapi04OopStblAt(Double aValue) {
		this.oapi04OopStblAt = aValue;
	}

	// ------------  oapi04NetPrAt    ----------------------------
	@com.alight.util.data.marshall.meta.DoubleElement(order=15, length=13, precision=2, signed=true)
	@com.alight.util.data.marshall.meta.r3.DoubleElement(order=15, length=13, precision=2, signed=true)
	private Double oapi04NetPrAt;
	public Double getOapi04NetPrAt() {
		return oapi04NetPrAt;
	}
	public void setOapi04NetPrAt(Double aValue) {
		this.oapi04NetPrAt = aValue;
	}

	// ------------  oapi04Filler2Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=16, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=16, length=4)
	private Integer oapi04Filler2Ct;
	public Integer getOapi04Filler2Ct() {
		return oapi04Filler2Ct;
	}
	public void setOapi04Filler2Ct(Integer aValue) {
		this.oapi04Filler2Ct = aValue;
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