package com.dodou.boardgame.rules;

import com.dodou.boardgame.domain.model.Wormhole;
import com.dodou.boardgame.infrastructure.rules.IgnoreWormholeRule;
import com.dodou.boardgame.infrastructure.rules.TeleportWormholeRule;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WormholeRuleTest {

    private final List<Wormhole> wormholes = List.of(new Wormhole(4, 9));

    @Test
    void wormholeCanBeIgnored() {
        int result = new IgnoreWormholeRule().resolveWormhole(4, wormholes);

        assertEquals(4, result);
    }

    @Test
    void wormholeTeleportsFromEitherEnd() {
        TeleportWormholeRule rule = new TeleportWormholeRule();

        assertEquals(9, rule.resolveWormhole(4, wormholes));
        assertEquals(4, rule.resolveWormhole(9, wormholes));
    }
}
