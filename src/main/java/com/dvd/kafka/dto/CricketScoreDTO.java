package com.dvd.kafka.dto;


public class CricketScoreDTO {
    private String teamA;
    private String teamB;
    private int over;
    private int balls;
    private int remainingBalls;
    private int wicket;
    private int run;
    private int totalRunsA;
    private int totalRunsB;
    private boolean isSixer;
    private boolean isBoundary;
    private boolean isChasing;
    private int runToWin;
    private String winner;
    private String winMetric;
    private String batting;
    private int target;

    public CricketScoreDTO() {}

    public CricketScoreDTO(String teamA, String teamB) {
        this.teamA = teamA;
        this.teamB = teamB;
    }

    public String getWinMetric() {
        return winMetric;
    }

    public void setWinMetric(String winMetric) {
        this.winMetric = winMetric;
    }


    public int getTarget() {
        return target;
    }

    public void setTarget(int target) {
        this.target = target;
    }

    public int getTotalRunsA() {
        return totalRunsA;
    }

    public void setTotalRunsA(int totalRunsA) {
        this.totalRunsA = totalRunsA;
    }

    public int getTotalRunsB() {
        return totalRunsB;
    }

    public void setTotalRunsB(int totalRunsB) {
        this.totalRunsB = totalRunsB;
    }

    private String bowling;

    public int getOver() {
        return over;
    }

    public void setOver(int over) {
        this.over = over;
    }

    public int getBalls() {
        return balls;
    }

    public void setBalls(int balls) {
        this.balls = balls;
    }

    public int getRemainingBalls() {
        return remainingBalls;
    }

    public void setRemainingBalls(int remainingBalls) {
        this.remainingBalls = remainingBalls;
    }

    public int getWicket() {
        return wicket;
    }

    public void setWicket(int wicket) {
        this.wicket = wicket;
    }

    public int getRun() {
        return run;
    }

    public void setRun(int run) {
        this.run = run;
    }

    public boolean isSixer() {
        return isSixer;
    }

    public void setSixer(boolean isSixer) {
        this.isSixer = isSixer;
    }

    public boolean getBoundary() {
        return isBoundary;
    }

    public void setBoundary(boolean boundary) {
        this.isBoundary = boundary;
    }

    public boolean isChasing() {
        return isChasing;
    }

    public void setChasing(boolean chasing) {
        isChasing = chasing;
    }

    public int getRunToWin() {
        return runToWin;
    }

    public void setRunToWin(int runToWin) {
        this.runToWin = runToWin;
    }

    public String getWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }

    public String getBatting() {
        return batting;
    }

    public String getBowling() {
        return bowling;
    }

    public void setBatting(String batting) {
        this.batting = batting;
    }

    public void setBowling(String bowling) {
        this.bowling = bowling;
    }

    public String getTeamA() {
        return teamA;
    }

    public String getTeamB() {
        return teamB;
    }

    @Override
    public String toString() {
        return "CricketScoreDTO{" +
                "isChasing=" + isChasing +
                ", target=" + target +
                ", winner='" + winner + '\'' +
                ", totalRunsB=" + totalRunsB +
                ", totalRunsA=" + totalRunsA +
                ", remainingBalls=" + remainingBalls +
                ", balls=" + balls +
                ", over=" + over +
                '}';
    }
}