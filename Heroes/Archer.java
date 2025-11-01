package Heroes;
import Strategies.*;

public class Archer extends Hero {
    private AttackStrategy closeAttack;
    private AttackStrategy distanceAttack;
    private AttackStrategy magicAttack;

    public Archer(String heroName) {
        super(heroName,new DistanceAttack(25));

        this.closeAttack = new CloseAttack(15);
        this.distanceAttack = new DistanceAttack(25);
        this.magicAttack = new MagicAttack(20);

        this.strategy = distanceAttack;
    }

    @Override
    public void enemyResponse(Hero player) {
        notifyObservers(heroName +" counters you with kunais for 10 XP");
        player.takeDamage(10);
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
