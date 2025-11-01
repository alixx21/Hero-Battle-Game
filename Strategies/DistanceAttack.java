package Strategies;

public class DistanceAttack implements AttackStrategy {
    public int damage;

    public DistanceAttack(int damage) {
        this.damage = damage;
    }

    public int attack(String heroName){
        System.out.println(heroName + " strikes in distance for " + damage + " damage" );
        return damage;
    }
}
