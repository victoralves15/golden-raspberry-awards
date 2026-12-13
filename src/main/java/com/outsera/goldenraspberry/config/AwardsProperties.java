package com.outsera.goldenraspberry.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "awards")
public class AwardsProperties {

	private String csvLocation = "classpath:movielist.csv";

	public String getCsvLocation() {
		return csvLocation;
	}

	public void setCsvLocation(String csvLocation) {
		this.csvLocation = csvLocation;
	}

}
