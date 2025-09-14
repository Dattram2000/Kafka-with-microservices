package com.deliveryboy.develiveryboy.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import com.deliveryboy.develiveryboy.constant.ApplicationConstant;

@Configuration
public class kafkaConfig {
	@Bean
	public NewTopic topic() {
		return TopicBuilder.name(ApplicationConstant.TOPIC_NAME_VALUE)
//				.partitions(0)
//				.replicas(0)
				.build();
	}

}
