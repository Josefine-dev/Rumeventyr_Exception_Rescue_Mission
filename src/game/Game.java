package game;

import game.exceptions.CriticalStatusException;
import game.models.Log;
import game.models.Ship;

import java.util.Random;
import java.util.Scanner;

public class Game {
    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();
    private Ship ship;
    private Log log;

    //game.Game konstruktør, som skal oprette en game.exceptions.models.Log når den bliver instansieret
    public Game(Log log) {
        this.log = log;
    }

    /// Metoder
    //Metode der starter spillet
    public void startGame() {
        //Opretter Objekter ved spilstart
        ship = new Ship();

        System.out.println("===========================");
        System.out.println("Velkommen til rumeventyret!");
        System.out.println("===========================");

        //Input navn på kaptajn og rumskib
        System.out.println("\nHvad er dit navn?");
        System.out.print("> ");
        String captainName = scanner.nextLine();

        System.out.println("\nHvad hedder dit rumskib?");
        System.out.print("> ");
        String shipName = scanner.nextLine();

        //Tilføjer til log
        log.addLogEntry("Start: Kaptajn " + captainName + " på " + shipName);

        //Printer status
        System.out.println(ship.toString());
    }

    public void playGame() {
        EventManager events = new EventManager(ship, log, random, scanner);

        try {
            //Kalder eventsne
            events.spaceStormEvent();
            events.shopAndShieldEvent();
            events.brokenMotorEvent();

            //Hvis alle events er klaret print sejrs tekst
            System.out.println(victoryText());

        } catch (CriticalStatusException cse) {
            System.out.println(gameOverText());
            System.out.println(cse.getMessage());

        } finally {
            //Loggen skal altid vises uanset resultat
            log.printLog();
        }

    }

    public String victoryText() {
        return "===========================================" +
                "\nMISSION FULDFØRT" +
                "\nDu overlevede rejsen gennem galaksen" +
                "\n===========================================";
    }

    public String gameOverText() {
        return "===========================================" +
                "\nMISSION FEJLET" +
                "\nDu overlevede ikke rejsen gennem galaksen" +
                "\n===========================================";
    }
}
