package com.dodou.boardgame;

import com.dodou.boardgame.usecase.Game;
import com.dodou.boardgame.usecase.GameConfigurations;

public class BoardgameApplication {

    public static void main(String[] args) {
        Game game = new Game(System.out);
        game.play(GameConfigurations.basicGame());
        game.play(GameConfigurations.singleDieGame());
        game.play(GameConfigurations.exactEndGame());
        game.play(GameConfigurations.hitGame());
        game.play(GameConfigurations.wormholeGame());
        game.play(GameConfigurations.largeBoardGame());
    }
}


