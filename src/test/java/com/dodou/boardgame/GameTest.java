package com.dodou.boardgame;

import com.dodou.boardgame.domain.model.GameResult;
import com.dodou.boardgame.infrastructure.dice.FixedDiceShaker;
import com.dodou.boardgame.infrastructure.configuration.GameConfigurations;
import com.dodou.boardgame.infrastructure.rules.IgnoreHitRule;
import com.dodou.boardgame.infrastructure.rules.IgnoreWormholeRule;
import com.dodou.boardgame.infrastructure.rules.PathMovementRule;
import com.dodou.boardgame.infrastructure.rules.SimpleEndRule;
import com.dodou.boardgame.usecase.Game;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameTest {

    @Test
    void basicGameRunsToADeclaredWinner() {
        ByteArrayOutputStream text = new ByteArrayOutputStream();
        Game game = new Game(new PrintStream(text), new PathMovementRule());
        GameConfigurations configurations = new GameConfigurations();

        GameResult result = game.play(configurations.testGame(
                new FixedDiceShaker(12, 10, 12),
                new SimpleEndRule(),
                new IgnoreHitRule(),
                new IgnoreWormholeRule(),
                List.of()));

        assertEquals("Red", result.winner());
        assertEquals(3, result.totalTurns());
        assertTrue(text.toString().contains("Winner: Red"));
    }
}
