package androidx.datastore.preferences.core;

import kotlin.jvm.internal.A;

public final class d {
    public final c a;
    public final Object b;

    public d(c c0, Object object0) {
        A.checkNotNullParameter(c0, "key");
        super();
        this.a = c0;
        this.b = object0;
    }

    public final c getKey$datastore_preferences_core() {
        return this.a;
    }

    public final Object getValue$datastore_preferences_core() {
        return this.b;
    }
}

