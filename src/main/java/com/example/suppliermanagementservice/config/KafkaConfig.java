package com.example.suppliermanagementservice.config;

import com.example.suppliermanagementservice.kafka.event.SupplierEvent;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConfig {

    public static final String SUPPLIER_CREATED   = "supplier.created";
    public static final String SUPPLIER_UPDATED   = "supplier.updated";
    public static final String SUPPLIER_RETRIEVED = "supplier.retrieved";
    public static final String SUPPLIER_DELETED   = "supplier.deleted";

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Bean
    public ProducerFactory<String, SupplierEvent> supplierProducerFactory() {
        Map<String, Object> config = new HashMap<>();
        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        config.put(JsonSerializer.ADD_TYPE_INFO_HEADERS, false);
        return new DefaultKafkaProducerFactory<>(config);
    }

    @Bean
    public KafkaTemplate<String, SupplierEvent> kafkaTemplate() {
        return new KafkaTemplate<>(supplierProducerFactory());
    }

    @Bean
    public NewTopic supplierCreatedTopic() {
        return TopicBuilder.name(SUPPLIER_CREATED).partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic supplierUpdatedTopic() {
        return TopicBuilder.name(SUPPLIER_UPDATED).partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic supplierRetrievedTopic() {
        return TopicBuilder.name(SUPPLIER_RETRIEVED).partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic supplierDeletedTopic() {
        return TopicBuilder.name(SUPPLIER_DELETED).partitions(1).replicas(1).build();
    }
}
