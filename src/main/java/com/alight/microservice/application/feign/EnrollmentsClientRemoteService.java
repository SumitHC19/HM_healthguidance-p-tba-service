package com.alight.microservice.application.feign;

import org.springframework.cloud.openfeign.FeignClient;

import com.alight.cloud.feign.config.UpointFeignProxyConfiguration;

@FeignClient(value = "enrollment-p-tba-remote", url = "${enrollment-p-tba.url:}", configuration = UpointFeignProxyConfiguration.class)
public interface EnrollmentsClientRemoteService extends EnrollmentsClient{

}
