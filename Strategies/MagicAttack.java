package Strategies;

public class MagicAttack implements AttackStrategy {
    public int damage;

    public MagicAttack(int damage) {
        this.damage = damage;
    }

    public int attack(String heroName){
        System.out.println(heroName + " strikes by magic for " + damage + " damage" );
        return damage;
    }
}