# Use microservice-base image as starting point
FROM dtr-tst.alight.com/cxcd-automation/service-boot-base:latest

MAINTAINER DevOps <devops@alight.com>
 
#Install Spring Boot Artifact
ARG ARTIFACT_VERSION=UPOINT-SNAPSHOT
COPY *-${ARTIFACT_VERSION}.jar /apps/service/app.jar
