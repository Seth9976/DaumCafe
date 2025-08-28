package androidx.datastore.preferences.core;

import U7.l;
import androidx.compose.animation.j0;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class MutablePreferences extends e {
    public final Map a;
    public final b b;

    public MutablePreferences() {
        this(null, false, 3, null);
    }

    public MutablePreferences(Map map0, boolean z) {
        A.checkNotNullParameter(map0, "preferencesMap");
        super();
        this.a = map0;
        this.b = new b(z);
    }

    public MutablePreferences(Map map0, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            map0 = new LinkedHashMap();
        }
        if((v & 2) != 0) {
            z = true;
        }
        this(map0, z);
    }

    @Override  // androidx.datastore.preferences.core.e
    public Map asMap() {
        Pair pair0;
        Iterable iterable0 = this.a.entrySet();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
        for(Object object0: iterable0) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Object object1 = map$Entry0.getValue();
            if(object1 instanceof byte[]) {
                Object object2 = map$Entry0.getKey();
                byte[] arr_b = Arrays.copyOf(((byte[])object1), ((byte[])object1).length);
                A.checkNotNullExpressionValue(arr_b, "copyOf(this, size)");
                pair0 = new Pair(object2, arr_b);
            }
            else {
                pair0 = new Pair(map$Entry0.getKey(), map$Entry0.getValue());
            }
            linkedHashMap0.put(pair0.getFirst(), pair0.getSecond());
        }
        return a.immutableMap(linkedHashMap0);
    }

    public final void checkNotFrozen$datastore_preferences_core() {
        if(this.b.get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void clear() {
        this.checkNotFrozen$datastore_preferences_core();
        this.a.clear();
    }

    @Override  // androidx.datastore.preferences.core.e
    public boolean contains(c c0) {
        A.checkNotNullParameter(c0, "key");
        return this.a.containsKey(c0);
    }

    @Override
    public boolean equals(Object object0) {
        boolean z;
        if(!(object0 instanceof MutablePreferences)) {
            return false;
        }
        Map map0 = ((MutablePreferences)object0).a;
        Map map1 = this.a;
        if(map0 == map1) {
            return true;
        }
        if(map0.size() != map1.size()) {
            return false;
        }
        Map map2 = ((MutablePreferences)object0).a;
        if(!map2.isEmpty()) {
            for(Object object1: map2.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object1;
                Object object2 = map1.get(map$Entry0.getKey());
                if(object2 == null) {
                    z = false;
                }
                else {
                    Object object3 = map$Entry0.getValue();
                    if(!(object3 instanceof byte[])) {
                        z = A.areEqual(object3, object2);
                    }
                    else if(object2 instanceof byte[] && Arrays.equals(((byte[])object3), ((byte[])object2))) {
                        z = true;
                    }
                }
                if(!z) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    public final void freeze$datastore_preferences_core() {
        this.b.set(true);
    }

    @Override  // androidx.datastore.preferences.core.e
    public Object get(c c0) {
        A.checkNotNullParameter(c0, "key");
        byte[] arr_b = this.a.get(c0);
        if(arr_b instanceof byte[]) {
            arr_b = Arrays.copyOf(arr_b, arr_b.length);
            A.checkNotNullExpressionValue(arr_b, "copyOf(this, size)");
        }
        return arr_b;
    }

    public final Map getPreferencesMap$datastore_preferences_core() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = 0;
        for(Object object0: this.a.entrySet()) {
            Object object1 = ((Map.Entry)object0).getValue();
            v += (object1 instanceof byte[] ? Arrays.hashCode(((byte[])object1)) : object1.hashCode());
        }
        return v;
    }

    public final void minusAssign(c c0) {
        A.checkNotNullParameter(c0, "key");
        this.checkNotFrozen$datastore_preferences_core();
        this.remove(c0);
    }

    public final void plusAssign(d d0) {
        A.checkNotNullParameter(d0, "pair");
        this.checkNotFrozen$datastore_preferences_core();
        this.putAll(new d[]{d0});
    }

    public final void plusAssign(e e0) {
        A.checkNotNullParameter(e0, "prefs");
        this.checkNotFrozen$datastore_preferences_core();
        Map map0 = e0.asMap();
        this.a.putAll(map0);
    }

    public final void putAll(d[] arr_d) {
        A.checkNotNullParameter(arr_d, "pairs");
        this.checkNotFrozen$datastore_preferences_core();
        for(int v = 0; v < arr_d.length; ++v) {
            d d0 = arr_d[v];
            this.setUnchecked$datastore_preferences_core(d0.getKey$datastore_preferences_core(), d0.getValue$datastore_preferences_core());
        }
    }

    public final Object remove(c c0) {
        A.checkNotNullParameter(c0, "key");
        this.checkNotFrozen$datastore_preferences_core();
        return this.a.remove(c0);
    }

    public final void set(c c0, Object object0) {
        A.checkNotNullParameter(c0, "key");
        this.setUnchecked$datastore_preferences_core(c0, object0);
    }

    public final void setUnchecked$datastore_preferences_core(c c0, Object object0) {
        A.checkNotNullParameter(c0, "key");
        this.checkNotFrozen$datastore_preferences_core();
        if(object0 == null) {
            this.remove(c0);
            return;
        }
        Map map0 = this.a;
        if(object0 instanceof Set) {
            map0.put(c0, a.immutableCopyOfSet(((Set)object0)));
            return;
        }
        if(object0 instanceof byte[]) {
            byte[] arr_b = Arrays.copyOf(((byte[])object0), ((byte[])object0).length);
            A.checkNotNullExpressionValue(arr_b, "copyOf(this, size)");
            map0.put(c0, arr_b);
            return;
        }
        map0.put(c0, object0);
    }

    @Override
    public String toString() {
        return s0.joinToString$default(this.a.entrySet(), ",\n", "{\n", "\n}", 0, null, androidx.datastore.preferences.core.MutablePreferences.toString.1.INSTANCE, 24, null);

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0016\u0010\u0003\u001A\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Landroidx/datastore/preferences/core/c;", "", "entry", "", "invoke", "(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.datastore.preferences.core.MutablePreferences.toString.1 extends Lambda implements l {
            public static final androidx.datastore.preferences.core.MutablePreferences.toString.1 INSTANCE;

            static {
                androidx.datastore.preferences.core.MutablePreferences.toString.1.INSTANCE = new androidx.datastore.preferences.core.MutablePreferences.toString.1();
            }

            public androidx.datastore.preferences.core.MutablePreferences.toString.1() {
                super(1);
            }

            public final CharSequence invoke(Map.Entry map$Entry0) {
                String s;
                A.checkNotNullParameter(map$Entry0, "entry");
                Object object0 = map$Entry0.getValue();
                if(object0 instanceof byte[]) {
                    s = b0.joinToString$default(((byte[])object0), ", ", "[", "]", 0, null, null, 56, null);
                    return "  " + ((c)map$Entry0.getKey()).getName() + " = " + s;
                }
                s = String.valueOf(map$Entry0.getValue());
                return "  " + ((c)map$Entry0.getKey()).getName() + " = " + s;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Map.Entry)object0));
            }
        }

    }
}

