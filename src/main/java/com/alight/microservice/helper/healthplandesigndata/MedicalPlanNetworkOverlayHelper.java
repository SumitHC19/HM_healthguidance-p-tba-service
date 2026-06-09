package com.alight.microservice.helper.healthplandesigndata;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.bson.Document;

import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uNtwrArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvAtrbArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.SAVVIPLANDESIGNDATAResponse;
import com.alight.upoint.model.Network;
import com.alight.upoint.model.Service;
import com.alight.upoint.model.ServiceAttribute;
import com.aonhewitt.logging.events.ErrorLogEvent;
import com.aonhewitt.logging.helpers.ErrorLogEventHelper;

/**
 * Handles TBA overlay logic for medical_plan options.
 * TBA network response data is overlaid on top of HPCC MongoDB networkArray data.
 * TBA non-null values take priority over HPCC; null TBA values fall back to HPCC.
 */
public class MedicalPlanNetworkOverlayHelper {

	/**
	 * Build the final Network list for a medical_plan option by overlaying
	 * TBA network data on top of the HPCC MongoDB networkArray document.
	 *
	 * @param response       TBA response
	 * @param planIndex      index of the current plan in the TBA response
	 * @param optionIndex    index of the current option in the TBA response
	 * @param hpccNetworkDoc the single networkArray Document from pddProvisionsData (may be null)
	 */
	public static List<Network> buildMedicalNetworks(
			SAVVIPLANDESIGNDATAResponse response,
			int planIndex, int optionIndex,
			Document hpccNetworkDoc) {

		try {
			// HPCC side: wrap single Document in list for merge
			List<Document> hpccNetworks = hpccNetworkDoc != null
					? List.of(hpccNetworkDoc) : new ArrayList<>();

			// TBA side: extract and convert TBA network items to Documents
			List<PlandesigndataSv2uNtwrArItem> tbaNtwrList = response
					.getSv2uPlanArEntry(planIndex).getSv2uOptArEntry(optionIndex).getSv2uNtwrAr();
			Integer tbaNetworkCount = response
					.getSv2uPlanArEntry(planIndex).getSv2uOptArEntry(optionIndex).getSv2uNtwrArCt();
			List<Document> tbaNetworkDocs = convertTbaNetworkListToDocuments(tbaNtwrList, tbaNetworkCount);

			// Merge: TBA overlays HPCC (TBA wins for non-null values)
			List<Document> mergedDocs = mergeNetworkArrays(hpccNetworks, tbaNetworkDocs);
			return mapNetworkArray(mergedDocs);
		} catch (Exception e) {
			ErrorLogEventHelper.logErrorEvent("MedicalPlanNetworkOverlayHelper",
					e.getMessage(), "", e, ErrorLogEvent.ERROR_SEVERITY);
			return new ArrayList<>();
		}
	}

	// ─────────────────────────────────────────────────────────────────────────
	// Merge logic
	// ─────────────────────────────────────────────────────────────────────────

	/**
	 * Merge HPCC and TBA networkArrays, keyed on networkType.
	 * TBA values take priority; HPCC-only networks are preserved as-is;
	 * TBA-only networks (not matched in HPCC) are appended.
	 */
	private static List<Document> mergeNetworkArrays(
			List<Document> hpccNetworks, List<Document> tbaNetworks) {

		if (hpccNetworks == null || hpccNetworks.isEmpty()) {
			return tbaNetworks != null ? tbaNetworks : new ArrayList<>();
		}
		if (tbaNetworks == null || tbaNetworks.isEmpty()) {
			return hpccNetworks;
		}

		// Index TBA networks by networkType
		Map<String, Document> tbaByType = new LinkedHashMap<>();
		for (Document tbaNet : tbaNetworks) {
			String nt = tbaNet.getString("networkType");
			if (nt != null) tbaByType.put(nt, tbaNet);
		}

		List<Document> merged = new ArrayList<>();
		for (Document hpccNet : hpccNetworks) {
			String networkType = hpccNet.getString("networkType");
			Document tbaNet = (networkType != null) ? tbaByType.remove(networkType) : null;
			// Network only in HPCC — use as-is; exists in both — merge, TBA wins
			merged.add(tbaNet == null ? hpccNet : mergeNetworkDocument(hpccNet, tbaNet));
		}
		// Append any TBA-only networks not matched to an HPCC network type
		merged.addAll(tbaByType.values());
		return merged;
	}

	/**
	 * Merge a pair of network Documents (same networkType).
	 * TBA value wins when non-null; falls back to HPCC when TBA value is null.
	 */
	private static Document mergeNetworkDocument(Document hpcc, Document tba) {
		Document result = new Document();

		List<String> scalarFields = List.of(
				"networkType", "coinsurancePercent", "copayAmount",
				"individualAnnualDeductibleAmount", "singleAnnualDeductibleAmount",
				"familyAnnualDeductibleAmount", "individualOutOfPocketMaxAmount",
				"singleOutOfPocketMaxAmount", "familyOutOfPocketMaxAmount",
				"individualAnnualLimit", "familyAnnualLimit",
				"lifeTimeLimit", "subscriberWellnessBenefit", "spouseWellnessBenefit",
				"childWellnessBenefit", "wellnessChildLimit",
				"hasPreventiveCare", "isCopayDeductible", "onlyCoversEnumeratedServices",
				"payOutStartingOn");

		for (String field : scalarFields) {
			Object tbaVal  = tba.get(field);
			Object hpccVal = hpcc.get(field);
			result.put(field, tbaVal != null ? tbaVal : hpccVal);
		}

		// Merge serviceArray: TBA service wins per serviceType; HPCC-only services appended
		List<Document> hpccServices = hpcc.getList("serviceArray", Document.class);
		List<Document> tbaServices  = tba.getList("serviceArray", Document.class);
		result.put("serviceArray", mergeServiceArrays(hpccServices, tbaServices));
		return result;
	}

	/**
	 * Merge service arrays keyed on serviceType.
	 * TBA service wins as-is per serviceType; HPCC-only services are appended.
	 */
	private static List<Document> mergeServiceArrays(
			List<Document> hpccServices, List<Document> tbaServices) {

		if (hpccServices == null || hpccServices.isEmpty()) {
			return tbaServices != null ? tbaServices : new ArrayList<>();
		}
		if (tbaServices == null || tbaServices.isEmpty()) {
			return hpccServices;
		}

		// Index TBA services by serviceType
		Map<String, Document> tbaByServiceType = new LinkedHashMap<>();
		for (Document s : tbaServices) {
			String st = s.getString("serviceType");
			if (st != null) tbaByServiceType.put(st, s);
		}

		List<Document> result = new ArrayList<>();
		for (Document hpccSvc : hpccServices) {
			String serviceType = hpccSvc.getString("serviceType");
			Document tbaSvc = (serviceType != null) ? tbaByServiceType.remove(serviceType) : null;
			// TBA wins for matching serviceType; else use HPCC
			result.add(tbaSvc != null ? tbaSvc : hpccSvc);
		}
		// Append TBA-only services not present in HPCC
		result.addAll(tbaByServiceType.values());
		return result;
	}

	// ─────────────────────────────────────────────────────────────────────────
	// TBA → Document converters
	// ─────────────────────────────────────────────────────────────────────────

	private static List<Document> convertTbaNetworkListToDocuments(
			List<PlandesigndataSv2uNtwrArItem> tbaNetworks, Integer count) {
		List<Document> docs = new ArrayList<>();
		if (tbaNetworks == null || count == null || count == 0) return docs;
		for (int i = 0; i < count && i < tbaNetworks.size(); i++) {
			docs.add(convertTbaNetworkToDocument(tbaNetworks.get(i)));
		}
		return docs;
	}

	private static Document convertTbaNetworkToDocument(PlandesigndataSv2uNtwrArItem tba) {
		Document doc = new Document();

		// networkType: trimmed String
		doc.put("networkType",                      StringUtils.trimToNull(tba.getSv2uNtwrTypeTx()));
		// monetary / percent fields: COBOL fixed-width Strings → parsed numeric
		doc.put("coinsurancePercent",               parseIntegerValue(tba.getSv2uCinsPt()));
		doc.put("copayAmount",                      parseDoubleValue(tba.getSv2uCopayAt()));
		doc.put("individualAnnualDeductibleAmount", parseDoubleValue(tba.getSv2uIndvAnnDedAt()));
		doc.put("singleAnnualDeductibleAmount",     parseDoubleValue(tba.getSv2uSnglAnnDedAt()));
		doc.put("familyAnnualDeductibleAmount",     parseDoubleValue(tba.getSv2uFmlyAnnDedAt()));
		doc.put("individualOutOfPocketMaxAmount",   parseDoubleValue(tba.getSv2uIndvOopMaxAt()));
		doc.put("singleOutOfPocketMaxAmount",       parseDoubleValue(tba.getSv2uSnglOopMaxAt()));
		doc.put("familyOutOfPocketMaxAmount",       parseDoubleValue(tba.getSv2uFmlyOopMaxAt()));
		doc.put("individualAnnualLimit",            parseDoubleValue(tba.getSv2uIndvAnnLmtAt()));
		doc.put("familyAnnualLimit",                parseDoubleValue(tba.getSv2uFmlyAnnLmtAt()));
		doc.put("lifeTimeLimit",                    null);
		doc.put("subscriberWellnessBenefit",        parseDoubleValue(tba.getSv2uSubsWlnsBnftAt()));
		doc.put("spouseWellnessBenefit",            parseDoubleValue(tba.getSv2uSpsWlnsBnftAt()));
		doc.put("childWellnessBenefit",             parseDoubleValue(tba.getSv2uChldWlnsBnftAt()));
		doc.put("wellnessChildLimit",               parseDoubleValue(tba.getSv2uWlnsBnftLmtAt()));
		doc.put("hasPreventiveCare",                tba.getSv2uHasPrvntCr());
		doc.put("isCopayDeductible",                tba.getSv2uIsCopayDeduct());
		doc.put("onlyCoversEnumeratedServices",     tba.getSv2uCvEnumSrv());
		Double payOut = tba.getSv2uPayOutStrtOn();
		doc.put("payOutStartingOn",payOut != null ? payOut.longValue() : null);
		// services
		doc.put("serviceArray", convertTbaServiceListToDocuments(tba.getSv2uSvAr(), tba.getSv2uSvArCt()));
		return doc;
	}

	private static List<Document> convertTbaServiceListToDocuments(
			List<PlandesigndataSv2uSvArItem> tbaServices, Integer count) {
		List<Document> docs = new ArrayList<>();
		if (tbaServices == null || count == null || count == 0) return docs;
		for (int i = 0; i < count && i < tbaServices.size(); i++) {
			docs.add(convertTbaServiceToDocument(tbaServices.get(i)));
		}
		return docs;
	}

	private static Document convertTbaServiceToDocument(PlandesigndataSv2uSvArItem tba) {
		Document doc = new Document();
		doc.put("serviceType",     StringUtils.trimToNull(tba.getSv2uSvTypeTx()));
		doc.put("dataElementId",   StringUtils.trimToNull(tba.getSv2uDataId()));
		doc.put("dataElementText", StringUtils.trimToNull(tba.getSv2uDataElmTx()));

		List<Document> attrDocs = new ArrayList<>();
		List<PlandesigndataSv2uSvAtrbArItem> tbaAttrs = tba.getSv2uSvAtrbAr();
		Integer attrCount = tba.getSv2uSvAtrbArCt();
		if (tbaAttrs != null && attrCount != null) {
			for (int i = 0; i < attrCount && i < tbaAttrs.size(); i++) {
				PlandesigndataSv2uSvAtrbArItem attr = tbaAttrs.get(i);
				Document attrDoc = new Document();
				String attrType = StringUtils.trimToNull(attr.getSv2uSvAtrbFldType());
				attrDoc.put("attributeName",  StringUtils.trimToNull(attr.getSv2uSvAtrbNm()));
				// "percent"/"money"/"number" → Integer or Double; "boolean" → Boolean; else → String or null
				attrDoc.put("attributeValue", parseAttributeValue(attr.getSv2uSvAtrbVl(), attrType));
				attrDoc.put("attributeType",  attrType);
				attrDocs.add(attrDoc);
			}
		}
		doc.put("serviceAttributes", attrDocs);
		return doc;
	}

	// ─────────────────────────────────────────────────────────────────────────
	// Document → Model mappers
	// ─────────────────────────────────────────────────────────────────────────

	private static List<Network> mapNetworkArray(List<Document> networkDocs) {
		List<Network> networkList = new ArrayList<>();
		if (networkDocs == null) return networkList;

		for (Document doc : networkDocs) {
			Network network = new Network();
			network.setNetworkType(doc.getString("networkType"));
			network.setCoinsurancePercent(doc.getInteger("coinsurancePercent"));
			network.setCopayAmount(getDoubleValue(doc, "copayAmount"));
			network.setIndividualAnnualDeductibleAmount(getDoubleValue(doc, "individualAnnualDeductibleAmount"));
			network.setSingleAnnualDeductibleAmount(getDoubleValue(doc, "singleAnnualDeductibleAmount"));
			network.setFamilyAnnualDeductibleAmount(getDoubleValue(doc, "familyAnnualDeductibleAmount"));
			network.setIndividualOutOfPocketMaxAmount(getDoubleValue(doc, "individualOutOfPocketMaxAmount"));
			network.setSingleOutOfPocketMaxAmount(getDoubleValue(doc, "singleOutOfPocketMaxAmount"));
			network.setFamilyOutOfPocketMaxAmount(getDoubleValue(doc, "familyOutOfPocketMaxAmount"));
			network.setIndividualAnnualLimit(getDoubleValue(doc, "individualAnnualLimit"));
			network.setfamilyAnnualLimit(getDoubleValue(doc, "familyAnnualLimit"));
			network.setLifeTimeLimit(getDoubleValue(doc, "lifeTimeLimit"));
			network.setSubscriberWellnessBenefit(getDoubleValue(doc, "subscriberWellnessBenefit"));
			network.setSpouseWellnessBenefit(getDoubleValue(doc, "spouseWellnessBenefit"));
			network.setChildWellnessBenefit(getDoubleValue(doc, "childWellnessBenefit"));
			network.setWellnessChildLimit(getDoubleValue(doc, "wellnessChildLimit"));
			network.setHasPreventiveCare(doc.getBoolean("hasPreventiveCare"));
			network.setIsCopayDeductible(doc.getBoolean("isCopayDeductible"));
			network.setOnlyCoversEnumeratedServices(doc.getBoolean("onlyCoversEnumeratedServices"));
			network.setPayOutStartingOn(doc.getLong("payOutStartingOn"));

			List<Document> serviceDocs = doc.getList("serviceArray", Document.class);
			if (serviceDocs != null) {
				network.setServices(mapServiceArray(serviceDocs));
			}
			networkList.add(network);
		}
		return networkList;
	}

	private static List<Service> mapServiceArray(List<Document> serviceDocs) {
		List<Service> serviceList = new ArrayList<>();
		if (serviceDocs == null) return serviceList;

		for (Document serviceDoc : serviceDocs) {
			Service svc = new Service();
			svc.setServiceType(serviceDoc.getString("serviceType"));
			svc.setDataElementId(serviceDoc.getString("dataElementId"));
			svc.setDataElementText(serviceDoc.getString("dataElementText"));

			List<Document> attributeDocs = serviceDoc.getList("serviceAttributes", Document.class);
			if (attributeDocs != null) {
				List<ServiceAttribute> attributeList = new ArrayList<>();
				for (Document attrDoc : attributeDocs) {
					ServiceAttribute attribute = new ServiceAttribute();
					attribute.setAttributeName(attrDoc.getString("attributeName"));
					// attributeValue is already the correct Java type (Integer/Double/Boolean/String/null)
					// stored by convertTbaServiceToDocument — retrieve as raw Object to preserve type
					attribute.setAttributeValue(attrDoc.get("attributeValue"));
					attribute.setAttributeType(attrDoc.getString("attributeType"));
					attributeList.add(attribute);
				}
				svc.setServiceAttributes(attributeList);
			}
			serviceList.add(svc);
		}
		return serviceList;
	}

	// ─────────────────────────────────────────────────────────────────────────
	// Utilities
	// ─────────────────────────────────────────────────────────────────────────

	/**
	 * Safely read a Double from a Document that may store the value as Integer, Double, or Long.
	 */
	private static Double getDoubleValue(Document doc, String key) {
		Object value = doc.get(key);
		if (value == null)            return null;
		if (value instanceof Integer) return ((Integer) value).doubleValue();
		if (value instanceof Double)  return (Double) value;
		if (value instanceof Long)    return ((Long) value).doubleValue();
		return null;
	}

	/**
	 * Parse a fixed-width COBOL String to Double. Returns null if blank or unparseable.
	 */
	private static Double parseDoubleValue(String val) {
		String trimmed = StringUtils.trimToNull(val);
		if (trimmed == null) return null;
		try { return Double.parseDouble(trimmed); } catch (NumberFormatException e) { return null; }
	}

	/**
	 * Parse a fixed-width COBOL String to Integer. Returns null if blank or unparseable.
	 */
	private static Integer parseIntegerValue(String val) {
		String trimmed = StringUtils.trimToNull(val);
		if (trimmed == null) return null;
		try { return Integer.parseInt(trimmed); } catch (NumberFormatException e) { return null; }
	}

	/**
	 * Coerce a raw TBA String attribute value to the correct Java type based on attributeType,
	 * matching the types produced by the MongoDB path so JSON serialisation is consistent.
	 *
	 * TBA attributeType values observed in production:
	 *   "percent" / "money" / "number"  → Integer (whole) or Double (decimal); null if blank
	 *   "boolean"                        → Boolean (handles "true"/"false" and "Y"/"N"); null if blank
	 *   "string" / anything else         → trimmed String; null if blank
	 */
	private static Object parseAttributeValue(String rawValue, String fieldType) {
		String trimmed = StringUtils.trimToNull(rawValue);
		if (trimmed == null) return null;
		if (fieldType == null) return trimmed;

		switch (fieldType.toLowerCase().trim()) {
			case "percent":
			case "percentage":
			case "money":
			case "currency":
			case "number":
				try { return Integer.parseInt(trimmed); }
				catch (NumberFormatException e1) {
					try {
						Double d = Double.parseDouble(trimmed);
						// "0.0", "25.0" etc — whole-number doubles returned as Integer
						if (!Double.isInfinite(d) && d == Math.floor(d) && d >= Integer.MIN_VALUE && d <= Integer.MAX_VALUE) {
							return d.intValue();
						}
						return d;
					}
					catch (NumberFormatException e2) { return trimmed; }
				}
			case "boolean":
				if ("true".equalsIgnoreCase(trimmed)  || "Y".equalsIgnoreCase(trimmed))  return Boolean.TRUE;
				if ("false".equalsIgnoreCase(trimmed) || "N".equalsIgnoreCase(trimmed)) return Boolean.FALSE;
				return trimmed;
			default:
				// "string" and any unrecognised type — return as-is
				return trimmed;
		}
	}
}
