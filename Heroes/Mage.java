package Heroes;
import Strategies.*;

public class Mage extends Hero {
    private AttackStrategy closeAttack;
    private AttackStrategy distanceAttack;
    private AttackStrategy magicAttack;

    public Mage(String heroName) {
        super(heroName,new MagicAttack(30));

        this.closeAttack = new CloseAttack(10);
        this.distanceAttack = new DistanceAttack(15);
        this.magicAttack = new MagicAttack(30);

    }
    public void enemyResponse(Hero player) {
        notifyObservers(heroName +" counters you with enchantment thorns for 15 XP" );
        player.takeDamage(15);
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
