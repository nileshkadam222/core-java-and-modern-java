package oop;

import java.util.Objects;

public class Ranking {
    private int battingRank;
    private int bowlingRank;

    public Ranking(int battingRank, int bowlingRank) {
        this.battingRank = battingRank;
        this.bowlingRank = bowlingRank;
    }

    public int getBattingRank() {
        return battingRank;
    }

    public void setBattingRank(int battingRank) {
        this.battingRank = battingRank;
    }

    public int getBowlingRank() {
        return bowlingRank;
    }

    public void setBowlingRank(int bowlingRank) {
        this.bowlingRank = bowlingRank;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ranking ranking = (Ranking) o;
        return battingRank == ranking.battingRank && bowlingRank == ranking.bowlingRank;
    }

    @Override
    public int hashCode() {
        return Objects.hash(battingRank, bowlingRank);
    }
}
