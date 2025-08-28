package androidx.compose.material3.internal;

import java.util.LinkedHashMap;
import java.util.Map;

public final class w {
    public static final int $stable = 8;
    public final LinkedHashMap a;

    public w() {
        super();
        this.a = new LinkedHashMap();
    }

    public final void at(Object object0, float f) {
        this.a.put(object0, f);
    }

    public final Map getAnchors$material3_release() {
        return this.a;
    }
}

