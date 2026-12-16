package oop;


public class ImmutableObject {
    static void main() {
        Player p = new Player("Nilesh", 20, new Ranking(1,2));
        p.getRanking().setBattingRank(4); // changing in the mutable object
        System.out.println(p.getRanking().getBattingRank());
        System.out.println(p.getName());


        Ranking r = new Ranking(1,2);
        Player p2 = new Player("Nilesh", 20, r);
        System.out.println("Orignal : " + p2.getRanking().getBattingRank());
        r.setBattingRank(6); // changing in the mutable object
        System.out.println("after change : " + p2.getRanking().getBattingRank());
    }
}
