package game;

import game.exceptions.CriticalStatusException;
import game.exceptions.InvalidTradeException;
import game.models.Log;
import game.models.Ship;

import java.util.Random;
import java.util.Scanner;

public class EventManager {
    private Ship ship;
    private Log log;
    private Random random;
    private Scanner scanner;

    public EventManager(Ship ship, Log log, Random random, Scanner scanner) {
        this.ship = ship;
        this.log = log;
        this.random = random;
        this.scanner = scanner;
    }

    /// Events
    //Event 1 - Rumstorm
    public void spaceStormEvent() {
        while (true) {
            System.out.println("EVENT 1 - RUMSTORM");
            System.out.println("En voldsom rumstorm nærmer sig");

            System.out.println("\nVælg handling: ");
            System.out.println("1) Flyv igennem stormen (høj risiko)");
            System.out.println("2) Tag en omvej (-10 brændstof, lavere skade\n");

            //Får bruger input og tjekker efter tal input
            int choice = getMenuChoice("> ");

            switch (choice) {
                case 1:
                    System.out.println("\nFlyver ind i stormen.");

                    //Stormskade er mellem 10 - 40
                    int damage = random.nextInt(31) + 10; //(31) = 31 muligheder og +10 gør så intervallet starter på 10

                    //Shield reducerer skade
                    if (ship.getShieldLevel() > 0) {
                        damage -= 10;
                        if (damage < 0) damage = 0; //Tjekker at skade ikke er negativ
                    }

                    //Indstiller ny status for rumskibet
                    ship.setIntegrity(ship.getIntegrity() - damage);
                    ship.setFuel(ship.getFuel() - 5);

                    //Brugerens valg bliver vist
                    System.out.println("\nDit rumskib tog " + damage + " af stormen");

                    System.out.println("\nIntegritet -" + damage);
                    System.out.println("Brændstof -5");

                    //Tilføjer til log
                    log.addLogEntry("Event 1: Storm valgt, skade " + damage);

                    //Printer status
                    System.out.println(ship.toString());

                    try {
                        checkCriticalStatus();
                    } catch (CriticalStatusException cse) {
                        System.out.println("GAME OVER: " + cse.getMessage());
                        log.addLogEntry("GAME OVER: " + cse.getMessage());
                    }
                    return;

                case 2:
                    System.out.println("\nFlyver uden om stormen");

                    //Skade mellem 10 - 20
                    int detourDamage = random.nextInt(11) + 10; //(31) = 31 muligheder og +10 gør så intervallet starter på 10

                    //Shield reducerer skade
                    if (ship.getShieldLevel() > 0) {
                        detourDamage -= 10;
                        if (detourDamage < 0) detourDamage = 0; //Tjekker at skade ikke er negativ
                    }

                    //Indstiller ny status for rumskibet
                    ship.setIntegrity(ship.getIntegrity() - detourDamage);
                    ship.setFuel(ship.getFuel() - 10);

                    //Brugerens valg bliver vist
                    System.out.println("\nDit rumskib tog " + detourDamage + " skade af omvejen");

                    System.out.println("\nIntegritet -" + detourDamage);
                    System.out.println("Brændstof -10");

                    //Tilføjer til log
                    log.addLogEntry("Event 1: Storm valgt, skade " + detourDamage);

                    //Printer status
                    System.out.println(ship.toString());

                    try {
                        checkCriticalStatus();
                    } catch (CriticalStatusException cse) {
                        System.out.println("GAME OVER: " + cse.getMessage());
                        log.addLogEntry("GAME OVER: " + cse.getMessage());
                    }
                    return;

                default:
                    System.out.println("Ugyldigt valg - Prøv igen\n");
            }
        }
    }

    //Event 2 - Handel og shield
    public void shopAndShieldEvent() {
        while (true) {
            System.out.println("EVENT 2 - HANDEL");
            System.out.println("Du har nu muligheden for at handle");

            System.out.println("\nVælg handling: ");
            System.out.println("1) Byt reservedele for brændstof (1 reservedel = 5 brændstof)");
            System.out.println("2) Køb shield level 1 (koster 4 reservedele)");
            System.out.println("3) Spring over\n");

            //Får bruger input og tjekker efter tal input
            int choice = getMenuChoice("> ");

            try {
                switch (choice) {
                    case 1:
                        System.out.println("\nBytter reservedele for brændstof");
                        System.out.println("Indtast antal reservedele du vil handle med");


                        int tradeChoice = getMenuChoice("> ");
                        //Tjek for 0 eller negativt input
                        if (tradeChoice <= 0) {
                            log.addLogEntry("Event 2: Du prøvede at bruge 0 eller mindre reservedel");
                            throw new IllegalArgumentException("FEJL: Antallet skal være større end 0");
                        }
                        //Tjek om spiller har nok reservedele
                        if (tradeChoice > ship.getSpareParts()) {
                            log.addLogEntry("Event 2: Ugyldig handel, ikke nok reservedele");
                            throw new InvalidTradeException("FEJL: Du har ikke nok reservedele");
                        }

                        //Indstiller ny status for rumskibet
                        ship.setFuel(ship.getFuel() + (tradeChoice * 5));
                        ship.setSpareParts(ship.getSpareParts() - tradeChoice);

                        //Brugerens valg bliver vist
                        System.out.println("\nHandel gennemført");
                        System.out.println(tradeChoice + " reservedele -> +" + (tradeChoice * 5) + " brændstof");

                        //Tilføjer til log
                        log.addLogEntry("Event 2: Hanldet " + tradeChoice + " reservedele -> +" + (tradeChoice * 5) + " brændstof");

                        //Printer status
                        System.out.println(ship.toString());

                        try {
                            checkCriticalStatus();
                        } catch (CriticalStatusException cse) {
                            System.out.println("GAME OVER: " + cse.getMessage());
                            log.addLogEntry("GAME OVER: " + cse.getMessage());
                        }
                        return;

                    case 2:
                        System.out.println("\nKøber skjold");

                        int shieldPrice = 4;

                        //Tjek om spiller har nok reservedele
                        if (ship.getSpareParts() < shieldPrice) {
                            log.addLogEntry("Event 2: Ugyldig handel, ikke nok reservedele");
                            throw new InvalidTradeException("FEJL: Du har ikke nok reservedele");
                        }

                        //Indstiller ny status for rumskibet
                        ship.setShieldLevel(1);
                        ship.setSpareParts(ship.getSpareParts() - shieldPrice);

                        //Brugerens valg bliver vist
                        System.out.println("\nHandel gennemført");
                        System.out.println("Shield level 1 aktiveret");

                        //Tilføjer til log
                        log.addLogEntry("Event 2: Aktiverede shield level 1, brugte " + shieldPrice + " reservedele");

                        //Printer status
                        System.out.println(ship.toString());

                        try {
                            checkCriticalStatus();
                        } catch (CriticalStatusException cse) {
                            System.out.println("GAME OVER: " + cse.getMessage());
                            log.addLogEntry("GAME OVER: " + cse.getMessage());
                        }
                        return;

                    case 3:
                        System.out.println("Springer køb over");

                        //Tilføjer til log
                        log.addLogEntry("Event 2: Du sprang handel over");

                        //Printer status
                        System.out.println(ship.toString());

                        return;

                    default:
                        System.out.println("Ugyldigt valg - Prøv igen\n");
                }
            } catch (IllegalArgumentException | InvalidTradeException iaeIte) {
                System.out.println(iaeIte.getMessage());
            }
        }
    }

    public void brokenMotorEvent() throws CriticalStatusException{
        System.out.println("EVENT 3 - DEFEKT MOTOR");
        System.out.println("Motoren fejler pludseligt!");

        System.out.println("\nVil du bruge dit repair kit? (kan kun bruges en gang)");
        System.out.println("1) Ja");
        System.out.println("2) Nej\n");

        //Får bruger input og tjekker efter tal input
        int choice = getMenuChoice("> ");

        //Tjekker om brug af repair kit
        switch (choice) {
            case 1:
                System.out.println("\nDu valgte at bruge dit repair kit");
                log.addLogEntry("Event 3: Du valgte at bruge dit repair kit"); //Tilføjer til loggen
                //Repair kit (ikke brugt)
                if (!ship.isRepairKitUsed()) {
                    System.out.println("\nRepair kit brugt, integritet +20");
                    ship.setIntegrity(ship.getIntegrity() + 20); //Indstiller ny integritet
                    ship.setRepairKitUsed(true); //Indstiller repair kit som brugt
                    log.addLogEntry("Event 3: Repair kit brugt, integritet +20"); //Tilføjer til loggen
                    //Repair kit (brugt)
                } else {
                    System.out.println("\nDu har allerede haft brugt dit repair kit");
                    log.addLogEntry("Event 3: Forsøgte at bruge repair kit, men du havde ikke et"); //Tilføjer til loggen
                }
                break;

            case 2:
                System.out.println("\nDu valgte ikke at bruge dit repair kit");
                log.addLogEntry("Event 3: Du valgte ikke at bruge dit repair kit"); //Tilføjer til loggen

                break;

            default:
                System.out.println("Ugyldigt valg - Prøv igen\n");
        }

        //Motor genstart 2 gange
        for (int attempt = 1; attempt <= 2; attempt++) {
            try {
                //Succes chancen oprettes på ny efter hvert forsøg
                int succesChance = random.nextInt(100);

                if (succesChance < 40) {
                    System.out.println("\nGenstart lykkedes og motoren starter igen");
                    log.addLogEntry("Event 3: Genstart af motor lykkedes"); //Tilføjer til loggen

                    break; //Stopper loopet hvis motor starter
                }

                //Hvis motor start ikke lykkedes kommer man hertil
                System.out.println("\nGenstart mislykkedes");
                ship.setIntegrity(ship.getIntegrity() - 15);
                log.addLogEntry("Event 3: Genstart af motor mislykkedes -15 integritet"); //Tilføjer til loggen

                //Hvis motor start fejler 2 gange kommer man hertil
                if (attempt == 2) {
                    throw new CriticalStatusException("Du har forsøgt at starte motoren 2 gange og den er nu gået i stykker");
                }

            } catch (CriticalStatusException cse) {
                System.out.println("GAME OVER: " + cse.getMessage());
                log.addLogEntry("GAME OVER: " + cse.getMessage());

                return; //Afslut event

            } finally {
                System.out.println("\nForsøger at genstarte...");
            }
        }

        //Printer status
        System.out.println(ship.toString());

        try {
            checkCriticalStatus();
        } catch (CriticalStatusException cse) {
            System.out.println("GAME OVER: " + cse.getMessage());
            log.addLogEntry("GAME OVER: " + cse.getMessage());
        }
    }


    /// Events metoder
//readInt, men ændret navnet så det er mere specifikt
//Tjek om menu input fra bruger er et tal
    public int getMenuChoice(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException nfe) {
                System.out.println("Ugyldigt input - Skriv et tal.\n");
            }
        }
    }

    //Tjek efter critical status på rumskibet
    public void checkCriticalStatus() throws CriticalStatusException {
        if (ship.getFuel() < 10)
            throw new CriticalStatusException("Brændstoffet er kritisk lavt!");
        if (ship.getIntegrity() < 20)
            throw new CriticalStatusException("Skibets integritet er kritisk lavt!");
    }
}
