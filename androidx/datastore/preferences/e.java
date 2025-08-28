package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.S0;
import java.util.Collections;
import java.util.Map;

public final class e extends S0 implements h {
    public e clearPreferences() {
        this.c();
        g.u(((g)this.c)).clear();
        return this;
    }

    @Override  // androidx.datastore.preferences.h
    public boolean containsPreferences(String s) {
        s.getClass();
        return ((g)this.c).getPreferencesMap().containsKey(s);
    }

    @Override  // androidx.datastore.preferences.h
    @Deprecated
    public Map getPreferences() {
        return this.getPreferencesMap();
    }

    @Override  // androidx.datastore.preferences.h
    public int getPreferencesCount() {
        return ((g)this.c).getPreferencesMap().size();
    }

    @Override  // androidx.datastore.preferences.h
    public Map getPreferencesMap() {
        return Collections.unmodifiableMap(((g)this.c).getPreferencesMap());
    }

    @Override  // androidx.datastore.preferences.h
    public m getPreferencesOrDefault(String s, m m0) {
        s.getClass();
        Map map0 = ((g)this.c).getPreferencesMap();
        return map0.containsKey(s) ? ((m)map0.get(s)) : m0;
    }

    @Override  // androidx.datastore.preferences.h
    public m getPreferencesOrThrow(String s) {
        s.getClass();
        Map map0 = ((g)this.c).getPreferencesMap();
        if(!map0.containsKey(s)) {
            throw new IllegalArgumentException();
        }
        return (m)map0.get(s);
    }

    public e putAllPreferences(Map map0) {
        this.c();
        g.u(((g)this.c)).putAll(map0);
        return this;
    }

    public e putPreferences(String s, m m0) {
        s.getClass();
        m0.getClass();
        this.c();
        g.u(((g)this.c)).put(s, m0);
        return this;
    }

    public e removePreferences(String s) {
        s.getClass();
        this.c();
        g.u(((g)this.c)).remove(s);
        return this;
    }
}

