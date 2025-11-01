import Heroes.*;
import Factory.*;
import Observers.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BattleLogger logger = BattleLogger.getInstance();
        GameAnnouncer announcer = new GameAnnouncer();

        Menu menu = new Menu(scanner, logger, announcer);
        menu.chooseMode();
    }
}
