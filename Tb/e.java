package Tb;

import F9.d;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.t;

public abstract class e {
    public static final b a;

    static {
        e.a = t.Json$default(null, new d(12), 1, null);
    }

    public static final b getJSON_SPEC() {
        return e.a;
    }
}

