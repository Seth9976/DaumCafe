package W1;

import java.time.Duration;
import kotlin.jvm.internal.A;

public abstract class f {
    public static final long toMillisCompat(Duration duration0) {
        A.checkNotNullParameter(duration0, "<this>");
        return duration0.toMillis();
    }
}

