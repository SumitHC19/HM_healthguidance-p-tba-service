package com.alight.microservice.helper.healthplandesigndata;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.bson.Document;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.util.ObjectUtils;

import com.alight.asg.helper.ServiceHelperContext;
import com.alight.asg.model.header.v1_0.RequestHeader;
import com.alight.asg.model.token.v1_0.IdMapping;
import com.alight.asg.model.token.v1_0.PersonSessionToken;
import com.alight.logging.helpers.InfoTypeLogEventHelper;
import com.alight.prvd.helper.ServiceHelperTBA;
import com.alight.prvd.helper.TBAServiceCall;
import com.alight.prvd.helper.TBASubServiceHelper;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uNtwrArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.PlandesigndataSv2uSvAtrbArItem;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.SAVVIPLANDESIGNDATARequest;
import com.alight.prvd.tba.model.healthPlanDesignDataGET.SAVVIPLANDESIGNDATAResponse;
import com.alight.upoint.model.HealthPlanDesignDataResponse;
import com.alight.upoint.model.Network;
import com.alight.upoint.model.Plan;
import com.alight.upoint.model.PlanOption;
import com.alight.upoint.model.Service;
import com.alight.upoint.model.ServiceAttribute;
import com.aonhewitt.logging.events.ErrorLogEvent;
import com.aonhewitt.logging.helpers.ErrorLogEventHelper;
import com.aonhewitt.portal.util.BusinessInstanceObject;
import com.aonhewitt.portal.util.SessionTokenParserUtil;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;


public class HealthPlanDesignDataAPIHelper implements TBASubServiceHelper{
	
	static String service = "SVDRVRHM";
	static String subService = "SAVVIPLANDESIGNDATA";
	private static final String HM_PLANCHOICE_REFERENCEID = "healthManagementPlanChoiceReferenceId";
	
	
	public static void setRequestData(ServiceHelperContext aContext) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);
		SAVVIPLANDESIGNDATARequest req = new SAVVIPLANDESIGNDATARequest();
		// Set filler count to 0 for empty request
		req.setFiller1Ct(0);
		tbaSvcCall.addSubServiceToRequest(service, subService, req);
		
	}

	public static void buildResponseData(ServiceHelperContext aContext) {
		TBAServiceCall tbaSvcCall = (TBAServiceCall) aContext.get(ServiceHelperTBA.TBA_SERVICE_CALL);		
		List<Object> responseList = tbaSvcCall.getSubServiceResponse(subService);
		
		/*
		 * Process the sTBA structure here. Use it to create a new Json
		 * structure and populate the Json elements.
		 */
		
		SAVVIPLANDESIGNDATAResponse response = null;		
		HealthPlanDesignDataResponse healthPlanDesignDataResponse = new HealthPlanDesignDataResponse();
		List<Plan> plansList = new ArrayList<>();
		
		// Fetch MongoDB document
		Document hpccDocument = null;
		
		if (!ObjectUtils.isEmpty(responseList)) {
			response = (SAVVIPLANDESIGNDATAResponse) responseList.get(0);
			
			// Query MongoDB
			if (response.getSv2uPlanArCt() > 0) {
				try {
					MongoCollection<Document> mongoCollection = getMongoCollection(aContext);
					if (mongoCollection != null) {
						String refId = buildHpccRefId(aContext);
					hpccDocument = fetchHpccDoc(mongoCollection, refId).orElse(null);
					}
				} catch (Exception e) {
					ErrorLogEventHelper.logErrorEvent("HealthPlanDesignDataAPIHelper", e.getMessage(), "", e, ErrorLogEvent.ERROR_SEVERITY);
				}
			}
			
			// Get plan count from response
			int planCount = response.getSv2uPlanArCt();
			
			// Iterate through each plan
			for (int planIndex = 0; planIndex < planCount; planIndex++) {
				Plan plan = new Plan();

				plan.setPlanId(response.getSv2uPlanArEntry(planIndex).getSv2uPlanIdTx());
				plan.setProductType(response.getSv2uPlanArEntry(planIndex).getSv2uPrdcTypeTx());
				plan.setEffectiveBeginDate(response.getSv2uPlanArEntry(planIndex).getSv2uEfbegdt());
				plan.setEffectiveEndDate(response.getSv2uPlanArEntry(planIndex).getSv2uEfenddt());
				
				// Build options list for this plan
				String productType = response.getSv2uPlanArEntry(planIndex).getSv2uPrdcTypeTx();
				List<PlanOption> optionsList = buildOptionsList(response, planIndex, hpccDocument, productType);
				plan.setOptions(optionsList);
				
				plansList.add(plan);
			}
		}
		
		healthPlanDesignDataResponse.setPlans(plansList);
		aContext.set(ServiceHelperContext.RESPONSE_BODY, healthPlanDesignDataResponse);
	}
	
	/**
	 * Build Options list for a plan
	 */
	private static List<PlanOption> buildOptionsList(SAVVIPLANDESIGNDATAResponse response, int planIndex, Document mongoDocument, String productType) {
		List<PlanOption> options = new ArrayList<>();
		
		try {
			// Get option count for this plan
			int optionCount = response.getSv2uPlanArEntry(planIndex).getSv2uOptArCt();
			
			for (int optionIndex = 0; optionIndex < optionCount; optionIndex++) {
				PlanOption option = new PlanOption();
				
				// Map option fields from TBA
				option.setOptionId(response.getSv2uPlanArEntry(planIndex)
						.getSv2uOptArEntry(optionIndex)
						.getSv2uOptId());
				
				option.setOptionType(response.getSv2uPlanArEntry(planIndex)
						.getSv2uOptArEntry(optionIndex)
						.getSv2uOptTypeTx());
				
				option.setCompositePlanDesignId(response.getSv2uPlanArEntry(planIndex)
						.getSv2uOptArEntry(optionIndex)
						.getSv2uCmpsPldsId());
				
				option.setCoverageId(response.getSv2uPlanArEntry(planIndex)
						.getSv2uOptArEntry(optionIndex).getSv2uCvId());
				
				option.setHcCarrierPrcsID(response.getSv2uPlanArEntry(planIndex)
						.getSv2uOptArEntry(optionIndex).getSv2uHcCarrPrcsId());
				
				// Extract network array:
				// - medical_plan  → from TBA response
				// - dental_plan / vision_plan → from MongoDB
				if ("medical_plan".equalsIgnoreCase(productType)) {
					try {
						// Trim whitespace — TBA String fields are fixed-width and may be padded
						String currentCompositePlanDesignId = StringUtils.trimToNull(
								option.getCompositePlanDesignId());
						// Fetch HPCC network doc if we have a valid ID
						Document hpccNetworkDoc = null;
						if (mongoDocument != null
								&& currentCompositePlanDesignId != null
								&& !currentCompositePlanDesignId.matches("0+")) {
							Optional<Document> networkArrayDocOpt = extractPddNetworkDoc(
									mongoDocument, currentCompositePlanDesignId,
									response.getSv2uPlanArEntry(planIndex).getSv2uEfbegdt());
							hpccNetworkDoc = networkArrayDocOpt.orElse(null);
						}
						// medical_plan: TBA overlay on top of HPCC
						List<Network> networks = MedicalPlanNetworkOverlayHelper.buildMedicalNetworks(
								response, planIndex, optionIndex, hpccNetworkDoc);
						if (networks != null && !networks.isEmpty()) {
							option.setNetworks(networks);
						}
					} catch (Exception e) {
						ErrorLogEventHelper.logErrorEvent("HealthPlanDesignDataAPIHelper",
								e.getMessage(), "", e, ErrorLogEvent.ERROR_SEVERITY);
					}
				} else if (mongoDocument != null && isNetworkEligiblePlanType(productType)) {
					try {
						// Trim whitespace — TBA String fields are fixed-width and may be padded
						String currentCompositePlanDesignId = StringUtils.trimToNull(
								option.getCompositePlanDesignId());
						// Skip if blank or all zeros — no valid ID from TBA
						if (currentCompositePlanDesignId != null
								&& !currentCompositePlanDesignId.matches("0+")) {
							Optional<Document> networkArrayDocOpt = extractPddNetworkDoc(
								mongoDocument, currentCompositePlanDesignId,
								response.getSv2uPlanArEntry(planIndex).getSv2uEfbegdt());
							// dental_plan / vision_plan: HPCC data only, no TBA overlay
							networkArrayDocOpt.ifPresent(doc -> option.setNetworks(List.of(mapNetwork(doc))));
						}
					} catch (Exception e) {
						ErrorLogEventHelper.logErrorEvent("HealthPlanDesignDataAPIHelper",
								e.getMessage(), "", e, ErrorLogEvent.ERROR_SEVERITY);
					}
				}
				
				options.add(option);
			}
		} catch (Exception e) {
			ErrorLogEventHelper.logErrorEvent("HealthPlanDesignDataAPIHelper",
					e.getMessage(), "", e, ErrorLogEvent.ERROR_SEVERITY);
		}
		
		return options;
	}
	
	/**
	 * Get MongoDB collection from ServiceHelperContext 
	 */
	private static MongoCollection<Document> getMongoCollection(ServiceHelperContext context) {
		try {
			if (context != null) {
				ApplicationContext appContext = context.getApplicationContext();
				
				if (appContext != null) {
					Environment env = appContext.getEnvironment();
					MongoClient mongoClient = appContext.getBean(MongoClient.class);
					
					if (env != null && mongoClient != null) {
						String dbName = env.getProperty("app.udp.db");
						String collectionName = env.getProperty("app.udp.provision-collection-name");
						
						if (dbName != null && collectionName != null) {
							MongoDatabase mongoDb = mongoClient.getDatabase(dbName);
							return mongoDb.getCollection(collectionName);
						}
					}
				}
			}
		} catch (Exception e) {
			ErrorLogEventHelper.logErrorEvent("HealthPlanDesignDataAPIHelper",
					e.getMessage(), "", e, ErrorLogEvent.ERROR_SEVERITY);
		}
		return null;
	}
	
		
	/**
	 * Map a single MongoDB networkArray Document to a Network model.
	 */
	private static Network mapNetwork(Document networkDoc) {
		Network network = new Network();

		network.setNetworkType(networkDoc.getString("networkType"));
		network.setCoinsurancePercent(networkDoc.getInteger("coinsurancePercent"));
		network.setCopayAmount(getDoubleValue(networkDoc, "copayAmount"));
		network.setIndividualAnnualDeductibleAmount(getDoubleValue(networkDoc, "individualAnnualDeductibleAmount"));
		network.setSingleAnnualDeductibleAmount(getDoubleValue(networkDoc, "singleAnnualDeductibleAmount"));
		network.setFamilyAnnualDeductibleAmount(getDoubleValue(networkDoc, "familyAnnualDeductibleAmount"));
		network.setIndividualOutOfPocketMaxAmount(getDoubleValue(networkDoc, "individualOutOfPocketMaxAmount"));
		network.setSingleOutOfPocketMaxAmount(getDoubleValue(networkDoc, "singleOutOfPocketMaxAmount"));
		network.setFamilyOutOfPocketMaxAmount(getDoubleValue(networkDoc, "familyOutOfPocketMaxAmount"));
		network.setIndividualAnnualLimit(getDoubleValue(networkDoc, "individualAnnualLimit"));
		network.setfamilyAnnualLimit(getDoubleValue(networkDoc, "familyAnnualLimit"));
		network.setLifeTimeLimit(getDoubleValue(networkDoc, "lifeTimeLimit"));
		network.setSubscriberWellnessBenefit(getDoubleValue(networkDoc, "subscriberWellnessBenefit"));
		network.setSpouseWellnessBenefit(getDoubleValue(networkDoc, "spouseWellnessBenefit"));
		network.setChildWellnessBenefit(getDoubleValue(networkDoc, "childWellnessBenefit"));
		network.setWellnessChildLimit(getDoubleValue(networkDoc, "wellnessChildLimit"));
		network.setHasPreventiveCare(networkDoc.getBoolean("hasPreventiveCare"));
		network.setIsCopayDeductible(networkDoc.getBoolean("isCopayDeductible"));
		network.setOnlyCoversEnumeratedServices(networkDoc.getBoolean("onlyCoversEnumeratedServices"));
		network.setPayOutStartingOn(networkDoc.getLong("payOutStartingOn"));

		List<Document> serviceDocs = networkDoc.getList("serviceArray", Document.class);
		if (serviceDocs != null) {
			network.setServices(mapServiceArray(serviceDocs));
		}

		return network;
	}
	
	/**
	 * Helper method to safely get Double value from MongoDB document (handles both Integer and Double)
	 */
	private static Double getDoubleValue(Document doc, String key) {
		Object value = doc.get(key);
		if (value == null) {
			return null;
		}
		if (value instanceof Integer) {
			return ((Integer) value).doubleValue();
		}
		if (value instanceof Double) {
			return (Double) value;
		}
		return null;
	}
	
	/**
	 * Map MongoDB Document list to ServiceArray model list
	 */
	private static List<Service> mapServiceArray(List<Document> serviceDocs) {
		List<Service> serviceList = new ArrayList<>();
		
		if (serviceDocs == null) {
			return serviceList;
		}
		
		for (Document serviceDoc : serviceDocs) {
			Service service = new Service();
			
			service.setServiceType(serviceDoc.getString("serviceType"));
			service.setDataElementId(serviceDoc.getString("dataElementId"));
			service.setDataElementText(serviceDoc.getString("dataElementText"));
			
			// Map serviceAttributes
			List<Document> attributeDocs = serviceDoc.getList("serviceAttributes", Document.class);
			if (attributeDocs != null) {
				List<ServiceAttribute> attributeList = mapServiceAttributes(attributeDocs);
				service.setServiceAttributes(attributeList);
			}
			
			serviceList.add(service);
		}
		
		return serviceList;
	}
	/**
	 * Build the HPCC MongoDB reference ID dynamically from the session token.
	 * Mirrors the pattern used in GetHealthManagementPlanChoiceData.
	 */
	private static String buildHpccRefId(ServiceHelperContext aContext) {
		try {
			HttpServletRequest httpServletRequest = (HttpServletRequest) aContext.get("httpServletRequest");
			String personSessionToken = httpServletRequest.getHeader("alightPersonSessionToken");
			String strAlightRequestHeader = httpServletRequest.getHeader("alightRequestHeader");

			PersonSessionToken aToken = PersonSessionToken.parse(personSessionToken);
			RequestHeader alightRequestHeader = RequestHeader.parse(strAlightRequestHeader);

			BusinessInstanceObject businessObj = SessionTokenParserUtil.getBusinessDomainObject(
					personSessionToken, strAlightRequestHeader, "HM");

			IdMapping entry = getIdMappingForInternalIdAndClientId(
					aToken, businessObj.getPlatformInternalId(),
					businessObj.getClientId(), businessObj.getSystemInstanceId());

			String sourceSystem = "TBA_4X";
			String sourceSchema = entry.getSourceSchemaName();
			if (sourceSchema != null && sourceSchema.length() > 6
					&& String.valueOf(sourceSchema.charAt(6)).equalsIgnoreCase("T")) {
				sourceSystem = "TBA_3X";
			}

			return "sourceSystem=%s;sourceSchemaName=%s;normalizedClientId=%s;type=hpcc"
					.formatted(sourceSystem, entry.getSourceSchemaName(), entry.getNormalizedClientId());
		} catch (Exception e) {
			ErrorLogEventHelper.logErrorEvent("HealthPlanDesignDataAPIHelper",
					"Failed to build HPCC refId: " + e.getMessage(), "", e, ErrorLogEvent.ERROR_SEVERITY);
			return null;
		}
	}

	/**
	 * Fetch the HPCC MongoDB document for the given refId.
	 * Falls back to normalizedClientId=* if no document is found (EM client logic).
	 */
	private static Optional<Document> fetchHpccDoc(MongoCollection<Document> mongoCollection, String refId) {
		if (refId == null) return Optional.empty();
		try {
			List<Document> pipeline = Arrays.asList(
					new Document("$match", new Document(HM_PLANCHOICE_REFERENCEID, refId)));

			Document doc = mongoCollection.aggregate(pipeline).first();
			if (doc != null) {
				InfoTypeLogEventHelper.logInfoEvent("HealthPlanDesignDataAPIHelper",
						"Fetched HPCC doc: " + refId);
				return Optional.of(doc);
			}

			// Fallback: wildcard normalizedClientId (EM client logic)
			String fallbackRefId = refId.replaceAll("normalizedClientId=[^;]+", "normalizedClientId=*");
			List<Document> fallbackPipeline = Arrays.asList(
					new Document("$match", new Document(HM_PLANCHOICE_REFERENCEID, fallbackRefId)));

			Document fallbackDoc = mongoCollection.aggregate(fallbackPipeline).first();
			if (fallbackDoc != null) {
				InfoTypeLogEventHelper.logInfoEvent("HealthPlanDesignDataAPIHelper",
						"Fetched HPCC doc (fallback): " + fallbackRefId);
				return Optional.of(fallbackDoc);
			}
		} catch (Exception e) {
			ErrorLogEventHelper.logErrorEvent("HealthPlanDesignDataAPIHelper",
					e.getMessage(), "", e, ErrorLogEvent.ERROR_SEVERITY);
		}
		return Optional.empty();
	}
	
	/**
	 * Map MongoDB Document list to ServiceAttribute model list
	 */
	private static List<ServiceAttribute> mapServiceAttributes(List<Document> attributeDocs) {
		List<ServiceAttribute> attributeList = new ArrayList<>();
		
		if (attributeDocs == null) {
			return attributeList;
		}
		
		for (Document attrDoc : attributeDocs) {
			ServiceAttribute attribute = new ServiceAttribute();
			
			attribute.setAttributeName(attrDoc.getString("attributeName"));
			attribute.setAttributeValue(attrDoc.get("attributeValue"));
			attribute.setAttributeType(attrDoc.getString("attributeType"));
			
			attributeList.add(attribute);
		}
		
		return attributeList;
	}

	/**
	 * Locate the networkArray Document inside pddProvisionsData that matches
	 * the given effectiveBeginDate (from TBA) and compositePlanDesignId.
	 * Navigates: pddProvisionsData → pddPlanDesigns[] (matched by effectiveBeginDate) → optionArray[] → networkArray.
	 * Returns empty Optional if not found.
	 */
	private static Optional<Document> extractPddNetworkDoc(Document mongoDocument, String compositePlanDesignId, LocalDate effectiveBeginDate) {
		Document pddProvisionsData = mongoDocument.get("pddProvisionsData", Document.class);
		if (pddProvisionsData == null) return Optional.empty();
		List<Document> pddPlanDesigns = pddProvisionsData.getList("pddPlanDesigns", Document.class);
		if (pddPlanDesigns == null) return Optional.empty();
		// TBA date null → cannot match any range
		if (effectiveBeginDate == null) return Optional.empty();
		for (Document planDesign : pddPlanDesigns) {
			try {
				String mongoBeginStr = planDesign.getString("effectiveBeginDate");
				String mongoEndStr = planDesign.getString("effectiveEndDate");
				if (mongoBeginStr == null || mongoEndStr == null) continue;
				LocalDate mongoBeginDate = LocalDate.parse(mongoBeginStr);
				LocalDate mongoEndDate = LocalDate.parse(mongoEndStr);
				// Check TBA effectiveBeginDate falls within this entry's range
				if (effectiveBeginDate.isBefore(mongoBeginDate) || effectiveBeginDate.isAfter(mongoEndDate)) {
					continue;
				}
			} catch (Exception e) {
				continue;
			}
			List<Document> optionArray = planDesign.getList("optionArray", Document.class);
			if (optionArray == null) continue;
			for (Document optionDoc : optionArray) {
				if (compositePlanDesignId.equals(optionDoc.getString("compositePlanDesignId"))) {
					return Optional.ofNullable(optionDoc.get("networkArray", Document.class));
				}
			}
		}
		return Optional.empty();
	}

	/**
	 * Returns true if the plan type has network data in the MongoDB document.
	 */
	private static boolean isNetworkEligiblePlanType(String productType) {
		return "medical_plan".equalsIgnoreCase(productType)
				|| "dental_plan".equalsIgnoreCase(productType)
				|| "vision_plan".equalsIgnoreCase(productType);
	}

	private static IdMapping getIdMappingForInternalIdAndClientId(PersonSessionToken aToken, String aInternalId,
			String aClientId, String aSystemInstanceId) {
		if (aToken.getIdMapping() != null) {
			for (IdMapping tempEntry : aToken.getIdMapping()) {
				String entrySystemInstanceId = StringUtils.defaultString(tempEntry.getSystemInstanceId());
				if (tempEntry.getPlatformInternalId().equals(aInternalId)
						&& tempEntry.getClientId().equalsIgnoreCase(aClientId)
						&& tempEntry.getPlatformType().contains("TBA")
						&& entrySystemInstanceId.equals(StringUtils.defaultString(aSystemInstanceId))) {
					return tempEntry;
				}
			}
		}
		return null;
	}

}