package R7;

import kotlin.time.Instant;

public final class c implements kotlin.time.c {
    @Override  // kotlin.time.c
    public Instant now() {
        return Instant.Companion.fromEpochMilliseconds(System.currentTimeMillis());
    }
}

