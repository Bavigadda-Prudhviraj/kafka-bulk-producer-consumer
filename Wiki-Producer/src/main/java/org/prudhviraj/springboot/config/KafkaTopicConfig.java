package org.prudhviraj.springboot.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.stereotype.Service;

@Service
public class KafkaTopicConfig {
    @Bean
    public NewTopic topicName() {
        return TopicBuilder.name("wikimedia_recentChange")
                .partitions(1)
                .replicas(1)
                .build();
    }
}
