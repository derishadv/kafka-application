package com.dvd.kafka.producer;

import com.dvd.kafka.dto.CricketScoreDTO;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class CricketScoreProducer {
    // Spring Boots's autoconfiguration will create this template been from reading the application properties
    private final KafkaTemplate<String, CricketScoreDTO> kafkaTemplate;

    public CricketScoreProducer(KafkaTemplate<String, CricketScoreDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(CricketScoreDTO cricketScore) {
        kafkaTemplate.send("cricket-score-events", cricketScore);
    }
}
