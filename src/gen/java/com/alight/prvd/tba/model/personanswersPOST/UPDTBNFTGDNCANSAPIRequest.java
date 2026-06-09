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
 * Copybook = /home/HEWITT-NA/a1003267/git/healthguidance-p-tba-service/src/main/resources/copybooks/c7615Papi_personAnswersPOST.cpy 
 * Date = Tue Aug 04 13:25:38 IST 2020
 *
 */
package com.alight.prvd.tba.model.personanswersPOST;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;
import com.alight.util.data.marshall.meta.*;


@Aggregate()
@RequestAggregate(name="UPDTBNFTGDNCANSAPI", version=1)
public class UPDTBNFTGDNCANSAPIRequest
{
// *************
// Single Fields
// *************
// ------------  cm02ApiActRefNmbrId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=9, signed=false)
	private Integer cm02ApiActRefNmbrId;
	public Integer getCm02ApiActRefNmbrId() {
		return cm02ApiActRefNmbrId;
	}
	public void setCm02ApiActRefNmbrId(Integer aValue) {
		this.cm02ApiActRefNmbrId = aValue;
	}

	// ------------  cm02ApiPlanId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=2, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=2, length=4, signed=false)
	private Integer cm02ApiPlanId;
	public Integer getCm02ApiPlanId() {
		return cm02ApiPlanId;
	}
	public void setCm02ApiPlanId(Integer aValue) {
		this.cm02ApiPlanId = aValue;
	}

	// ------------  cm02ApiCpltDt    ----------------------------
	@com.alight.util.data.marshall.meta.LocalDateElement(order=3, length=10)
	@com.alight.util.data.marshall.meta.r3.LocalDateElement(order=3, length=10)
	private LocalDate cm02ApiCpltDt;
	public LocalDate getCm02ApiCpltDt() {
		return cm02ApiCpltDt;
	}
	public void setCm02ApiCpltDt(LocalDate aValue) {
		this.cm02ApiCpltDt = aValue;
	}

	// ------------  cm02ApiMeeGdncCd    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=4, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=4, length=30)
	private String cm02ApiMeeGdncCd;
	public String getCm02ApiMeeGdncCd() {
		return cm02ApiMeeGdncCd;
	}
	public void setCm02ApiMeeGdncCd(String aValue) {
		this.cm02ApiMeeGdncCd = aValue;
	}

	// ------------  cm02ApiDpndsvutilarCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=5, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=5, length=4, signed=false)
	private Integer cm02ApiDpndsvutilarCt;
	public Integer getCm02ApiDpndsvutilarCt() {
		return cm02ApiDpndsvutilarCt;
	}
	public void setCm02ApiDpndsvutilarCt(Integer aValue) {
		this.cm02ApiDpndsvutilarCt = aValue;
	}

	// ------------  cm02ApiFiller2Cd    ----------------------------
	@com.alight.util.data.marshall.meta.BooleanElement(order=7)
	@com.alight.util.data.marshall.meta.r3.BooleanElement(order=7)
	private Boolean cm02ApiFiller2Cd;
	public Boolean getCm02ApiFiller2Cd() {
		return cm02ApiFiller2Cd;
	}
	public void setCm02ApiFiller2Cd(Boolean aValue) {
		this.cm02ApiFiller2Cd = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  cm02ApiDpndsvutilar    ----------------------------
	@ChildAggregate(order=6, maxOccurs=588, counterFld="Cm02ApiDpndsvutilarCt")
	private List<Cm02ApiDpndsvutilarItem> cm02ApiDpndsvutilar;
	public List<Cm02ApiDpndsvutilarItem> getCm02ApiDpndsvutilar() {
		return cm02ApiDpndsvutilar;
	}
	public void setCm02ApiDpndsvutilar(List<Cm02ApiDpndsvutilarItem> aValue) {
		this.cm02ApiDpndsvutilar = aValue;
	}
	public void addCm02ApiDpndsvutilarEntry(Cm02ApiDpndsvutilarItem anItem) {
		if (this.cm02ApiDpndsvutilar == null) {
			this.cm02ApiDpndsvutilar = new ArrayList<Cm02ApiDpndsvutilarItem>();
		}
		this.cm02ApiDpndsvutilar.add(anItem);
	}
	public Cm02ApiDpndsvutilarItem getCm02ApiDpndsvutilarEntry(int aIndex) {
		return cm02ApiDpndsvutilar.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}