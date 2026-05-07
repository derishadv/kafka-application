package com.dvd.kafka.controller;

import com.dvd.kafka.service.CricketScoreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/scores/cricket")
public class CricketScoreController {

    private final CricketScoreService cricketScoreService;

    public CricketScoreController(CricketScoreService cricketScoreService) {
        this.cricketScoreService = cricketScoreService;
    }

    @PostMapping
    public ResponseEntity<String> getCricketScore(@RequestParam ("team_a") String teamA, @RequestParam("team_b") String teamB) {
        cricketScoreService.generateSampleScore(teamA, teamB);
        return ResponseEntity.ok("Streaming of Scores Started Successfully!!");

    }

}
