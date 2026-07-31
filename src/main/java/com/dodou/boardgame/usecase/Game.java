package com.dodou.boardgame.usecase;

import com.dodou.boardgame.domain.model.GameResult;
import com.dodou.boardgame.domain.model.Player;
import com.dodou.boardgame.domain.rules.MovementRule;

import java.io.PrintStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Game {

    private final PrintStream output;
    private final MovementRule movementRule;

    public Game(PrintStream output, MovementRule movementRule) {
        this.output = output;
        this.movementRule = movementRule;
    }

    public GameResult play(GameConfiguration configuration) {
        Map<String, Integer> turnCounts = new LinkedHashMap<>();
        configuration.players().forEach(player -> turnCounts.put(player.getName(), 0));

        printGameDetails(configuration);
        int totalTurns = 0;

        while (totalTurns < configuration.turnLimit()) {
            for (Player player : configuration.players()) {
                totalTurns++;
                turnCounts.put(player.getName(), turnCounts.get(player.getName()) + 1);

                int roll = configuration.diceShaker().roll();
                int oldPosition = player.getPosition();
                int proposedPosition = movementRule.calculatePathPosition(
                        player, roll, configuration.endRule());
                int currentPathIndex = player.getPath().positions().indexOf(oldPosition);
                boolean bounced = currentPathIndex + roll
                        > player.getPath().positions().size() - 1
                        && proposedPosition != player.getEndPosition();

                Player playerAtDestination = findPlayerAt(
                        configuration, player, proposedPosition);
                boolean occupied = playerAtDestination != null;
                int resolvedPosition = configuration.hitRule().resolveHit(
                        oldPosition, proposedPosition, occupied);

                output.println(player.getName() + " rolled " + roll + ".");
                if (bounced) {
                    output.println(player.getName() + " overshot End and bounced back.");
                }
                if (occupied && resolvedPosition == oldPosition) {
                    output.println(player.getName() + " would hit "
                            + playerAtDestination.getName() + " at " + proposedPosition
                            + " and stays at " + oldPosition + ".");
                } else {
                    player.setPosition(resolvedPosition);
                    output.println(player.getName() + " moved from "
                            + oldPosition + " to " + resolvedPosition + ".");
                }

                int wormholeExit = configuration.wormholeRule().resolveWormhole(
                        player.getPosition(), configuration.wormholes());
                if (wormholeExit != player.getPosition()) {
                    output.println(player.getName() + " entered a wormhole at "
                            + player.getPosition() + " and emerged at " + wormholeExit + ".");
                    player.setPosition(wormholeExit);
                }

                if (player.getPosition() == player.getEndPosition()) {
                    output.println("Winner: " + player.getName());
                    output.println("Total turns: " + totalTurns);
                    output.println();
                    return new GameResult(player.getName(), totalTurns, turnCounts);
                }

                if (totalTurns >= configuration.turnLimit()) {
                    break;
                }
            }
        }

        throw new IllegalStateException("Game reached its turn limit without a winner");
    }

    private Player findPlayerAt(GameConfiguration configuration,
                                Player movingPlayer,
                                int proposedPosition) {
        return configuration.players().stream()
                .filter(player -> player != movingPlayer)
                .filter(player -> player.getPosition() == proposedPosition)
                .findFirst()
                .orElse(null);
    }

    private void printGameDetails(GameConfiguration configuration) {
        output.println("==================================================");
        output.println(configuration.name().toUpperCase());
        output.println("==================================================");
        output.println("Board: " + configuration.board().getRows()
                + " x " + configuration.board().getColumns());
        output.println("Players: " + configuration.players().stream()
                .map(Player::getName)
                .collect(Collectors.joining(", ")));
        output.println("Dice: " + configuration.diceDescription());
        output.println("End rule: " + configuration.endRuleDescription());
        output.println("Hit rule: " + configuration.hitRuleDescription());
        output.println("Wormholes: " + configuration.wormholeRuleDescription());
        output.println();
    }
}
