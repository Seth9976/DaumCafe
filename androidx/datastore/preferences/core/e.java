package androidx.datastore.preferences.core;

import java.util.Map;
import kotlin.collections.G0;

public abstract class e {
    public e() {
        super();
    }

    public abstract Map asMap();

    public abstract boolean contains(c arg1);

    public abstract Object get(c arg1);

    public final MutablePreferences toMutablePreferences() {
        return new MutablePreferences(G0.toMutableMap(this.asMap()), false);
    }

    public final e toPreferences() {
        return new MutablePreferences(G0.toMutableMap(this.asMap()), true);
    }
}

