package model;

public class StatsModel {
    private int runs;
    private int balls;
    private double strikeRate;
    private double runRate;

    public int getRuns() {
        return runs;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public int getBalls() {
        return balls;
    }

    public void setBalls(int balls) {
        this.balls = balls;
    }

    public double getStrikeRate() {
        return strikeRate;
    }

    public void calculateStrikeRate() {
        this.strikeRate = (runs * 100.0) / balls;
    }

    public double getRunRate() {
        return runRate;
    }

    public void calculateRunRate() {
        this.runRate = (runs * 6.0) / balls;
    }
}
