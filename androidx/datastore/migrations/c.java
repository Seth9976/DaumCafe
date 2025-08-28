package androidx.datastore.migrations;

import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.collections.F0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class c {
    public final SharedPreferences a;
    public final Set b;

    public c(SharedPreferences sharedPreferences0, Set set0) {
        A.checkNotNullParameter(sharedPreferences0, "prefs");
        super();
        this.a = sharedPreferences0;
        this.b = set0;
    }

    public final void a(String s) {
        if(this.b != null && !this.b.contains(s)) {
            throw new IllegalStateException(("Can\'t access key outside migration: " + s).toString());
        }
    }

    public final boolean contains(String s) {
        A.checkNotNullParameter(s, "key");
        this.a(s);
        return this.a.contains(s);
    }

    public final Map getAll() {
        Map map0 = this.a.getAll();
        A.checkNotNullExpressionValue(map0, "prefs.all");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            String s = (String)map$Entry0.getKey();
            if((this.b == null ? true : this.b.contains(s))) {
                linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
            }
        }
        Map map1 = new LinkedHashMap(F0.mapCapacity(linkedHashMap0.size()));
        for(Object object1: linkedHashMap0.entrySet()) {
            Object object2 = ((Map.Entry)object1).getKey();
            Object object3 = ((Map.Entry)object1).getValue();
            if(object3 instanceof Set) {
                object3 = s0.toSet(((Iterable)object3));
            }
            map1.put(object2, object3);
        }
        return map1;
    }

    public final boolean getBoolean(String s, boolean z) {
        A.checkNotNullParameter(s, "key");
        this.a(s);
        return this.a.getBoolean(s, z);
    }

    public final float getFloat(String s, float f) {
        A.checkNotNullParameter(s, "key");
        this.a(s);
        return this.a.getFloat(s, f);
    }

    public final int getInt(String s, int v) {
        A.checkNotNullParameter(s, "key");
        this.a(s);
        return this.a.getInt(s, v);
    }

    public final long getLong(String s, long v) {
        A.checkNotNullParameter(s, "key");
        this.a(s);
        return this.a.getLong(s, v);
    }

    public final String getString(String s, String s1) {
        A.checkNotNullParameter(s, "key");
        this.a(s);
        return this.a.getString(s, s1);
    }

    public static String getString$default(c c0, String s, String s1, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = null;
        }
        return c0.getString(s, s1);
    }

    public final Set getStringSet(String s, Set set0) {
        A.checkNotNullParameter(s, "key");
        this.a(s);
        Set set1 = this.a.getStringSet(s, set0);
        return set1 == null ? null : s0.toMutableSet(set1);
    }

    public static Set getStringSet$default(c c0, String s, Set set0, int v, Object object0) {
        if((v & 2) != 0) {
            set0 = null;
        }
        return c0.getStringSet(s, set0);
    }
}

