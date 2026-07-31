package com.dodou.boardgame;

import com.dodou.boardgame.usecase.Game;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class BoardgameApplicationTests {

    @Autowired
    private Game game;

    @Test
    void springContextCreatesGameUseCase() {
        assertNotNull(game);
    }
}
