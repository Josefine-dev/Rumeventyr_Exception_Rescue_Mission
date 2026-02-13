package game;

import game.models.Log;

public class Main {
    public static void main(String[] args) {
        //Opretter Log inde i Game objektet ved start af spillet
        Log log = new Log();
        Game game = new Game(log);

        game.startGame();
        game.playGame();
    }
}
