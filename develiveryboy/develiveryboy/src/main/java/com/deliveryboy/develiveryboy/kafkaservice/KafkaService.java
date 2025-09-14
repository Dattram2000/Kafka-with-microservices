package com.deliveryboy.develiveryboy.kafkaservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.deliveryboy.develiveryboy.constant.ApplicationConstant;

@Service
public class KafkaService {

	@Autowired
	KafkaTemplate<String, String> kafkaTemplate;

	public boolean updateLocation(String location) {
		kafkaTemplate.send(ApplicationConstant.TOPIC_NAME_VALUE, location);
		return true;
	}
}
