package com.enduser.enduser.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

import com.enduser.enduser.ApplicationConstant.ApplicationConstant;

@Configuration
public class KafkaConfig {

	@KafkaListener(topics = ApplicationConstant.TOPIC_NAME_VALUE, groupId = ApplicationConstant.GORUP_ID)
	public void updateLocation(String value) {
		System.out.println(value);
	}
}
