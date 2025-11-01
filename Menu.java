import Heroes.*;
import Factory.*;
import java.util.Scanner;
import Observers.*;
import Heroes.*;

public class Menu {
    private final Scanner scanner;
    private final BattleLogger logger;
    private final GameAnnouncer announcer;

    public Menu(Scanner scanner,BattleLogger logger, GameAnnouncer announcer) {
        this.scanner = scanner;
        this.logger = logger;
        this.announcer = announcer;
    }


    public void chooseMode() {
        System.out.println("\nWelcome to Hero Battle Game\n");
        System.out.println("Please choose one of the following modes:");
        System.out.println("1. Hero Battle 1v1");
        System.out.println("2. Boss vs 3 mode");
        System.out.println("\nYour choice: ");
        int choice = scanner.nextInt();
        BattleLogger logger = BattleLogger.getInstance();
        GameAnnouncer announcer = new GameAnnouncer();
        if (choice == 1) {
            System.out.println("Hero Battle 1v1 selected");
            Hero player = selectHero("Select your hero:");
            Hero enemy = selectEnemy("Select your enemy:");
            player.addObserver(logger);
            player.addObserver(announcer);
            enemy.addObserver(logger);
            enemy.addObserver(announcer);
            System.out.println("Battle starts between " + player.getHeroName() + " and " + enemy.getHeroName() + "!");
            startBattle(player,enemy);
        }
        else if (choice == 2) {
            System.out.println("Boss mode selected");
            Hero hero1 = HeroFactory.createHero("warrior", "Thor");
            Hero hero2 = HeroFactory.createHero("archer", "Legolas");
            Hero hero3 = HeroFactory.createHero("mage", "Gandalf");
            Hero Boss = HeroFactory.createHero("warrior", "Titan");
            hero1.addObserver(logger);
            hero2.addObserver(logger);
            hero3.addObserver(logger);
            Boss.addObserver(logger);
            hero1.addObserver(announcer);
            hero2.addObserver(announcer);
            hero3.addObserver(announcer);
            Boss.addObserver(announcer);
            bossMode(hero1,hero2,hero3,Boss);
        }
    }

    public void bossMode(Hero hero1, Hero hero2, Hero hero3, Hero boss) {
        boolean running = true;

        int counter = 0;
        System.out.println("Hero: " + hero1.getHeroName() + " | HP = " + hero1.getHP());
        System.out.println("Hero: " + hero2.getHeroName() + " | HP = " + hero2.getHP());
        System.out.println("Hero: " + hero3.getHeroName() + " | HP = " + hero3.getHP());
        System.out.println("Enemy: " + boss.getBossName() + " | HP = " + boss.getBossHP());
        System.out.println("\n");

        while (running) {

            showBossMenu(hero1,hero2,hero3,boss);
            int choice = scanner.nextInt();
            if (choice == 1) {
                hero1.bossAttack(boss);
                counter++;
                if (boss.getBossHP() <= 0) {
                    System.out.println("Boss has been defeated!");
                    System.out.println(

                            "██╗   ██╗   ██╗   ██████╗ ████████╗ ██████╗   ██████╗   ██╗   ██╗\n" +
                                    "██║   ██║   ██╝   ██╔════╝ ╚══██╔══╝██╔═══██╗ ██╔══██╗  ╚██╗ ██╔╝\n" +
                                    "██║   ██║   ██║   ██║         ██║   ██║   ██║ ██████╔╝   ╚████╔╝ \n" +
                                    "╚██╗ ██╔╝   ██║   ██║         ██║   ██║   ██║ ██║  ██║    ╚██╔╝  \n" +
                                    " ╚████╔╝    ██║   ╚██████╗    ██║   ╚██████╔╝ ██║  ██║     ██║ \n" +
                                    "  ╚═══╝     ╚═╝    ╚═════╝    ╚═╝    ╚═════╝   ╚═╝╚═══╝    ╚═╝   \n"
                    );
                    running = false;

                }
                hero2.bossAttack(boss);
                counter++;
                if (boss.getBossHP() <= 0) {
                    System.out.println("Boss has been defeated!");
                    System.out.println(

                            "██╗   ██╗   ██╗   ██████╗ ████████╗ ██████╗   ██████╗   ██╗   ██╗\n" +
                                    "██║   ██║   ██╝   ██╔════╝ ╚══██╔══╝██╔═══██╗ ██╔══██╗  ╚██╗ ██╔╝\n" +
                                    "██║   ██║   ██║   ██║         ██║   ██║   ██║ ██████╔╝   ╚████╔╝ \n" +
                                    "╚██╗ ██╔╝   ██║   ██║         ██║   ██║   ██║ ██║  ██║    ╚██╔╝  \n" +
                                    " ╚████╔╝    ██║   ╚██████╗    ██║   ╚██████╔╝ ██║  ██║     ██║ \n" +
                                    "  ╚═══╝     ╚═╝    ╚═════╝    ╚═╝    ╚═════╝   ╚═╝╚═══╝    ╚═╝   \n"
                    );
                    running = false;

                }

                hero3.bossAttack(boss);
                counter++;
                if (boss.getBossHP() <= 0) {
                    System.out.println("Boss has been defeated!");
                    System.out.println(

                            "██╗   ██╗   ██╗   ██████╗ ████████╗ ██████╗   ██████╗   ██╗   ██╗\n" +
                                    "██║   ██║   ██╝   ██╔════╝ ╚══██╔══╝██╔═══██╗ ██╔══██╗  ╚██╗ ██╔╝\n" +
                                    "██║   ██║   ██║   ██║         ██║   ██║   ██║ ██████╔╝   ╚████╔╝ \n" +
                                    "╚██╗ ██╔╝   ██║   ██║         ██║   ██║   ██║ ██║  ██║    ╚██╔╝  \n" +
                                    " ╚████╔╝    ██║   ╚██████╗    ██║   ╚██████╔╝ ██║  ██║     ██║ \n" +
                                    "  ╚═══╝     ╚═╝    ╚═════╝    ╚═╝    ╚═════╝   ╚═╝╚═══╝    ╚═╝   \n"
                    );
                    running = false;

                }
                System.out.println(boss.getBossName() + " now has " + boss.getBossHP() + " HP left!\n");

                if(counter==6 && boss.getBossHP()>0){
                    System.out.println("BOSS STRIKES BACK, TAKE COVER!!!\n");
                    hero1.takeDamage(15);
                    hero2.takeDamage(15);
                    hero3.takeDamage(15);
                    System.out.println("Hero: " + hero1.getHeroName() + " | HP = " + hero1.getHP());
                    System.out.println("Hero: " + hero2.getHeroName() + " | HP = " + hero2.getHP());
                    System.out.println("Hero: " + hero3.getHeroName() + " | HP = " + hero3.getHP());
                    System.out.println("\n");
                    counter=0;
                }

            }
            else if (choice == 2) {
                System.out.println(hero1.getHeroName() + " HP: " + hero1.getHP());
                System.out.println(hero2.getHeroName() + " HP: " + hero2.getHP());
                System.out.println(hero3.getHeroName() + " HP: " + hero3.getHP());
                System.out.println("\n" +boss.getBossName() + " HP: " + boss.getBossHP());
            }
            else if (choice == 3) {
                running = false;
                System.out.println("Exiting the battle...");
                break;
            }
            else{
                System.out.println("Invalid choice! Try again.");
            }

        }

        System.out.println("\nGame Over!");
    }


    public void startBattle(Hero player, Hero enemy) {
        boolean running = true;

        while (running) {
            showMainMenu(player, enemy);
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    player.attack(enemy);
                    if (enemy.getHP() <= 0) {
                        System.out.println(enemy.getHeroName() + " has been defeated!");
                        System.out.println(player.getHeroName() + " ");
                        running = false;
                    } else if (player.getHP() <= 0) {
                        System.out.println(player.getHeroName() + " has been defeated!");
                        running = false;
                    }
                    break;

                case 2:
                    changeAttackMenu(player);
                    break;

                case 3:
                    System.out.println("\n" + player.getHeroName() + " HP: " + player.getHP());
                    System.out.println(enemy.getHeroName() + " HP: " + enemy.getHP());
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting the battle...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        System.out.println("\nGame Over!");
    }


    public Hero selectHero(String message) {
        System.out.println("\n" + message);
        System.out.println("1. Warrior");
        System.out.println("2. Archer");
        System.out.println("3. Mage");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter hero name: ");
        String name = scanner.next();

        switch (choice) {
            case 1:
                return HeroFactory.createHero("warrior", name);
            case 2:
                return HeroFactory.createHero("archer", name);
            case 3:
                return HeroFactory.createHero("mage", name);
            default:
                System.out.println("Invalid choice, defaulting to Warrior.");
                return HeroFactory.createHero("warrior", "DefaultHero");
        }
    }
    public Hero selectEnemy(String message) {
        System.out.println("\n" + message);
        System.out.println("1. Warrior");
        System.out.println("2. Archer");
        System.out.println("3. Mage");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                return HeroFactory.createHero("warrior", "Thor");
            case 2:
                return HeroFactory.createHero("archer", "Legolas");
            case 3:
                return HeroFactory.createHero("mage", "Harry");
            default:
                System.out.println("Invalid choice, defaulting to Warrior.");
                return HeroFactory.createHero("warrior", "DefaultHero");
        }
    }

    public void showMainMenu(Hero player, Hero enemy) {
        System.out.println("Hero: " + player.getHeroName() + " | HP = " + player.getHP());
        System.out.println("Enemy: " + enemy.getHeroName() + " | HP = " + enemy.getHP());
        System.out.println("\n");
        System.out.println("1. Attack");
        System.out.println("2. Change Attack Type");
        System.out.println("3. Show HP Status");
        System.out.println("4. Exit");
        System.out.print("Choose an action: ");
    }

    public void showBossMenu(Hero hero1, Hero hero2, Hero hero3, Hero boss) {
        System.out.println("1. Attack Boss");
        System.out.println("2. Show HP Status");
        System.out.println("3. Exit");
        System.out.print("Choose an action: ");

    }

    public void changeAttackMenu(Hero player) {
        System.out.println("\nChange Attack Type");
        System.out.println("1. Close Attack");
        System.out.println("2. Distance Attack");
        System.out.println("3. Magic Attack");
        System.out.print("Choose new attack: ");

        int choice = scanner.nextInt();

        if (player instanceof Warrior w) {
            if (choice == 1) w.useClose();
            else if (choice == 2) w.useDistance();
            else if (choice == 3) w.useMagic();
        } else if (player instanceof Archer a) {
            if (choice == 1) a.useClose();
            else if (choice == 2) a.useDistance();
            else if (choice == 3) a.useMagic();
        } else if (player instanceof Mage m) {
            if (choice == 1) m.useClose();
            else if (choice == 2) m.useDistance();
            else if (choice == 3) m.useMagic();
        }
    }
}
