package Heroes;
import Strategies.*;

public class Warrior extends Hero {
    private AttackStrategy closeAttack;
    private AttackStrategy distanceAttack;
    private AttackStrategy magicAttack;

    public Warrior(String heroName) {
        super(heroName,new CloseAttack(25));

        this.closeAttack = new CloseAttack(25);
        this.distanceAttack = new DistanceAttack(15);
        this.magicAttack = new MagicAttack(10);

        this.strategy = closeAttack;
    }

    public void enemyResponse(Hero player) {
        notifyObservers(heroName +" counters you with the Angels’ Blessing for 20 XP");
        player.takeDamage(20);
    }

    public void useClose() {
        this.strategy = closeAttack;
        notifyObservers(heroName + " switched to Close Attack strategy!");
    }

    public void useDistance() {
        this.strategy = distanceAttack;
        notifyObservers(heroName + " switched to Distance Attack strategy!");
    }

    public void useMagic() {
        this.strategy = magicAttack;
        notifyObservers(heroName + " switched to Magic Attack strategy!");
    }

}
