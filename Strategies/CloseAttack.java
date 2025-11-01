package Strategies;

public class CloseAttack  implements AttackStrategy{
    private int damage;

    public CloseAttack(int damage) {
        this.damage = damage;
    }

    public int attack(String heroName) {
        System.out.println("\n" + heroName + " strikes in close for " + damage + " damage" );
        return damage;
    }
}
