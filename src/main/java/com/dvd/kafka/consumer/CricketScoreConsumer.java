package com.dvd.kafka.consumer;

import com.dvd.kafka.dto.CricketScoreDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class CricketScoreConsumer {

    private static final Logger logger = LoggerFactory.getLogger(CricketScoreConsumer.class);

    @KafkaListener(topics = "cricket-score-events", groupId = "cricket-score-group")
    public void consumeKafkaMessage(CricketScoreDTO cricketScore) {

        // Can very well include the isBoundary isSixers here. But nope. This is becoming bulky
        logger.info("*** SCORE *** : {} {} | {} - {} {} | {} {} | {} {} | {} ",
                cricketScore.getOver(),
                cricketScore.getBalls(),
                cricketScore.getBatting(),
                cricketScore.getRun(),
                cricketScore.getWicket(),
                cricketScore.getTeamA(),
                cricketScore.getTotalRunsA(),
                cricketScore.getTeamB(),
                cricketScore.getTotalRunsB(),
                cricketScore.getTarget());
        if( null != cricketScore.getWinMetric()) {
            logger.info("(\"*** MATCH RESULT *** Winner: {} | {} {} vs {} {} | {}",
                    cricketScore.getWinner(),
                    cricketScore.getTeamA(),
                    cricketScore.getTotalRunsA(),
                    cricketScore.getTeamB(),
                    cricketScore.getTotalRunsB(),
                    cricketScore.getWinMetric());
        }
    }
}
