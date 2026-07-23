package com.dodou.boardgame.usecase;

import com.dodou.boardgame.domain.model.Board;
import com.dodou.boardgame.domain.model.Player;
import com.dodou.boardgame.domain.model.PlayerPath;
import com.dodou.boardgame.domain.model.Wormhole;
import com.dodou.boardgame.domain.rules.DiceShaker;
import com.dodou.boardgame.domain.rules.EndRule;
import com.dodou.boardgame.domain.rules.HitRule;
import com.dodou.boardgame.domain.rules.WormholeRule;
import com.dodou.boardgame.infrastructure.dice.DoubleDiceShaker;
import com.dodou.boardgame.infrastructure.dice.FixedDiceShaker;
import com.dodou.boardgame.infrastructure.dice.SingleDiceShaker;
import com.dodou.boardgame.infrastructure.rules.ExactEndRule;
import com.dodou.boardgame.infrastructure.rules.IgnoreHitRule;
import com.dodou.boardgame.infrastructure.rules.IgnoreWormholeRule;
import com.dodou.boardgame.infrastructure.rules.NoMoveOnHitRule;
import com.dodou.boardgame.infrastructure.rules.SimpleEndRule;
import com.dodou.boardgame.infrastructure.rules.TeleportWormholeRule;

import java.util.List;
import java.util.stream.IntStream;

public final class GameConfigurations {

    private GameConfigurations() {
    }

    public static GameConfiguration basicGame() {
        return smallGame(
                "Game 1 - Basic Game",
                new DoubleDiceShaker(),
                "two random 6-sided dice",
                new SimpleEndRule(),
                "landing on or overshooting End wins",
                new IgnoreHitRule(),
                "hits are ignored",
                new IgnoreWormholeRule(),
                "ignored (none configured)",
                List.of());
    }

    public static GameConfiguration singleDieGame() {
        return smallGame(
                "Game 2 - Single Die Variation",
                new SingleDiceShaker(),
                "one random 6-sided die",
                new SimpleEndRule(),
                "landing on or overshooting End wins",
                new IgnoreHitRule(),
                "hits are ignored",
                new IgnoreWormholeRule(),
                "ignored (none configured)",
                List.of());
    }

    public static GameConfiguration exactEndGame() {
        return smallGame(
                "Game 3 - Exact End Variation",
                new FixedDiceShaker(12, 10, 11, 10, 3, 4),
                "fixed rolls using two dice",
                new ExactEndRule(),
                "overshoots bounce back",
                new IgnoreHitRule(),
                "hits are ignored",
                new IgnoreWormholeRule(),
                "ignored (none configured)",
                List.of());
    }

    public static GameConfiguration hitGame() {
        return smallGame(
                "Game 4 - No Move On Hit Variation",
                new FixedDiceShaker(7, 10, 7, 9, 10, 6, 12),
                "fixed rolls using two dice",
                new SimpleEndRule(),
                "landing on or overshooting End wins",
                new NoMoveOnHitRule(),
                "a move is forfeited when its destination is occupied",
                new IgnoreWormholeRule(),
                "ignored (none configured)",
                List.of());
    }

    public static GameConfiguration wormholeGame() {
        List<Wormhole> wormholes = List.of(
                new Wormhole(4, 9),
                new Wormhole(19, 23));
        return smallGame(
                "Game 5 - Teleport Variation",
                new FixedDiceShaker(3, 2, 12, 10, 2, 3),
                "fixed rolls using two dice",
                new SimpleEndRule(),
                "landing on or overshooting End wins",
                new IgnoreHitRule(),
                "hits are ignored",
                new TeleportWormholeRule(),
                "teleport enabled at 4-9 and 19-23",
                wormholes);
    }

    public static GameConfiguration largeBoardGame() {
        Board board = new Board(6, 6);
        List<Player> players = List.of(
                new Player("Red", path(1, 36)),
                new Player("Blue", path(
                        31, 32, 33, 34, 35, 36, 25, 26, 27, 28, 29, 30,
                        19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18,
                        7, 8, 9, 10, 11, 12, 1, 2, 3, 4, 5, 6)),
                new Player("Yellow", path(36, 1)),
                new Player("Green", path(
                        6, 5, 4, 3, 2, 1, 12, 11, 10, 9, 8, 7,
                        18, 17, 16, 15, 14, 13, 24, 23, 22, 21, 20, 19,
                        30, 29, 28, 27, 26, 25, 36, 35, 34, 33, 32, 31)));

        return new GameConfiguration(
                "Game 6 - Large Board And Four Players",
                board,
                players,
                new FixedDiceShaker(12, 10, 9, 8, 12, 10, 9, 8, 11, 10, 9, 8),
                "fixed rolls using two dice",
                new SimpleEndRule(),
                "landing on or overshooting End wins",
                new IgnoreHitRule(),
                "hits are ignored",
                new IgnoreWormholeRule(),
                "ignored (none configured)",
                List.of(),
                100);
    }

    public static GameConfiguration testGame(DiceShaker diceShaker,
                                             EndRule endRule,
                                             HitRule hitRule,
                                             WormholeRule wormholeRule,
                                             List<Wormhole> wormholes) {
        return smallGame(
                "Test Game",
                diceShaker,
                "fixed test rolls",
                endRule,
                "test rule",
                hitRule,
                "test rule",
                wormholeRule,
                "test rule",
                wormholes);
    }

    private static GameConfiguration smallGame(String name,
                                               DiceShaker dice,
                                               String diceDescription,
                                               EndRule endRule,
                                               String endDescription,
                                               HitRule hitRule,
                                               String hitDescription,
                                               WormholeRule wormholeRule,
                                               String wormholeDescription,
                                               List<Wormhole> wormholes) {
        return new GameConfiguration(
                name,
                new Board(5, 5),
                List.of(
                        new Player("Red", path(1, 25)),
                        new Player("Blue", path(25, 1))),
                dice,
                diceDescription,
                endRule,
                endDescription,
                hitRule,
                hitDescription,
                wormholeRule,
                wormholeDescription,
                wormholes,
                100);
    }

    private static PlayerPath path(int start, int end) {
        int step = start <= end ? 1 : -1;
        return new PlayerPath(IntStream.iterate(start,
                        value -> step > 0 ? value <= end : value >= end,
                        value -> value + step)
                .boxed()
                .toList());
    }

    private static PlayerPath path(Integer... positions) {
        return new PlayerPath(List.of(positions));
    }
}
