package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.A;
import kotlinx.serialization.json.b;

public abstract class p {
    public static final l Composer(u u0, b b0) {
        A.checkNotNullParameter(u0, "sb");
        A.checkNotNullParameter(b0, "json");
        return b0.getConfiguration().getPrettyPrint() ? new o(u0, b0) : new l(u0);
    }
}

