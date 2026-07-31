package com.dodou.boardgame.infrastructure.console;

import com.dodou.boardgame.infrastructure.configuration.GameConfigurations;
import com.dodou.boardgame.usecase.Game;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class GameDemonstrationRunner implements CommandLineRunner {

    private final Game game;
    private final GameConfigurations configurations;

    public GameDemonstrationRunner(Game game, GameConfigurations configurations) {
        this.game = game;
        this.configurations = configurations;
    }

    @Override
    public void run(String... args) {
        game.play(configurations.basicGame());
        game.play(configurations.singleDieGame());
        game.play(configurations.exactEndGame());
        game.play(configurations.hitGame());
        game.play(configurations.wormholeGame());
        game.play(configurations.largeBoardGame());
    }
}
