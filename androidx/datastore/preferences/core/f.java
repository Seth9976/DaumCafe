package androidx.datastore.preferences.core;

import java.util.Arrays;
import kotlin.jvm.internal.A;

public abstract class f {
    public static final e create(d[] arr_d) {
        A.checkNotNullParameter(arr_d, "pairs");
        return f.createMutable(((d[])Arrays.copyOf(arr_d, arr_d.length)));
    }

    public static final e createEmpty() {
        return new MutablePreferences(null, true, 1, null);
    }

    public static final MutablePreferences createMutable(d[] arr_d) {
        A.checkNotNullParameter(arr_d, "pairs");
        MutablePreferences mutablePreferences0 = new MutablePreferences(null, false, 1, null);
        mutablePreferences0.putAll(((d[])Arrays.copyOf(arr_d, arr_d.length)));
        return mutablePreferences0;
    }
}

