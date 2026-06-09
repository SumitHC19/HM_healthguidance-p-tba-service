## Person Health Guidance-P-TBA Service  
The API for Health Information. This service can be used to retrieve details about health information for plans and participant health information.

### OpenAPI Spec: https://alight.postman.co/workspace/Alight-Internal-APIs~7c897e42-972d-4a33-882b-cea4030827f4/specification/14379535-92ab-4323-80c8-d3ad1dca6f1f/file/29d76b7b-9ef9-4ddb-b556-26854d1b2939
### Support information:
| | |
|---|---|
| **Service Owner**| kip.hancock@alight.com |
| **Development Team** | DG-Alight-Global-Health_Echo_Microservice@alight.com |
| **JIRA Type** | [HMP4 Scrum Team 4 (Echo)](https://alightdevelopmentandit.atlassian.net/jira/software/c/projects/HMP4/boards/38) |
| **Support Contacts** | DG-Alight-Global-Health Echo Microservice <DG-Alight-Global-Health_Echo_Microservice@alight.com>|

### Service Dependencies:

 - consumerconfiguration-v2-service

### Provider Dependencies:

 - DB2 (zOS)
 
### New Relic Dashboard

 - Prod:https://one.newrelic.com/launcher/nr1-core.explorer?pane=eyJuZXJkbGV0SWQiOiJ0b3BvbG9neS5yZWxhdGlvbnNoaXAtbWFwIiwiZW50aXR5SWQiOiJOelV5TnpBeWZFRlFUWHhCVUZCTVNVTkJWRWxQVG53ek1EZ3pNelV3TkRjIiwiaXNEYXJrTW9kZUZlYXR1cmVGbGFnT24iOmZhbHNlLCJtYXBTdGF0ZSI6ImV5SmhaR1JwZEdsdmJtRnNSVzUwYVhScFpYTWlPbHRkTENKbHhBNTVVMlZoY21Ob1VYVmxjbmtpT2lJaUxDSmtaV1Z0Y0doaGMybDZaV1JEYjI3R1BITWlPbnQ5TENKb2FXUmtaVzdPUjNCeWFXMWhjbm5NRlgwPSJ9&sidebars[0]=eyJuZXJkbGV0SWQiOiJucjEtY29yZS5hY3Rpb25zIiwiZW50aXR5SWQiOiJOelV5TnpBeWZFRlFUWHhCVUZCTVNVTkJWRWxQVG53ek1EZ3pNelV3TkRjIiwic2VsZWN0ZWROZXJkbGV0Ijp7Im5lcmRsZXRJZCI6InRvcG9sb2d5LnJlbGF0aW9uc2hpcC1tYXAifX0=&platform[filters]=IihuYW1lIGxpa2UgJ2hlYWx0aGd1aWRhbmNlLXAtdGJhJyBvciBpZCA9ICdoZWFsdGhndWlkYW5jZS1wLXRiYScgb3IgZG9tYWluSWQgPSAnaGVhbHRoZ3VpZGFuY2UtcC10YmEnKSBhbmQgYHRhZ3MuYWNjb3VudGAgPSAnQUxJR0hUX1BST0QnIg==&platform[timeRange][duration]=1800000&platform[$isFallbackTimeRange]=true
 
## Configuration details

#### Configuration
healthguidance-p-tba.yml
*	Copy service yml file from [config-lower-life-cycles](https://bitbucket.alight.com/projects/ADA/repos/config-lower-life-cycles/browse/healthguidance-p-tba.yml?at=int)
*	Copy service yml file from [deploy-lower-life-cycles](https://bitbucket.alight.com/projects/ADA/repos/deploy-lower-life-cycles/browse/services/healthguidance-p-tba.yml?at=int)

#### Docker secrets

There are several secrets needed by the Person Health Incentives-P-TBA service:
  1) **asg.config.db.user** - RACF Id that will be used to connect to the configuration database.  For local development, this should be the colleague's RACF Id.
  2) **asg.config.db.password** - RACF password that will be used to connect to the configuration database.  For local development, this should be the colleague's RACF password.
  3) **tba.racf.id** - RACF Id that will be used to connect to TBA.  For local development, this should be the colleague's RACF Id.
  4) **tba.racf.password** - RACF password that will be used to connect to TBA.  For local development, this should be the colleague's RACF password.

#### Docker config

There is no specific Docker config required for this service.


## Endpoints supported

#### See OpenAPI Spec: <https://app.swaggerhub.com/apis/AlightSolutions1/HealthGuidance/>
