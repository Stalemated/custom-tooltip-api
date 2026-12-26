package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import java.util.HashMap;
import java.util.Map;
import java.util.function.LongSupplier;
import net.minecraft.Util;

final class TurnClock {
    private static final long FORGET_AFTER_MS = 1_000;
    private static final long LONGEST_STEP_MS = 100;

    private final LongSupplier nowMillis;
    private final Map<Object, Turn> turnsByModel = new HashMap<>();

    TurnClock() {
        this(Util::getMillis);
    }

    TurnClock(LongSupplier nowMillis) {
        this.nowMillis = nowMillis;
    }

    long elapsedMillis(Object model) {
        long now = this.nowMillis.getAsLong();
        this.turnsByModel.values().removeIf(turn -> now - turn.lastDrawn > FORGET_AFTER_MS);
        return this.turnsByModel.computeIfAbsent(model, key -> new Turn(now)).advanceTo(now);
    }

    private static final class Turn {
        private long lastDrawn;
        private long elapsed;

        private Turn(long firstDrawn) {
            this.lastDrawn = firstDrawn;
        }

        private long advanceTo(long now) {
            this.elapsed += Math.min(now - this.lastDrawn, LONGEST_STEP_MS);
            this.lastDrawn = now;
            return this.elapsed;
        }
    }
}
//?}
