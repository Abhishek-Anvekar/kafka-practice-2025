package com.ganpati.email_service.kafka;

import com.ganpati.base_domain.dto.OrderEvent;
import com.ganpati.email_service.config.AppConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderConsumer.class);

    @KafkaListener(topics = AppConstants.TOPIC, groupId = AppConstants.GROUP_ID)
    public void consume(OrderEvent orderEvent){
        LOGGER.info("Order Event received -> {}",orderEvent.toString());
    }
}
