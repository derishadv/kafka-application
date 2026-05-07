package com.dvd.kafka.service;

import com.dvd.kafka.dto.CricketScoreDTO;
import com.dvd.kafka.producer.CricketScoreProducer;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class CricketScoreService {
    private final Random random = new Random();
    private final CricketScoreProducer cricketScoreProducer;

    public CricketScoreService(CricketScoreProducer cricketScoreProducer) {
        this.cricketScoreProducer = cricketScoreProducer;
    }

    public void generateSampleScore(String teamA, String teamB) {
        new Thread(()-> {
            try {
                simulateMatch(teamA, teamB);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }).start();
    }

    private void simulateMatch(String teamA, String teamB) throws InterruptedException {

        // Let the boolean be the toss here. Head and tail :D
        boolean toss = random.nextBoolean();

        // Since it is a demo :P lets do all this random stuff to simulate and get the batting and bowling team decided based on the toss
        String batting = toss? teamA : teamB;
        String bowling = toss? teamB : teamA;

        // Create the cricket score DTO
        CricketScoreDTO cricketScore = new CricketScoreDTO(teamA, teamB);

        // Will be set to true in the second innings
        cricketScore.setChasing(false);

        int innings = 1;

        while (innings <= 2) {
            int over = 1;
            int noOfBalls = 1;
            int wickets = 0;
            int totalRun = 0;
            boolean allOut = false;
            cricketScore.setBatting(batting);
            cricketScore.setBowling(bowling);
            while (over <= 20 && !allOut && null == cricketScore.getWinner()) {
                cricketScore.setOver(over);
                while (noOfBalls <= 6) {
                    cricketScore.setBalls(noOfBalls);
                    boolean isWicket = random.nextInt(100)<5; // ~5 % chances of wicket
                    int run;

                    if (isWicket) {
                        wickets++;
                        cricketScore.setWicket(wickets);
                        cricketScore.setRun(0);
                        if(wickets>=10) {
                            allOut = true;
                            publish(cricketScore);
                            break;
                        }
                    } else {
                        run = random.nextInt(0,7);
                        cricketScore.setBoundary(run == 4);
                        cricketScore.setSixer(run == 6);
                        cricketScore.setRun(run);
                        totalRun+=run;

                        if(batting.equals(teamA)){
                            cricketScore.setTotalRunsA(totalRun);
                        } else {
                            cricketScore.setTotalRunsB(totalRun);
                        }

                        if(cricketScore.isChasing()) {
                            int runToWin = cricketScore.getTarget()-totalRun;
                            cricketScore.setRunToWin(runToWin);
                            if(runToWin<=0){
                                cricketScore.setWinner(batting);
                                cricketScore.setWinMetric("Won by "+(10-wickets)+" wickets");
                                break;
                            }
                        }

                        // check if this is the last ball (over 20, ball 6) — overs exhausted
                        if (innings == 2 && over == 20 && noOfBalls == 6 && cricketScore.getWinner() == null) {
                            if (cricketScore.getRunToWin() > 1) {
                                cricketScore.setWinner(bowling);
                                cricketScore.setWinMetric("Won by " + (cricketScore.getRunToWin() - 1) + " runs");
                            } else if (cricketScore.getRunToWin() == 1) {
                                cricketScore.setWinner("");
                                cricketScore.setWinMetric("Match Tied");
                            }
                        }

                        // Guess I don't have the patience to wait longer than this for each ball ;P.
                        Thread.sleep(500);
                        publish(cricketScore);
                    }
                    noOfBalls++;


                }
                // Reset the no of balls to 6 after each over
                noOfBalls = 1;
                over++;

            }
            // Innings 2 starts here
            innings ++;
            if(innings==2) {
                cricketScore.setChasing(true);
                batting = toss? teamB : teamA;
                bowling = toss? teamA : teamB;
                cricketScore.setTarget(totalRun+1);
                cricketScore.setRunToWin(totalRun+1);
            } else break;
        }
    }

    private void publish(CricketScoreDTO cricketScore){
        cricketScoreProducer.publish(cricketScore);
    }


}
