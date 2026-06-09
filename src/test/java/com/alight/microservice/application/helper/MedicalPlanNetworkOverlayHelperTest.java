package com.alight.microservice.application.helper;

import com.alight.microservice.helper.healthplandesigndata.MedicalPlanNetworkOverlayHelper;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uNtwrArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uOptArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uPlanArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvAtrbArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.SAVVIPLANDESIGNDATAResponse;
import com.alight.upoint.model.Network;
import org.bson.Document;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MedicalPlanNetworkOverlayHelperTest {

    // ─────────────────────────────────────────────────────────────────────────
    // Helpers for building TBA model objects
    // ─────────────────────────────────────────────────────────────────────────

    private SAVVIPLANDESIGNDATAResponse buildResponse(PlandesigndataSv2uNtwrArItem... ntwrItems) {
        SAVVIPLANDESIGNDATAResponse response = new SAVVIPLANDESIGNDATAResponse();

        PlandesigndataSv2uOptArItem opt = new PlandesigndataSv2uOptArItem();
        opt.setSv2uNtwrArCt(ntwrItems.length);
        for (PlandesigndataSv2uNtwrArItem item : ntwrItems) {
            opt.addSv2uNtwrArEntry(item);
        }

        PlandesigndataSv2uPlanArItem plan = new PlandesigndataSv2uPlanArItem();
        plan.addSv2uOptArEntry(opt);

        response.addSv2uPlanArEntry(plan);
        return response;
    }

    private PlandesigndataSv2uNtwrArItem buildTbaNetwork(String networkType) {
        PlandesigndataSv2uNtwrArItem item = new PlandesigndataSv2uNtwrArItem();
        item.setSv2uNtwrTypeTx(networkType);
        item.setSv2uCinsPt("20");
        item.setSv2uCopayAt("30.00");
        item.setSv2uIndvAnnDedAt("1000.00");
        item.setSv2uSnglAnnDedAt("1500.00");
        item.setSv2uFmlyAnnDedAt("2000.00");
        item.setSv2uIndvOopMaxAt("5000.00");
        item.setSv2uSnglOopMaxAt("5500.00");
        item.setSv2uFmlyOopMaxAt("10000.00");
        item.setSv2uIndvAnnLmtAt("100000.00");
        item.setSv2uFmlyAnnLmtAt("200000.00");
        item.setSv2uSubsWlnsBnftAt("500.00");
        item.setSv2uSpsWlnsBnftAt("400.00");
        item.setSv2uChldWlnsBnftAt("300.00");
        item.setSv2uWlnsBnftLmtAt("1200.00");
        item.setSv2uHasPrvntCr(true);
        item.setSv2uIsCopayDeduct(false);
        item.setSv2uCvEnumSrv(true);
        item.setSv2uPayOutStrtOn(250.0);
        item.setSv2uSvArCt(0);
        return item;
    }

    private Document buildHpccNetworkDoc(String networkType) {
        Document doc = new Document();
        doc.put("networkType", networkType);
        doc.put("coinsurancePercent", 10);
        doc.put("copayAmount", 15.0);
        doc.put("individualAnnualDeductibleAmount", 500.0);
        doc.put("singleAnnualDeductibleAmount", 750.0);
        doc.put("familyAnnualDeductibleAmount", 1000.0);
        doc.put("individualOutOfPocketMaxAmount", 3000.0);
        doc.put("singleOutOfPocketMaxAmount", 3500.0);
        doc.put("familyOutOfPocketMaxAmount", 6000.0);
        doc.put("individualAnnualLimit", 50000.0);
        doc.put("familyAnnualLimit", 100000.0);
        doc.put("lifeTimeLimit", 999999.0);
        doc.put("subscriberWellnessBenefit", 200.0);
        doc.put("spouseWellnessBenefit", 150.0);
        doc.put("childWellnessBenefit", 100.0);
        doc.put("wellnessChildLimit", 450.0);
        doc.put("hasPreventiveCare", false);
        doc.put("isCopayDeductible", true);
        doc.put("onlyCoversEnumeratedServices", false);
        doc.put("payOutStartingOn", 100L);
        doc.put("serviceArray", new ArrayList<>());
        return doc;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // buildMedicalNetworks — entry point
    // ─────────────────────────────────────────────────────────────────────────

    @Test
    void buildMedicalNetworks_nullHpccDoc_returnsTbaOnly() {
        PlandesigndataSv2uNtwrArItem tbaNet = buildTbaNetwork("in-network");
        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("in-network", result.get(0).getNetworkType());
        assertEquals(Integer.valueOf(20), result.get(0).getCoinsurancePercent());
        assertEquals(30.0, result.get(0).getCopayAmount());
        assertEquals(1000.0, result.get(0).getIndividualAnnualDeductibleAmount());
        assertTrue(result.get(0).getHasPreventiveCare());
        assertFalse(result.get(0).getIsCopayDeductible());
        assertTrue(result.get(0).getOnlyCoversEnumeratedServices());
        assertEquals(Long.valueOf(250L), result.get(0).getPayOutStartingOn());
        // lifeTimeLimit not in TBA → null in doc, HPCC was null too
        assertNull(result.get(0).getLifeTimeLimit());
    }

    @Test
    void buildMedicalNetworks_withHpccAndTba_tbaWinsOnMatchingNetworkType() {
        PlandesigndataSv2uNtwrArItem tbaNet = buildTbaNetwork("in-network");
        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);
        Document hpccDoc = buildHpccNetworkDoc("in-network");

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, hpccDoc);

        assertEquals(1, result.size());
        Network net = result.get(0);
        // TBA coinsurancePercent=20 wins over HPCC 10
        assertEquals(Integer.valueOf(20), net.getCoinsurancePercent());
        // TBA copayAmount=30 wins over HPCC 15
        assertEquals(30.0, net.getCopayAmount());
        // TBA booleans win
        assertTrue(net.getHasPreventiveCare());
        assertFalse(net.getIsCopayDeductible());
        // lifeTimeLimit: TBA is null → falls back to HPCC 999999.0
        assertEquals(999999.0, net.getLifeTimeLimit());
        // payOutStartingOn: TBA 250.0 → 250L
        assertEquals(Long.valueOf(250L), net.getPayOutStartingOn());
    }

    @Test
    void buildMedicalNetworks_hpccLifetimeLimitFallback_whenTbaHasNoLifetimeLimit() {
        // TBA has no lifeTimeLimit field (always null in doc); HPCC has it
        PlandesigndataSv2uNtwrArItem tbaNet = buildTbaNetwork("in-network");
        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);
        Document hpccDoc = buildHpccNetworkDoc("in-network");
        hpccDoc.put("lifeTimeLimit", 12345.0);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, hpccDoc);

        assertEquals(12345.0, result.get(0).getLifeTimeLimit());
    }

    @Test
    void buildMedicalNetworks_tbaOnlyNetwork_appendedToResult() {
        // TBA has "out-of-network", HPCC has "in-network" — no match, both preserved
        PlandesigndataSv2uNtwrArItem tbaNet = buildTbaNetwork("out-of-network");
        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);
        Document hpccDoc = buildHpccNetworkDoc("in-network");

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, hpccDoc);

        assertEquals(2, result.size());
        assertEquals("in-network", result.get(0).getNetworkType());
        assertEquals("out-of-network", result.get(1).getNetworkType());
    }

    @Test
    void buildMedicalNetworks_zeroTbaNetworkCount_returnsHpccOnly() {
        SAVVIPLANDESIGNDATAResponse response = new SAVVIPLANDESIGNDATAResponse();
        PlandesigndataSv2uOptArItem opt = new PlandesigndataSv2uOptArItem();
        opt.setSv2uNtwrArCt(0);
        PlandesigndataSv2uPlanArItem plan = new PlandesigndataSv2uPlanArItem();
        plan.addSv2uOptArEntry(opt);
        response.addSv2uPlanArEntry(plan);

        Document hpccDoc = buildHpccNetworkDoc("in-network");

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, hpccDoc);

        assertEquals(1, result.size());
        assertEquals("in-network", result.get(0).getNetworkType());
        // HPCC coinsurancePercent=10
        assertEquals(Integer.valueOf(10), result.get(0).getCoinsurancePercent());
    }

    @Test
    void buildMedicalNetworks_nullTbaNetworkList_returnsHpccOnly() {
        SAVVIPLANDESIGNDATAResponse response = new SAVVIPLANDESIGNDATAResponse();
        PlandesigndataSv2uOptArItem opt = new PlandesigndataSv2uOptArItem();
        opt.setSv2uNtwrArCt(null);
        opt.setSv2uNtwrAr(null);
        PlandesigndataSv2uPlanArItem plan = new PlandesigndataSv2uPlanArItem();
        plan.addSv2uOptArEntry(opt);
        response.addSv2uPlanArEntry(plan);

        Document hpccDoc = buildHpccNetworkDoc("in-network");

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, hpccDoc);

        assertEquals(1, result.size());
        assertEquals("in-network", result.get(0).getNetworkType());
    }

    @Test
    void buildMedicalNetworks_bothNull_returnsEmptyList() {
        SAVVIPLANDESIGNDATAResponse response = new SAVVIPLANDESIGNDATAResponse();
        PlandesigndataSv2uOptArItem opt = new PlandesigndataSv2uOptArItem();
        opt.setSv2uNtwrArCt(0);
        PlandesigndataSv2uPlanArItem plan = new PlandesigndataSv2uPlanArItem();
        plan.addSv2uOptArEntry(opt);
        response.addSv2uPlanArEntry(plan);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void buildMedicalNetworks_exceptionInTba_returnsEmptyList() {
        // Pass invalid index to force an exception inside buildMedicalNetworks
        SAVVIPLANDESIGNDATAResponse response = new SAVVIPLANDESIGNDATAResponse();
        // No plan added — getSv2uPlanArEntry(0) will throw

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void buildMedicalNetworks_multipleNetworks_mergesEachByType() {
        PlandesigndataSv2uNtwrArItem tbaIn = buildTbaNetwork("in-network");
        PlandesigndataSv2uNtwrArItem tbaOut = buildTbaNetwork("out-of-network");

        SAVVIPLANDESIGNDATAResponse response = new SAVVIPLANDESIGNDATAResponse();
        PlandesigndataSv2uOptArItem opt = new PlandesigndataSv2uOptArItem();
        opt.setSv2uNtwrArCt(2);
        opt.addSv2uNtwrArEntry(tbaIn);
        opt.addSv2uNtwrArEntry(tbaOut);
        PlandesigndataSv2uPlanArItem plan = new PlandesigndataSv2uPlanArItem();
        plan.addSv2uOptArEntry(opt);
        response.addSv2uPlanArEntry(plan);

        Document hpccInNet = buildHpccNetworkDoc("in-network");

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, hpccInNet);

        assertEquals(2, result.size());
        // Merged "in-network" — TBA wins
        assertEquals("in-network", result.get(0).getNetworkType());
        assertEquals(Integer.valueOf(20), result.get(0).getCoinsurancePercent());
        // Appended "out-of-network" — TBA-only
        assertEquals("out-of-network", result.get(1).getNetworkType());
    }

    @Test
    void buildMedicalNetworks_withServices_servicesPopulated() {
        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("primary_care");
        svc.setSv2uDataId("123");
        svc.setSv2uDataElmTx("Primary Care Visit");
        svc.setSv2uSvAtrbArCt(0);

        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(1);
        tbaNet.addSv2uSvArEntry(svc);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertEquals(1, result.size());
        assertNotNull(result.get(0).getServices());
        assertEquals(1, result.get(0).getServices().size());
        assertEquals("primary_care", result.get(0).getServices().get(0).getServiceType());
        assertEquals("123", result.get(0).getServices().get(0).getDataElementId());
        assertEquals("Primary Care Visit", result.get(0).getServices().get(0).getDataElementText());
    }

    @Test
    void buildMedicalNetworks_serviceWithAttributes_attributesParsedCorrectly() {
        PlandesigndataSv2uSvAtrbArItem attr = new PlandesigndataSv2uSvAtrbArItem();
        attr.setSv2uSvAtrbNm("copay");
        attr.setSv2uSvAtrbVl("25");
        attr.setSv2uSvAtrbFldType("money");

        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("specialist_Visit");
        svc.setSv2uSvAtrbArCt(1);
        svc.addSv2uSvAtrbArEntry(attr);

        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(1);
        tbaNet.addSv2uSvArEntry(svc);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        var attributes = result.get(0).getServices().get(0).getServiceAttributes();
        assertEquals(1, attributes.size());
        assertEquals("copay", attributes.get(0).getAttributeName());
        assertEquals(25, attributes.get(0).getAttributeValue()); // "money" → Integer
        assertEquals("money", attributes.get(0).getAttributeType());
    }

    @Test
    void buildMedicalNetworks_serviceWithPercentAttribute() {
        PlandesigndataSv2uSvAtrbArItem attr = new PlandesigndataSv2uSvAtrbArItem();
        attr.setSv2uSvAtrbNm("coinsurance");
        attr.setSv2uSvAtrbVl("20");
        attr.setSv2uSvAtrbFldType("percent");

        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("primary_care");
        svc.setSv2uSvAtrbArCt(1);
        svc.addSv2uSvAtrbArEntry(attr);

        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(1);
        tbaNet.addSv2uSvArEntry(svc);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertEquals(20, result.get(0).getServices().get(0).getServiceAttributes().get(0).getAttributeValue());
    }

    @Test
    void buildMedicalNetworks_serviceWithBooleanTrueAttribute() {
        PlandesigndataSv2uSvAtrbArItem attr = new PlandesigndataSv2uSvAtrbArItem();
        attr.setSv2uSvAtrbNm("covered");
        attr.setSv2uSvAtrbVl("Y");
        attr.setSv2uSvAtrbFldType("boolean");

        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("primary_care");
        svc.setSv2uSvAtrbArCt(1);
        svc.addSv2uSvAtrbArEntry(attr);

        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(1);
        tbaNet.addSv2uSvArEntry(svc);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertEquals(Boolean.TRUE, result.get(0).getServices().get(0).getServiceAttributes().get(0).getAttributeValue());
    }

    @Test
    void buildMedicalNetworks_serviceWithBooleanFalseAttribute() {
        PlandesigndataSv2uSvAtrbArItem attr = new PlandesigndataSv2uSvAtrbArItem();
        attr.setSv2uSvAtrbNm("covered");
        attr.setSv2uSvAtrbVl("N");
        attr.setSv2uSvAtrbFldType("boolean");

        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("primary_care");
        svc.setSv2uSvAtrbArCt(1);
        svc.addSv2uSvAtrbArEntry(attr);

        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(1);
        tbaNet.addSv2uSvArEntry(svc);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertEquals(Boolean.FALSE, result.get(0).getServices().get(0).getServiceAttributes().get(0).getAttributeValue());
    }

    @Test
    void buildMedicalNetworks_serviceWithStringAttribute() {
        PlandesigndataSv2uSvAtrbArItem attr = new PlandesigndataSv2uSvAtrbArItem();
        attr.setSv2uSvAtrbNm("note");
        attr.setSv2uSvAtrbVl("  See details  ");
        attr.setSv2uSvAtrbFldType("string");

        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("primary_care");
        svc.setSv2uSvAtrbArCt(1);
        svc.addSv2uSvAtrbArEntry(attr);

        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(1);
        tbaNet.addSv2uSvArEntry(svc);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertEquals("See details", result.get(0).getServices().get(0).getServiceAttributes().get(0).getAttributeValue());
    }

    @Test
    void buildMedicalNetworks_serviceWithDecimalMoneyAttribute() {
        PlandesigndataSv2uSvAtrbArItem attr = new PlandesigndataSv2uSvAtrbArItem();
        attr.setSv2uSvAtrbNm("amount");
        attr.setSv2uSvAtrbVl("25.50");
        attr.setSv2uSvAtrbFldType("currency");

        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("primary_care");
        svc.setSv2uSvAtrbArCt(1);
        svc.addSv2uSvAtrbArEntry(attr);

        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(1);
        tbaNet.addSv2uSvArEntry(svc);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertEquals(25.50, result.get(0).getServices().get(0).getServiceAttributes().get(0).getAttributeValue());
    }

    @Test
    void buildMedicalNetworks_serviceWithPercentageAliasAttribute() {
        PlandesigndataSv2uSvAtrbArItem attr = new PlandesigndataSv2uSvAtrbArItem();
        attr.setSv2uSvAtrbNm("rate");
        attr.setSv2uSvAtrbVl("15");
        attr.setSv2uSvAtrbFldType("percentage");

        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("primary_care");
        svc.setSv2uSvAtrbArCt(1);
        svc.addSv2uSvAtrbArEntry(attr);

        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(1);
        tbaNet.addSv2uSvArEntry(svc);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertEquals(15, result.get(0).getServices().get(0).getServiceAttributes().get(0).getAttributeValue());
    }

    @Test
    void buildMedicalNetworks_hpccServiceMerge_tbaServiceWinsOnMatchingType() {
        // HPCC has "primary_care" service; TBA also has "primary_care" → TBA wins
        Document hpccSvc = new Document();
        hpccSvc.put("serviceType", "primary_care");
        hpccSvc.put("dataElementId", "HPCC-001");
        hpccSvc.put("dataElementText", "HPCC Primary Care");
        List<Document> hpccSvcList = List.of(hpccSvc);

        Document hpccDoc = buildHpccNetworkDoc("in-network");
        hpccDoc.put("serviceArray", hpccSvcList);

        PlandesigndataSv2uSvArItem tbaSvc = new PlandesigndataSv2uSvArItem();
        tbaSvc.setSv2uSvTypeTx("primary_care");
        tbaSvc.setSv2uDataId("TBA-001");
        tbaSvc.setSv2uDataElmTx("TBA Primary Care");
        tbaSvc.setSv2uSvAtrbArCt(0);

        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(1);
        tbaNet.addSv2uSvArEntry(tbaSvc);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, hpccDoc);

        var services = result.get(0).getServices();
        assertEquals(1, services.size());
        // TBA wins for matching serviceType
        assertEquals("TBA-001", services.get(0).getDataElementId());
        assertEquals("TBA Primary Care", services.get(0).getDataElementText());
    }

    @Test
    void buildMedicalNetworks_hpccOnlyService_appendedWhenNotInTba() {
        Document hpccSvc = new Document();
        hpccSvc.put("serviceType", "specialist_Visit");
        hpccSvc.put("dataElementId", "HPCC-002");
        hpccSvc.put("dataElementText", "Specialist");
        List<Document> hpccSvcList = new ArrayList<>();
        hpccSvcList.add(hpccSvc);

        Document hpccDoc = buildHpccNetworkDoc("in-network");
        hpccDoc.put("serviceArray", hpccSvcList);

        // TBA has no services
        PlandesigndataSv2uNtwrArItem tbaNet = new PlandesigndataSv2uNtwrArItem();
        tbaNet.setSv2uNtwrTypeTx("in-network");
        tbaNet.setSv2uSvArCt(0);

        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, hpccDoc);

        assertEquals(1, result.get(0).getServices().size());
        assertEquals("HPCC-002", result.get(0).getServices().get(0).getDataElementId());
    }

    @Test
    void buildMedicalNetworks_tbaNetworkWithNullNetworkType_droppedHpccPreserved() {
        // TBA network with null networkType cannot be keyed in the merge map, so it is dropped.
        // HPCC "in-network" has no match and is returned as-is.
        PlandesigndataSv2uNtwrArItem tbaNet = buildTbaNetwork(null);
        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);
        Document hpccDoc = buildHpccNetworkDoc("in-network");

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, hpccDoc);

        assertEquals(1, result.size());
        assertEquals("in-network", result.get(0).getNetworkType());
        // HPCC coinsurancePercent=10 (no TBA merge happened)
        assertEquals(Integer.valueOf(10), result.get(0).getCoinsurancePercent());
    }

    @Test
    void buildMedicalNetworks_paddedNetworkTypeInTba_trimmed() {
        PlandesigndataSv2uNtwrArItem tbaNet = buildTbaNetwork("  in-network  ");
        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertEquals("in-network", result.get(0).getNetworkType());
    }

    @Test
    void buildMedicalNetworks_tbaPayOutStartingOnNull_setsNullPayOut() {
        PlandesigndataSv2uNtwrArItem tbaNet = buildTbaNetwork("in-network");
        tbaNet.setSv2uPayOutStrtOn(null);
        SAVVIPLANDESIGNDATAResponse response = buildResponse(tbaNet);

        List<Network> result = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(response, 0, 0, null);

        assertNull(result.get(0).getPayOutStartingOn());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Private method tests via reflection
    // ─────────────────────────────────────────────────────────────────────────

    private Object invokeParseAttributeValue(String rawValue, String fieldType) throws Exception {
        Method m = MedicalPlanNetworkOverlayHelper.class.getDeclaredMethod(
                "parseAttributeValue", String.class, String.class);
        m.setAccessible(true);
        return m.invoke(null, rawValue, fieldType);
    }

    @Test
    void parseAttributeValue_percentInteger_returnsInteger() throws Exception {
        assertEquals(20, invokeParseAttributeValue("20", "percent"));
    }

    @Test
    void parseAttributeValue_percentDecimal_returnsDouble() throws Exception {
        assertEquals(20.5, invokeParseAttributeValue("20.5", "percent"));
    }

    @Test
    void parseAttributeValue_percentageAlias_returnsInteger() throws Exception {
        assertEquals(30, invokeParseAttributeValue("30", "percentage"));
    }

    @Test
    void parseAttributeValue_moneyInteger_returnsInteger() throws Exception {
        assertEquals(100, invokeParseAttributeValue("100", "money"));
    }

    @Test
    void parseAttributeValue_moneyDecimal_returnsDouble() throws Exception {
        assertEquals(100.50, invokeParseAttributeValue("100.50", "money"));
    }

    @Test
    void parseAttributeValue_currencyAlias_returnsInteger() throws Exception {
        assertEquals(50, invokeParseAttributeValue("50", "currency"));
    }

    @Test
    void parseAttributeValue_numberInteger_returnsInteger() throws Exception {
        assertEquals(7, invokeParseAttributeValue("7", "number"));
    }

    @Test
    void parseAttributeValue_numberDecimal_returnsDouble() throws Exception {
        assertEquals(7.5, invokeParseAttributeValue("7.5", "number"));
    }

    @Test
    void parseAttributeValue_booleanTrueLower_returnsTrue() throws Exception {
        assertEquals(Boolean.TRUE, invokeParseAttributeValue("true", "boolean"));
    }

    @Test
    void parseAttributeValue_booleanTrueUpper_returnsTrue() throws Exception {
        assertEquals(Boolean.TRUE, invokeParseAttributeValue("TRUE", "boolean"));
    }

    @Test
    void parseAttributeValue_booleanY_returnsTrue() throws Exception {
        assertEquals(Boolean.TRUE, invokeParseAttributeValue("Y", "boolean"));
    }

    @Test
    void parseAttributeValue_booleanFalse_returnsFalse() throws Exception {
        assertEquals(Boolean.FALSE, invokeParseAttributeValue("false", "boolean"));
    }

    @Test
    void parseAttributeValue_booleanN_returnsFalse() throws Exception {
        assertEquals(Boolean.FALSE, invokeParseAttributeValue("N", "boolean"));
    }

    @Test
    void parseAttributeValue_booleanUnrecognised_returnsStringAsIs() throws Exception {
        assertEquals("maybe", invokeParseAttributeValue("maybe", "boolean"));
    }

    @Test
    void parseAttributeValue_stringType_returnsTrimmed() throws Exception {
        assertEquals("hello", invokeParseAttributeValue("  hello  ", "string"));
    }

    @Test
    void parseAttributeValue_unknownType_returnsTrimmedString() throws Exception {
        assertEquals("xyz", invokeParseAttributeValue("  xyz  ", "custom_type"));
    }

    @Test
    void parseAttributeValue_nullRawValue_returnsNull() throws Exception {
        assertNull(invokeParseAttributeValue(null, "percent"));
    }

    @Test
    void parseAttributeValue_blankRawValue_returnsNull() throws Exception {
        assertNull(invokeParseAttributeValue("   ", "money"));
    }

    @Test
    void parseAttributeValue_nullFieldType_returnsTrimmedString() throws Exception {
        assertEquals("42", invokeParseAttributeValue("42", null));
    }

    @Test
    void parseAttributeValue_nonNumericForMoney_returnsStringFallback() throws Exception {
        assertEquals("N/A", invokeParseAttributeValue("N/A", "money"));
    }

    @Test
    void parseAttributeValue_wholeNumberDecimalString_returnsInteger() throws Exception {
        // "0.0", "25.0" etc — TBA sends whole-number doubles; must come back as Integer
        assertEquals(0, invokeParseAttributeValue("0.0", "number"));
        assertEquals(25, invokeParseAttributeValue("25.0", "money"));
        assertEquals(100, invokeParseAttributeValue("100.0", "percent"));
    }

    @Test
    void parseAttributeValue_trueDecimalString_returnsDouble() throws Exception {
        // Values with real fractional parts stay as Double
        assertEquals(25.5, invokeParseAttributeValue("25.5", "number"));
        assertEquals(100.50, invokeParseAttributeValue("100.50", "currency"));
    }

    // ─── parseDoubleValue ───────────────────────────────────────────────────

    private Double invokeParseDoubleValue(String val) throws Exception {
        Method m = MedicalPlanNetworkOverlayHelper.class.getDeclaredMethod("parseDoubleValue", String.class);
        m.setAccessible(true);
        return (Double) m.invoke(null, val);
    }

    @Test
    void parseDoubleValue_validDouble_returnsParsed() throws Exception {
        assertEquals(1234.56, invokeParseDoubleValue("1234.56"));
    }

    @Test
    void parseDoubleValue_validInteger_returnsParsedAsDouble() throws Exception {
        assertEquals(100.0, invokeParseDoubleValue("100"));
    }

    @Test
    void parseDoubleValue_nullValue_returnsNull() throws Exception {
        assertNull(invokeParseDoubleValue(null));
    }

    @Test
    void parseDoubleValue_blankValue_returnsNull() throws Exception {
        assertNull(invokeParseDoubleValue("   "));
    }

    @Test
    void parseDoubleValue_invalidString_returnsNull() throws Exception {
        assertNull(invokeParseDoubleValue("abc"));
    }

    @Test
    void parseDoubleValue_paddedValidDouble_returnsParsed() throws Exception {
        assertEquals(99.99, invokeParseDoubleValue("  99.99  "));
    }

    // ─── parseIntegerValue ──────────────────────────────────────────────────

    private Integer invokeParseIntegerValue(String val) throws Exception {
        Method m = MedicalPlanNetworkOverlayHelper.class.getDeclaredMethod("parseIntegerValue", String.class);
        m.setAccessible(true);
        return (Integer) m.invoke(null, val);
    }

    @Test
    void parseIntegerValue_validInteger_returnsParsed() throws Exception {
        assertEquals(Integer.valueOf(25), invokeParseIntegerValue("25"));
    }

    @Test
    void parseIntegerValue_nullValue_returnsNull() throws Exception {
        assertNull(invokeParseIntegerValue(null));
    }

    @Test
    void parseIntegerValue_blankValue_returnsNull() throws Exception {
        assertNull(invokeParseIntegerValue("   "));
    }

    @Test
    void parseIntegerValue_floatString_returnsNull() throws Exception {
        assertNull(invokeParseIntegerValue("25.5"));
    }

    @Test
    void parseIntegerValue_paddedValid_returnsParsed() throws Exception {
        assertEquals(Integer.valueOf(10), invokeParseIntegerValue("  10  "));
    }

    // ─── getDoubleValue ─────────────────────────────────────────────────────

    private Double invokeGetDoubleValue(Document doc, String key) throws Exception {
        Method m = MedicalPlanNetworkOverlayHelper.class.getDeclaredMethod(
                "getDoubleValue", Document.class, String.class);
        m.setAccessible(true);
        return (Double) m.invoke(null, doc, key);
    }

    @Test
    void getDoubleValue_integerStored_returnsDouble() throws Exception {
        Document doc = new Document("amount", 100);
        assertEquals(100.0, invokeGetDoubleValue(doc, "amount"));
    }

    @Test
    void getDoubleValue_doubleStored_returnsDouble() throws Exception {
        Document doc = new Document("amount", 99.99);
        assertEquals(99.99, invokeGetDoubleValue(doc, "amount"));
    }

    @Test
    void getDoubleValue_longStored_returnsDouble() throws Exception {
        Document doc = new Document("amount", 500L);
        assertEquals(500.0, invokeGetDoubleValue(doc, "amount"));
    }

    @Test
    void getDoubleValue_nullValue_returnsNull() throws Exception {
        Document doc = new Document("amount", null);
        assertNull(invokeGetDoubleValue(doc, "amount"));
    }

    @Test
    void getDoubleValue_missingKey_returnsNull() throws Exception {
        Document doc = new Document();
        assertNull(invokeGetDoubleValue(doc, "amount"));
    }

    @Test
    void getDoubleValue_stringValue_returnsNull() throws Exception {
        Document doc = new Document("amount", "not-a-number");
        assertNull(invokeGetDoubleValue(doc, "amount"));
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Branch-coverage tests via reflection on private methods
    // ─────────────────────────────────────────────────────────────────────────

    @SuppressWarnings("unchecked")
    private List<Document> invokeMergeNetworkArrays(List<Document> hpcc, List<Document> tba) throws Exception {
        Method m = MedicalPlanNetworkOverlayHelper.class.getDeclaredMethod(
                "mergeNetworkArrays", List.class, List.class);
        m.setAccessible(true);
        return (List<Document>) m.invoke(null, hpcc, tba);
    }

    @SuppressWarnings("unchecked")
    private List<Document> invokeMergeServiceArrays(List<Document> hpcc, List<Document> tba) throws Exception {
        Method m = MedicalPlanNetworkOverlayHelper.class.getDeclaredMethod(
                "mergeServiceArrays", List.class, List.class);
        m.setAccessible(true);
        return (List<Document>) m.invoke(null, hpcc, tba);
    }

    @SuppressWarnings("unchecked")
    private List<Network> invokeMapNetworkArray(List<Document> docs) throws Exception {
        Method m = MedicalPlanNetworkOverlayHelper.class.getDeclaredMethod(
                "mapNetworkArray", List.class);
        m.setAccessible(true);
        return (List<Network>) m.invoke(null, docs);
    }

    @SuppressWarnings("unchecked")
    private List<com.alight.upoint.model.Service> invokeMapServiceArray(List<Document> docs) throws Exception {
        Method m = MedicalPlanNetworkOverlayHelper.class.getDeclaredMethod(
                "mapServiceArray", List.class);
        m.setAccessible(true);
        return (List<com.alight.upoint.model.Service>) m.invoke(null, docs);
    }

    private Document invokeConvertTbaServiceToDocument(PlandesigndataSv2uSvArItem svc) throws Exception {
        Method m = MedicalPlanNetworkOverlayHelper.class.getDeclaredMethod(
                "convertTbaServiceToDocument", PlandesigndataSv2uSvArItem.class);
        m.setAccessible(true);
        return (Document) m.invoke(null, svc);
    }

    // ─── mergeNetworkArrays null / empty guard branches ───────────────────────

    @Test
    void mergeNetworkArrays_nullHpcc_returnsTbaList() throws Exception {
        Document tbaDoc = new Document("networkType", "in-network");
        List<Document> result = invokeMergeNetworkArrays(null, List.of(tbaDoc));
        assertEquals(1, result.size());
        assertEquals("in-network", result.get(0).getString("networkType"));
    }

    @Test
    void mergeNetworkArrays_nullHpcc_nullTba_returnsEmpty() throws Exception {
        List<Document> result = invokeMergeNetworkArrays(null, null);
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void mergeNetworkArrays_emptyHpcc_nullTba_returnsEmpty() throws Exception {
        List<Document> result = invokeMergeNetworkArrays(new ArrayList<>(), null);
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void mergeNetworkArrays_hpccNetworkNullType_notMergedWithTba() throws Exception {
        // HPCC network has null networkType → ternary returns null → tbaNet==null → HPCC used as-is
        Document hpccDoc = new Document("networkType", null);
        hpccDoc.put("coinsurancePercent", 5);

        Document tbaDoc = new Document("networkType", "in-network");
        tbaDoc.put("coinsurancePercent", 20);

        List<Document> result = invokeMergeNetworkArrays(List.of(hpccDoc), List.of(tbaDoc));

        // HPCC null-type kept as-is, TBA "in-network" appended
        assertEquals(2, result.size());
        assertNull(result.get(0).getString("networkType"));
        assertEquals(5, result.get(0).get("coinsurancePercent"));
        assertEquals("in-network", result.get(1).getString("networkType"));
    }

    // ─── mergeServiceArrays null / empty guard branches ──────────────────────

    @Test
    void mergeServiceArrays_nullHpcc_returnsTbaList() throws Exception {
        Document tbaSvc = new Document("serviceType", "primary_care");
        List<Document> result = invokeMergeServiceArrays(null, List.of(tbaSvc));
        assertEquals(1, result.size());
        assertEquals("primary_care", result.get(0).getString("serviceType"));
    }

    @Test
    void mergeServiceArrays_nullHpcc_nullTba_returnsEmpty() throws Exception {
        List<Document> result = invokeMergeServiceArrays(null, null);
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void mergeServiceArrays_nonEmptyHpcc_nullTba_returnsHpcc() throws Exception {
        Document hpccSvc = new Document("serviceType", "specialist_Visit");
        List<Document> result = invokeMergeServiceArrays(List.of(hpccSvc), null);
        assertEquals(1, result.size());
        assertEquals("specialist_Visit", result.get(0).getString("serviceType"));
    }

    @Test
    void mergeServiceArrays_hpccServiceNullType_notMatched_tbaAppended() throws Exception {
        // HPCC service has null serviceType → ternary returns null → use HPCC; TBA-only appended
        Document hpccSvc = new Document("serviceType", null);
        hpccSvc.put("dataElementId", "HPCC-null-type");

        Document tbaSvc = new Document("serviceType", "primary_care");
        tbaSvc.put("dataElementId", "TBA-001");

        List<Document> result = invokeMergeServiceArrays(List.of(hpccSvc), List.of(tbaSvc));

        assertEquals(2, result.size());
        assertEquals("HPCC-null-type", result.get(0).getString("dataElementId"));
        assertEquals("TBA-001", result.get(1).getString("dataElementId"));
    }

    @Test
    void mergeServiceArrays_tbaServiceNullType_notIndexed_hpccPreserved() throws Exception {
        // TBA service has null serviceType → not added to index map
        Document hpccSvc = new Document("serviceType", "primary_care");
        hpccSvc.put("dataElementId", "HPCC-001");

        Document tbaSvc = new Document("serviceType", null);
        tbaSvc.put("dataElementId", "TBA-null-type");

        List<Document> result = invokeMergeServiceArrays(List.of(hpccSvc), List.of(tbaSvc));

        // HPCC "primary_care" has no TBA match → kept as-is; TBA null-type was never indexed → not appended
        assertEquals(1, result.size());
        assertEquals("HPCC-001", result.get(0).getString("dataElementId"));
    }

    // ─── convertTbaServiceToDocument — null attrs branch ─────────────────────

    @Test
    void convertTbaServiceToDocument_nullAttrList_producesEmptyServiceAttributes() throws Exception {
        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("primary_care");
        svc.setSv2uSvAtrbAr(null);
        svc.setSv2uSvAtrbArCt(null);

        Document doc = invokeConvertTbaServiceToDocument(svc);

        assertNotNull(doc.get("serviceAttributes"));
        assertTrue(((List<?>) doc.get("serviceAttributes")).isEmpty());
    }

    @Test
    void convertTbaServiceToDocument_nullAttrCount_producesEmptyServiceAttributes() throws Exception {
        PlandesigndataSv2uSvAtrbArItem attr = new PlandesigndataSv2uSvAtrbArItem();
        attr.setSv2uSvAtrbNm("copay");
        attr.setSv2uSvAtrbVl("10");
        attr.setSv2uSvAtrbFldType("money");

        PlandesigndataSv2uSvArItem svc = new PlandesigndataSv2uSvArItem();
        svc.setSv2uSvTypeTx("primary_care");
        svc.setSv2uSvAtrbAr(List.of(attr));
        svc.setSv2uSvAtrbArCt(null); // null count → branch false

        Document doc = invokeConvertTbaServiceToDocument(svc);

        assertTrue(((List<?>) doc.get("serviceAttributes")).isEmpty());
    }

    // ─── mapNetworkArray null / missing-serviceArray branches ────────────────

    @Test
    void mapNetworkArray_nullInput_returnsEmptyList() throws Exception {
        List<Network> result = invokeMapNetworkArray(null);
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void mapNetworkArray_docMissingServiceArrayKey_noServicesSet() throws Exception {
        // Doc does not contain "serviceArray" key → doc.getList returns null → serviceDocs==null branch
        // Network model may default services to null or empty list depending on generated code
        Document doc = new Document("networkType", "in-network");
        doc.put("coinsurancePercent", 10);
        // intentionally no "serviceArray" key

        List<Network> result = invokeMapNetworkArray(List.of(doc));

        assertEquals(1, result.size());
        List<?> services = result.get(0).getServices();
        assertTrue(services == null || services.isEmpty());
    }

    // ─── mapServiceArray null / missing-attributes branches ──────────────────

    @Test
    void mapServiceArray_nullInput_returnsEmptyList() throws Exception {
        List<com.alight.upoint.model.Service> result = invokeMapServiceArray(null);
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void mapServiceArray_serviceDocMissingAttributesKey_noAttributesSet() throws Exception {
        // Service doc has no "serviceAttributes" key → attributeDocs==null branch
        // Service model may default serviceAttributes to null or empty list depending on generated code
        Document serviceDoc = new Document("serviceType", "primary_care");
        serviceDoc.put("dataElementId", "123");
        // intentionally no "serviceAttributes" key

        List<com.alight.upoint.model.Service> result = invokeMapServiceArray(List.of(serviceDoc));

        assertEquals(1, result.size());
        List<?> attrs = result.get(0).getServiceAttributes();
        assertTrue(attrs == null || attrs.isEmpty());
    }
}
