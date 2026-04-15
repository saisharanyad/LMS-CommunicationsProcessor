package com.lms.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Value(value = "${spring.kafka.bootstrap-servers}")
    private String boostrapServerAddress;

    @Value(value = "${kafka.log.retention.ms}")
    private String logRetentionMs;

    @Value(value = "${kafka.log.cleanup.policy}")
    private String logCleanupPolicy;

    @Value(value = "${kafka.replicas}")
    private int replicas;

   @Bean
    public NewTopic lmsBookStatus(){

        return TopicBuilder.name("EMAIL-WISHLIST-BOOK-STATUS").partitions(1).
                replicas(replicas).
                config(TopicConfig.RETENTION_MS_CONFIG,logRetentionMs).
                config(TopicConfig.CLEANUP_POLICY_CONFIG,logCleanupPolicy).
                build();
    }


   
}
