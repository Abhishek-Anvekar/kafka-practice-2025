package com.ganpati.email_service.config;

import com.ganpati.base_domain.dto.OrderEvent;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConfig {

    @Bean
    public ConsumerFactory<String, OrderEvent> consumerFactory(){
        JsonDeserializer<OrderEvent> deserializer = new JsonDeserializer<>(OrderEvent.class);
        deserializer.addTrustedPackages("com.ganpati.base_domain.dto");

        Map<String,Object> cofigProps = new HashMap<>();

        cofigProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,AppConstants.HOST);
        cofigProps.put(ConsumerConfig.GROUP_ID_CONFIG,AppConstants.GROUP_ID);
        cofigProps.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,"earliest");
        cofigProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        cofigProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,deserializer.getClass());

        return new DefaultKafkaConsumerFactory<>(cofigProps,new StringDeserializer(),deserializer);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String,OrderEvent> kafkaListenerContainerFactory(){
        ConcurrentKafkaListenerContainerFactory<String,OrderEvent> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory());
        return factory;
    }
}
