package oop;

public final class Player{
    private final String name;
    private final int age;
    private final Ranking ranking;

    public Player(String name, int age, Ranking ranking) {
        this.name = name;
        this.age = age;
        this.ranking = new Ranking(ranking.getBattingRank(),ranking.getBowlingRank());
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Ranking getRanking() {
        return new Ranking(ranking.getBattingRank(), ranking.getBattingRank());
    }
}

