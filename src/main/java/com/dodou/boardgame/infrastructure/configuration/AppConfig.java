package com.dodou.boardgame.infrastructure.configuration;

import com.dodou.boardgame.domain.rules.MovementRule;
import com.dodou.boardgame.infrastructure.rules.PathMovementRule;
import com.dodou.boardgame.usecase.Game;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.PrintStream;

@Configuration
public class AppConfig {

    @Bean
    PrintStream consoleOutput() {
        return System.out;
    }

    @Bean
    MovementRule movementRule() {
        return new PathMovementRule();
    }

    @Bean
    Game game(PrintStream consoleOutput, MovementRule movementRule) {
        return new Game(consoleOutput, movementRule);
    }

    @Bean
    GameConfigurations gameConfigurations() {
        return new GameConfigurations();
    }
}
