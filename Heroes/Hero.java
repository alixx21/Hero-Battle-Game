package Heroes;
import Strategies.*;
import Observers.*;
import java.util.ArrayList;
import java.util.List;

public abstract class Hero implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    protected String heroName;
    protected String bossName = "Titan";
    protected AttackStrategy strategy;
    protected int HP = 100;
    protected int BossHP = 300;

    protected Hero(String heroName, AttackStrategy strategy) {
        this.heroName = heroName;
        this.strategy = strategy;
    }

    public void attack(Hero enemy) {
        if (strategy != null) {
            int damage = strategy.attack(heroName);
            enemy.takeDamage(damage);

            notifyObservers(heroName + " attacks " + enemy.heroName + " with " + strategy.getClass().getSimpleName());
            notifyObservers(enemy.heroName + " now has " + enemy.HP + " HP left!");
            if (enemy.getHP() > 0) {
                enemy.enemyResponse(this);
            } else {
                notifyObservers(enemy.heroName + " has been defeated!");
            }
        } else {
            notifyObservers(heroName + " has no attack strategy! Please select one!");
        }
        notifyObservers(heroName + " dealt damage to " + enemy.heroName);


    }

    public void bossAttack(Hero boss){
        int damage = strategy.attack(heroName);
        boss.takeDamageBoss(damage);
        if (boss.getBossHP() <= 0) {
            notifyObservers("Boss " + boss.getBossName() + " has been defeated!");
        }
    }

    public void takeDamage(int damage) {
        HP -= damage;
        if (HP < 0) HP = 0;
    }

    public void takeDamageBoss(int damage) {
        BossHP -= damage;
        if (BossHP < 0) BossHP = 0;
        notifyObservers(bossName + " takes " + damage + " damage, remaining HP: " + BossHP);
    }
    public void enemyResponse(Hero player) {
    }

    public int getHP() {
        return HP;
    }
    public int getBossHP() {
        return BossHP;
    }

    public String getHeroName() {
        return heroName;
    }

    public String getBossName() {
        return bossName;
    }


    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}
