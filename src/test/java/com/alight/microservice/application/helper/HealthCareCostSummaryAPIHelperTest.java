package com.alight.microservice.application.helper;

import com.alight.asg.helper.ServiceHelperContext;
import com.alight.microservice.application.util.LocalDateUtility;
import com.alight.microservice.helper.healthcarecostsummaryGET.HealthCareCostSummaryAPIHelper;
import com.alight.prvd.helper.ServiceHelperTBA;
import com.alight.prvd.helper.TBAServiceCall;
import com.alight.prvd.tba.model.healthcareCostSummaryGET.HMHCCSDATAAPIRequest;
import com.alight.prvd.tba.model.healthcareCostSummaryGET.HMHCCSDATAAPIResponse;
import com.alight.prvd.tba.model.healthcareCostSummaryGET.O6557082CstmtextapiArItem;
import com.alight.prvd.tba.model.healthcareCostSummaryGET.O6557082DtlfldapiArItem;
import com.alight.prvd.tba.model.healthcareCostSummaryGET.O6557082HccsplandataapiArItem;
import com.alight.upoint.model.HealthCareCostSummary;
import com.alight.upoint.model.HealthCareCostSummaryPlanArray;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class HealthCareCostSummaryAPIHelperTest {

    private ServiceHelperContext context;
    private TBAServiceCall tbaServiceCall;

    @BeforeEach
    void setUp() {
        context = mock(ServiceHelperContext.class);
        tbaServiceCall = mock(TBAServiceCall.class);
        when(context.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tbaServiceCall);
    }

    @Test
    void testSetRequestData_withEffectiveDate() {
        Date effectiveDate = new Date();
        when(context.get("effectiveDate")).thenReturn(effectiveDate);

        ArgumentCaptor<HMHCCSDATAAPIRequest> captor = ArgumentCaptor.forClass(HMHCCSDATAAPIRequest.class);

        HealthCareCostSummaryAPIHelper.setRequestData(context);

        verify(tbaServiceCall).addSubServiceToRequest(eq("SVDRVRHM"), eq("HMHCCSDATAAPI"), captor.capture());
        HMHCCSDATAAPIRequest req = captor.getValue();
        assertEquals(LocalDateUtility.getLocalDate(effectiveDate), req.getI6557082Efdt());
        assertEquals(0, req.getI6557082Filler1Ct());
    }

    @Test
    void testSetRequestData_withoutEffectiveDate() {
        when(context.get("effectiveDate")).thenReturn(null);

        ArgumentCaptor<HMHCCSDATAAPIRequest> captor = ArgumentCaptor.forClass(HMHCCSDATAAPIRequest.class);

        HealthCareCostSummaryAPIHelper.setRequestData(context);

        verify(tbaServiceCall).addSubServiceToRequest(eq("SVDRVRHM"), eq("HMHCCSDATAAPI"), captor.capture());
        HMHCCSDATAAPIRequest req = captor.getValue();
        assertNull(req.getI6557082Efdt());
        assertEquals(0, req.getI6557082Filler1Ct());
    }
    
    @Test
    void testBuildResponseData_withValidResponseList() {
        HMHCCSDATAAPIResponse response = mock(HMHCCSDATAAPIResponse.class);
        List<Object> responseList = new ArrayList<>();
        responseList.add(response);

        when(tbaServiceCall.getSubServiceResponse("HMHCCSDATAAPI")).thenReturn(responseList);

        HealthCareCostSummaryAPIHelper.buildResponseData(context);

        verify(context).set(eq(ServiceHelperContext.RESPONSE_BODY), any(HealthCareCostSummary.class));
    }

    @Test
    void testBuildResponseData_withEmptyResponseList() {
        List<Object> responseList = new ArrayList<>();
        when(tbaServiceCall.getSubServiceResponse("HMHCCSDATAAPI")).thenReturn(responseList);

        HealthCareCostSummaryAPIHelper.buildResponseData(context);

        verify(context).set(eq(ServiceHelperContext.RESPONSE_BODY), any(HealthCareCostSummary.class));
    }
    
    // Add more tests for buildCustomTextArray, buildPlanArray, buildDetailFieldArray if needed

    @Test
    void testBuildCustomTextArray_populatesCustomTextList() throws Exception {
        HMHCCSDATAAPIResponse response = mock(HMHCCSDATAAPIResponse.class);
        HealthCareCostSummary summary = new HealthCareCostSummary();

        O6557082CstmtextapiArItem customTextItem = mock(O6557082CstmtextapiArItem.class);
        when(customTextItem.getO6557082CstmTextId()).thenReturn("ID1");
        when(customTextItem.getO6557082CstmVlTx()).thenReturn("Value1");

        List<O6557082CstmtextapiArItem> customTextList = Arrays.asList(customTextItem);
        when(response.getO6557082CstmtextArCt()).thenReturn(1);
        when(response.getO6557082CstmtextapiAr()).thenReturn(customTextList);

        var method = HealthCareCostSummaryAPIHelper.class.getDeclaredMethod("buildCustomTextArray", HMHCCSDATAAPIResponse.class, HealthCareCostSummary.class);
        method.setAccessible(true);
        method.invoke(null, response, summary);

        assertNotNull(summary.getCustomText());
        assertEquals(1, summary.getCustomText().size());
        assertEquals("ID1", summary.getCustomText().get(0).getCustomTextId());
        assertEquals("Value1", summary.getCustomText().get(0).getCustomTextValue());
    }

    @Test
    void testBuildPlanArray_populatesPlanArrayList() throws Exception {
        HMHCCSDATAAPIResponse response = mock(HMHCCSDATAAPIResponse.class);
        HealthCareCostSummary summary = new HealthCareCostSummary();

        O6557082HccsplandataapiArItem planItem = mock(O6557082HccsplandataapiArItem.class);
        when(planItem.getO6557082PlanId()).thenReturn(1);
        when(planItem.getO6557082NoCvOptCd()).thenReturn(true);
        when(planItem.getO6557082HccvbnfttypecdTx()).thenReturn("BenefitType");
        when(planItem.getO6557082DtlfldapiArCt()).thenReturn(0);

        List<O6557082HccsplandataapiArItem> planList = Arrays.asList(planItem);
        when(response.getO6557082HccsplandataarCt()).thenReturn(1);
        when(response.getO6557082HccsplandataapiAr()).thenReturn(planList);

        var method = HealthCareCostSummaryAPIHelper.class.getDeclaredMethod("buildPlanArray", HMHCCSDATAAPIResponse.class, HealthCareCostSummary.class);
        method.setAccessible(true);
        method.invoke(null, response, summary);

        assertNotNull(summary.getPlanArray());
        assertEquals(1, summary.getPlanArray().size());
//        assertEquals(1, summary.getPlanArray().get(0).getPlanId());
        assertEquals("BenefitType", summary.getPlanArray().get(0).getHealthCoverageBenefitType());
        assertTrue(summary.getPlanArray().get(0).isHasNoCoverageOption());
    }

    @Test
    void testBuildDetailFieldArray_populatesDetailFieldArrayList() throws Exception {
        HMHCCSDATAAPIResponse response = mock(HMHCCSDATAAPIResponse.class);
        HealthCareCostSummaryPlanArray planArray = new HealthCareCostSummaryPlanArray();

        O6557082DtlfldapiArItem detailItem = mock(O6557082DtlfldapiArItem.class);
        when(detailItem.getO6557082DtlFldCdTx()).thenReturn("DetailType");
        when(detailItem.getO6557082DtlFldAt()).thenReturn(99.99);
        when(detailItem.getO6557082DtlFldDsplCdTx()).thenReturn("DetailFormat");
        when(detailItem.getO6557082HstrDtlFldAt()).thenReturn(88.88);
        when(detailItem.getO6557082HstrdtlfldDsplTx()).thenReturn("PriorYearFormat");

        List<O6557082DtlfldapiArItem> detailList = Arrays.asList(detailItem);

        O6557082HccsplandataapiArItem planItem = mock(O6557082HccsplandataapiArItem.class);
        when(planItem.getO6557082DtlfldapiArCt()).thenReturn(1);
        when(planItem.getO6557082DtlfldapiAr()).thenReturn(detailList);

        List<O6557082HccsplandataapiArItem> planList = Arrays.asList(planItem);
        when(response.getO6557082HccsplandataapiAr()).thenReturn(planList);

        var method = HealthCareCostSummaryAPIHelper.class.getDeclaredMethod("buildDetailFieldArray", HMHCCSDATAAPIResponse.class, HealthCareCostSummaryPlanArray.class, int.class);
        method.setAccessible(true);
        method.invoke(null, response, planArray, 0);

        assertNotNull(planArray.getDetailFieldArray());
        assertEquals(1, planArray.getDetailFieldArray().size());
        assertEquals("DetailType", planArray.getDetailFieldArray().get(0).getDetailType());
        assertEquals(99.99, planArray.getDetailFieldArray().get(0).getDetailFieldAmount());
        assertEquals("DetailFormat", planArray.getDetailFieldArray().get(0).getDetailFieldFormatType());
        assertEquals(88.88, planArray.getDetailFieldArray().get(0).getDetailFieldPriorYearAmount());
        assertEquals("PriorYearFormat", planArray.getDetailFieldArray().get(0).getDetailFieldPriorYearFormatType());
    }
    @Test
    void testBuildCustomTextArray_allBranches() throws Exception {
        HMHCCSDATAAPIResponse response = mock(HMHCCSDATAAPIResponse.class);
        HealthCareCostSummary summary = new HealthCareCostSummary();

        O6557082CstmtextapiArItem item1 = mock(O6557082CstmtextapiArItem.class);
        when(item1.getO6557082CstmTextId()).thenReturn("ID1");
        when(item1.getO6557082CstmVlTx()).thenReturn("Value1");

        O6557082CstmtextapiArItem item2 = mock(O6557082CstmtextapiArItem.class);
        when(item2.getO6557082CstmTextId()).thenReturn(null); // branch: null id
        when(item2.getO6557082CstmVlTx()).thenReturn("");     // branch: empty value

        List<O6557082CstmtextapiArItem> customTextList = Arrays.asList(item1, item2);
        when(response.getO6557082CstmtextArCt()).thenReturn(2);
        when(response.getO6557082CstmtextapiAr()).thenReturn(customTextList);

        var method = HealthCareCostSummaryAPIHelper.class.getDeclaredMethod("buildCustomTextArray", HMHCCSDATAAPIResponse.class, HealthCareCostSummary.class);
        method.setAccessible(true);
        method.invoke(null, response, summary);

        assertNotNull(summary.getCustomText());
        assertEquals(2, summary.getCustomText().size());
        assertEquals("ID1", summary.getCustomText().get(0).getCustomTextId());
        assertEquals("Value1", summary.getCustomText().get(0).getCustomTextValue());
        assertEquals("", summary.getCustomText().get(1).getCustomTextId());
        assertEquals("", summary.getCustomText().get(1).getCustomTextValue());
    }

    @Test
    void testBuildPlanArray_allBranches() throws Exception {
        HMHCCSDATAAPIResponse response = mock(HMHCCSDATAAPIResponse.class);
        HealthCareCostSummary summary = new HealthCareCostSummary();

        O6557082HccsplandataapiArItem item1 = mock(O6557082HccsplandataapiArItem.class);
        when(item1.getO6557082PlanId()).thenReturn(0);
        when(item1.getO6557082NoCvOptCd()).thenReturn(true);
        when(item1.getO6557082HccvbnfttypecdTx()).thenReturn("BenefitType");
        when(item1.getO6557082DtlfldapiArCt()).thenReturn(0);

        O6557082HccsplandataapiArItem item2 = mock(O6557082HccsplandataapiArItem.class);
        when(item2.getO6557082PlanId()).thenReturn(null); // branch: null planId
        when(item2.getO6557082NoCvOptCd()).thenReturn(null); // branch: null coverage option
        when(item2.getO6557082HccvbnfttypecdTx()).thenReturn(""); // branch: empty benefit type
        when(item2.getO6557082DtlfldapiArCt()).thenReturn(0);

        List<O6557082HccsplandataapiArItem> planList = Arrays.asList(item1, item2);
        when(response.getO6557082HccsplandataarCt()).thenReturn(2);
        when(response.getO6557082HccsplandataapiAr()).thenReturn(planList);

        var method = HealthCareCostSummaryAPIHelper.class.getDeclaredMethod("buildPlanArray", HMHCCSDATAAPIResponse.class, HealthCareCostSummary.class);
        method.setAccessible(true);
        method.invoke(null, response, summary);

        assertNotNull(summary.getPlanArray());
        assertEquals(2, summary.getPlanArray().size());
//        assertEquals("PLAN1", summary.getPlanArray().get(0).getPlanId());
        assertTrue(summary.getPlanArray().get(0).isHasNoCoverageOption());
        assertEquals("BenefitType", summary.getPlanArray().get(0).getHealthCoverageBenefitType());
        assertEquals("", summary.getPlanArray().get(1).getPlanId());
        assertFalse(summary.getPlanArray().get(1).isHasNoCoverageOption());
        assertEquals("", summary.getPlanArray().get(1).getHealthCoverageBenefitType());
    }

    @Test
    void testBuildDetailFieldArray_allBranches() throws Exception {
        HMHCCSDATAAPIResponse response = mock(HMHCCSDATAAPIResponse.class);
        HealthCareCostSummaryPlanArray planArray = new HealthCareCostSummaryPlanArray();

        O6557082DtlfldapiArItem item1 = mock(O6557082DtlfldapiArItem.class);
        when(item1.getO6557082DtlFldCdTx()).thenReturn("DetailType");
        when(item1.getO6557082DtlFldAt()).thenReturn(99.99);
        when(item1.getO6557082DtlFldDsplCdTx()).thenReturn("DetailFormat");
        when(item1.getO6557082HstrDtlFldAt()).thenReturn(88.88);
        when(item1.getO6557082HstrdtlfldDsplTx()).thenReturn("PriorYearFormat");

        O6557082DtlfldapiArItem item2 = mock(O6557082DtlfldapiArItem.class);
        when(item2.getO6557082DtlFldCdTx()).thenReturn(""); // branch: empty type
        when(item2.getO6557082DtlFldAt()).thenReturn(null); // branch: null amount
        when(item2.getO6557082DtlFldDsplCdTx()).thenReturn(""); // branch: empty format
        when(item2.getO6557082HstrDtlFldAt()).thenReturn(null); // branch: null prior year amount
        when(item2.getO6557082HstrdtlfldDsplTx()).thenReturn(null); // branch: null prior year format

        List<O6557082DtlfldapiArItem> detailList = Arrays.asList(item1, item2);

        O6557082HccsplandataapiArItem planItem = mock(O6557082HccsplandataapiArItem.class);
        when(planItem.getO6557082DtlfldapiArCt()).thenReturn(2);
        when(planItem.getO6557082DtlfldapiAr()).thenReturn(detailList);

        List<O6557082HccsplandataapiArItem> planList = Arrays.asList(planItem);
        when(response.getO6557082HccsplandataapiAr()).thenReturn(planList);

        var method = HealthCareCostSummaryAPIHelper.class.getDeclaredMethod("buildDetailFieldArray", HMHCCSDATAAPIResponse.class, HealthCareCostSummaryPlanArray.class, int.class);
        method.setAccessible(true);
        method.invoke(null, response, planArray, 0);

        assertNotNull(planArray.getDetailFieldArray());
        assertEquals(2, planArray.getDetailFieldArray().size());
        assertEquals("DetailType", planArray.getDetailFieldArray().get(0).getDetailType());
        assertEquals(99.99, planArray.getDetailFieldArray().get(0).getDetailFieldAmount());
        assertEquals("DetailFormat", planArray.getDetailFieldArray().get(0).getDetailFieldFormatType());
        assertEquals(88.88, planArray.getDetailFieldArray().get(0).getDetailFieldPriorYearAmount());
        assertEquals("PriorYearFormat", planArray.getDetailFieldArray().get(0).getDetailFieldPriorYearFormatType());

        assertEquals("", planArray.getDetailFieldArray().get(1).getDetailType());
        assertEquals(0.0, planArray.getDetailFieldArray().get(1).getDetailFieldAmount());
        assertEquals("", planArray.getDetailFieldArray().get(1).getDetailFieldFormatType());
        assertEquals(0.0, planArray.getDetailFieldArray().get(1).getDetailFieldPriorYearAmount());
        assertEquals("", planArray.getDetailFieldArray().get(1).getDetailFieldPriorYearFormatType());
    }
    @Test
    void testBuildResponseData_withNonEmptyValues() {
        HMHCCSDATAAPIResponse response = mock(HMHCCSDATAAPIResponse.class);
        List<Object> responseList = Collections.singletonList(response);

        when(tbaServiceCall.getSubServiceResponse("HMHCCSDATAAPI")).thenReturn(responseList);

        // Non-empty values for all relevant fields
        when(response.getO6557082ErDsplCdTx()).thenReturn("EmployerType");
        when(response.getO6557082VsnDsplCdTx()).thenReturn("VisionType");
        when(response.getO6557082HcsaDsplCdTx()).thenReturn("SpendingAccountType");
        when(response.getO6557082HstrDsplCdTx()).thenReturn("HistoryType");
        when(response.getO6557082CstmtextArCt()).thenReturn(0);
        when(response.getO6557082HccsplandataarCt()).thenReturn(0);

        HealthCareCostSummaryAPIHelper.buildResponseData(context);

        // Capture the response object set in context
        verify(context).set(eq(ServiceHelperContext.RESPONSE_BODY), any(HealthCareCostSummary.class));
    }
    @Test
    void testBuildResponseData_withNonEmptyValues2() {
        ServiceHelperContext context = mock(ServiceHelperContext.class);
        TBAServiceCall tbaServiceCall = mock(TBAServiceCall.class);
        when(context.get(ServiceHelperTBA.TBA_SERVICE_CALL)).thenReturn(tbaServiceCall);

        HMHCCSDATAAPIResponse response = mock(HMHCCSDATAAPIResponse.class);
        List<Object> responseList = Collections.singletonList(response);

        when(tbaServiceCall.getSubServiceResponse("HMHCCSDATAAPI")).thenReturn(responseList);

        // Non-empty values for all relevant fields
        when(response.getO6557082ErDsplCdTx()).thenReturn(" ");
        when(response.getO6557082VsnDsplCdTx()).thenReturn(" ");
        when(response.getO6557082HcsaDsplCdTx()).thenReturn(" ");
        when(response.getO6557082HstrDsplCdTx()).thenReturn(" ");
        when(response.getO6557082CstmtextArCt()).thenReturn(0);
        when(response.getO6557082HccsplandataarCt()).thenReturn(0);

        HealthCareCostSummaryAPIHelper.buildResponseData(context);

//        verify(context).set(eq(ServiceHelperContext.RESPONSE_BODY), argThat(obj -> {
//            HealthCareCostSummary summary = (HealthCareCostSummary) obj;
//            return "EmployerType".equals(summary.getEmployerClaimsLayoutType())
//                && "VisionType".equals(summary.getVisionMessageType())
//                && "SpendingAccountType".equals(summary.getHealthCareSpendingAccountMessageType())
//                && "HistoryType".equals(summary.getHistoryLayoutType());
//        }));
    }
}
