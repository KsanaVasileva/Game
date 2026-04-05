package org.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class GameTest {

    Player player1 = new Player(1, "Oksana", 40);
    Player player2 = new Player(2, "Maria", 30);
    Player player3 = new Player(3, "Vasya", 50);
    Player player4 = new Player(4, "Pasha", 60);
    Player player5 = new Player(5, "Petya", 60);

    Game game = new Game();

    //Проверка условия победы первого игрока
    @Test
    public void firstPlayerWon() {
        game.register(player1);
        game.register(player2);

        int expected = 1;
        int actual = game.round("Oksana", "Maria");

        Assertions.assertEquals(expected, actual);
    }

    //Проверка условия победы второго игрока
    @Test
    public void secondPlayerWon() {
        game.register(player1);
        game.register(player2);

        int expected = 2;
        int actual = game.round("Maria", "Oksana");

        Assertions.assertEquals(expected, actual);
    }

    //Проверка ничьи
    @Test
    public void playersWereEqual() {
        game.register(player4);
        game.register(player5);

        int expected = 0;
        int actual = game.round("Pasha", "Petya");

        Assertions.assertEquals(expected, actual);
    }

    //Проверка отсутствия регистрации первого игрока
    @Test
    public void firstPlayerNotRegistered() {
        game.register(player1);
        game.register(player2);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Sveta", "Maria");
        });
    }

    //Проверка отсутствия регистрации второго игрока
    @Test
    public void secondPlayerNotRegistered() {
        game.register(player1);
        game.register(player2);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Oksana", "Sveta");
        });
    }

    //Проверка отсутствия регистрации обоих
    @Test
    public void bothPlayersNotRegistered() {
        game.register(player1);
        game.register(player2);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Alex", "Sava");
        });
    }
}