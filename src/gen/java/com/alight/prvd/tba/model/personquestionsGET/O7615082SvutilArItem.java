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
 * Copybook = /home/HEWITT-NA/a1003267/git/healthguidance-p-tba-service/src/main/resources/copybooks/c7615api_personQuestionsGET.cpy 
 * Date = Tue Aug 04 13:23:02 IST 2020
 *
 */
package com.alight.prvd.tba.model.personquestionsGET;

import java.util.ArrayList;
import java.util.List;
import com.alight.util.data.marshall.meta.*;


@Aggregate()
public class O7615082SvutilArItem
{
// *************
// Single Fields
// *************
// ------------  o7615082CmQuesId    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=1, length=9, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=1, length=4, signed=false)
	private Integer o7615082CmQuesId;
	public Integer getO7615082CmQuesId() {
		return o7615082CmQuesId;
	}
	public void setO7615082CmQuesId(Integer aValue) {
		this.o7615082CmQuesId = aValue;
	}

	// ------------  o7615082QuesType    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=2, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=2, length=60)
	private String o7615082QuesType;
	public String getO7615082QuesType() {
		return o7615082QuesType;
	}
	public void setO7615082QuesType(String aValue) {
		this.o7615082QuesType = aValue;
	}

	// ------------  o7615082CmLblTx    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=3, length=60)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=3, length=60)
	private String o7615082CmLblTx;
	public String getO7615082CmLblTx() {
		return o7615082CmLblTx;
	}
	public void setO7615082CmLblTx(String aValue) {
		this.o7615082CmLblTx = aValue;
	}

	// ------------  o7615082AnsType    ----------------------------
	@com.alight.util.data.marshall.meta.StringElement(order=4, length=30)
	@com.alight.util.data.marshall.meta.r3.StringElement(order=4, length=30)
	private String o7615082AnsType;
	public String getO7615082AnsType() {
		return o7615082AnsType;
	}
	public void setO7615082AnsType(String aValue) {
		this.o7615082AnsType = aValue;
	}

	// ------------  o7615082SvAnsArCt    ----------------------------
	@com.alight.util.data.marshall.meta.IntegerElement(order=5, length=4, signed=false)
	@com.alight.util.data.marshall.meta.r3.IntegerElement(order=5, length=4, signed=false)
	private Integer o7615082SvAnsArCt;
	public Integer getO7615082SvAnsArCt() {
		return o7615082SvAnsArCt;
	}
	public void setO7615082SvAnsArCt(Integer aValue) {
		this.o7615082SvAnsArCt = aValue;
	}

	// ------------  o7615082Filler2Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=6, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=6, length=4)
	private Integer o7615082Filler2Ct;
	public Integer getO7615082Filler2Ct() {
		return o7615082Filler2Ct;
	}
	public void setO7615082Filler2Ct(Integer aValue) {
		this.o7615082Filler2Ct = aValue;
	}

	// ------------  o7615082Filler4Ct    ----------------------------
	@com.alight.util.data.marshall.meta.SkipCountElement(order=8, length=4)
	@com.alight.util.data.marshall.meta.r3.SkipCountElement(order=8, length=4)
	private Integer o7615082Filler4Ct;
	public Integer getO7615082Filler4Ct() {
		return o7615082Filler4Ct;
	}
	public void setO7615082Filler4Ct(Integer aValue) {
		this.o7615082Filler4Ct = aValue;
	}

	
// **********************
// End of Single Fields
// **********************
// *************
// Array Fields
// *************
// ------------  o7615082SvAnsAr    ----------------------------
	@ChildAggregate(order=7, maxOccurs=22, counterFld="O7615082SvAnsArCt")
	private List<O7615082SvAnsArItem> o7615082SvAnsAr;
	public List<O7615082SvAnsArItem> getO7615082SvAnsAr() {
		return o7615082SvAnsAr;
	}
	public void setO7615082SvAnsAr(List<O7615082SvAnsArItem> aValue) {
		this.o7615082SvAnsAr = aValue;
	}
	public void addO7615082SvAnsArEntry(O7615082SvAnsArItem anItem) {
		if (this.o7615082SvAnsAr == null) {
			this.o7615082SvAnsAr = new ArrayList<O7615082SvAnsArItem>();
		}
		this.o7615082SvAnsAr.add(anItem);
	}
	public O7615082SvAnsArItem getO7615082SvAnsArEntry(int aIndex) {
		return o7615082SvAnsAr.get(aIndex);
	}


	
// **********************
// End of Array Fields
// **********************



}