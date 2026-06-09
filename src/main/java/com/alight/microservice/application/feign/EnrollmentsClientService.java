package com.alight.microservice.application.feign;

import org.springframework.cloud.openfeign.FeignClient;

import com.alight.cloud.feign.config.UpointFeignProxyConfiguration;

@FeignClient(value = "enrollment-p-tba" ,configuration=UpointFeignProxyConfiguration.class)
public interface EnrollmentsClientService extends EnrollmentsClient{

}
