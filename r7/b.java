package R7;

import B8.a;
import kotlin.jvm.internal.A;
import kotlin.time.Instant;
import kotlin.time.c;

public final class b implements c {
    @Override  // kotlin.time.c
    public Instant now() {
        java.time.Instant instant0 = java.time.Instant.now();
        A.checkNotNullExpressionValue(instant0, "now(...)");
        return a.toKotlinInstant(instant0);
    }
}

