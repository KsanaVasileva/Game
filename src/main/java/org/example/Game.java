package org.example;
import java.util.ArrayList;
import java.util.List;

public class Game {
    List<Player> players = new ArrayList<>();

    //Регистрация игрока
    public void register (Player player) {
        players.add(player);
    }


    public int round(String playerName1, String playerName2) {
        Player player1 = null;
        Player player2 = null;

        // Перебираем игроков
        for (Player player : players) {
            if (player.getName().equals(playerName1)) {
                player1 = player;
            }
            if (player.getName().equals(playerName2)) {
                player2 = player;
            }
        }

        //Исключение, если игроки не зарегистрированы
        if (player1 == null) {
            throw new NotRegisteredException(playerName1);
        }
        if (player2 == null) {
            throw new NotRegisteredException(playerName2);
        }

        //Если победит первый игрок
        if (player1.getStrength() > player2.getStrength()) {
            return 1;
        }
        //Если победит второй игрок
        else if (player1.getStrength() < player2.getStrength()) {
            return 2;
        }
        //Ничья
        return 0;
    }
}
