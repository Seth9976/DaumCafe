package he;

import android.os.Build.VERSION;
import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final v buildIfSupported() {
        return this.isSupported() ? new b() : null;
    }

    public final boolean isSupported() {
        return ge.s.Companion.isAndroid() && Build.VERSION.SDK_INT >= 29;
    }
}

