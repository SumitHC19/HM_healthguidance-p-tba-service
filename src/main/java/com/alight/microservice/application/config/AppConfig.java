package com.alight.microservice.application.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.alight.asg.util.ConfigurationContext;
import com.alight.asg.util.ConfigurationContextConstants;

@Configuration
@ComponentScan(basePackages = {
		"com.alight.upoint",
		"com.alight.asg",
		"com.alight.prvd"
})
public class AppConfig {
	
	/*@Autowired
	private ConfigDatabaseCoreProperties configDbProperties;*/
	
	@Value("true")
	private Boolean allowTestCfg;
		
	public Boolean isAllowTestCfg() {
		return allowTestCfg;
	}

	public void setAllowTestCfg(Boolean allowTestCfg) {
		this.allowTestCfg = allowTestCfg;
	}
	
	@PostConstruct
	private void init() {
		ConfigurationContext.getInstance().setProperty(ConfigurationContextConstants.ALLOW_TEST_CFG, allowTestCfg);
		
		// ConfigurationContext.getInstance().setProperty(ConfigurationContextConstants.LOAD_CFG_DIRECT, loadConfigDirect);
	
		/*if (configDbProperties.getUseDirectConnect()) {
			// Do local config here
		}*/
		
	}
	

}
