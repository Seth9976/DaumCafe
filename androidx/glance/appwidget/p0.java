package androidx.glance.appwidget;

import java.util.LinkedHashMap;

public final class p0 {
    public final LinkedHashMap a;

    public p0() {
        super();
        this.a = new LinkedHashMap();
    }

    public static String a(int v, int v1, String s) [...] // Inlined contents

    public final o0 getItems(int v, int v1, String s) {
        o0 o00 = (o0)this.a.get(v + '-' + v1 + '-' + s);
        return o00 == null ? o0.Companion.getEmpty() : o00;
    }

    public final void removeItems(int v, int v1, String s) {
        this.a.remove(v + '-' + v1 + '-' + s);
    }

    public final void save(int v, int v1, String s, o0 o00) {
        this.a.put(v + '-' + v1 + '-' + s, o00);
    }
}

