package com.dvd.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * This is needed only to create a new topic. To use an existing topic this is not required.
 * Changing the TopicBuilder.name() creates a new topic and the data.
 */
@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic createCricketScoreTopic(){
        return TopicBuilder.name("cricket-score-events")
                .partitions(1)
                .replicas(3)
                .build();
    }

}
