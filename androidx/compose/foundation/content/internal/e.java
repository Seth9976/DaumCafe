package androidx.compose.foundation.content.internal;

import androidx.compose.foundation.content.g;
import kotlin.jvm.internal.A;

public abstract class e {
    public static final int $stable;
    public static final d Companion;

    static {
        e.Companion = new d(null);
    }

    public e() {
        super();
    }

    public abstract androidx.compose.foundation.content.d getReceiveContentListener();

    public final boolean onCommitContent(g g0) {
        return !A.areEqual(((b)this.getReceiveContentListener()).onReceive(g0), g0);
    }
}

