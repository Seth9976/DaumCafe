package e0;

import U7.a;
import androidx.compose.ui.text.platform.s;
import androidx.compose.ui.text.platform.t;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class b {
    public static final int $stable = 8;
    public final t a;
    public final HashMap b;
    public final LinkedHashSet c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public b(int v) {
        super();
        this.a = s.createSynchronizedObject();
        if(v <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.e = v;
        this.b = new HashMap(0, 0.75f);
        this.c = new LinkedHashSet();
    }

    public final int createCount() {
        t t0 = this.a;
        __monitor_enter(t0);
        __monitor_exit(t0);
        return 0;
    }

    public final void evictAll() {
        this.trimToSize(-1);
    }

    public final int evictionCount() {
        t t0 = this.a;
        __monitor_enter(t0);
        __monitor_exit(t0);
        return this.g;
    }

    public final Object get(Object object0) {
        Object object1;
        t t0 = this.a;
        __monitor_enter(t0);
        try {
            object1 = this.b.get(object0);
            if(object1 != null) {
                this.c.remove(object0);
                this.c.add(object0);
                ++this.h;
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
    label_7:
        __monitor_exit(t0);
        return object1;
        try {
        label_9:
            ++this.i;
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        return null;
    }

    public final int hitCount() {
        t t0 = this.a;
        __monitor_enter(t0);
        __monitor_exit(t0);
        return this.h;
    }

    public final int maxSize() {
        t t0 = this.a;
        __monitor_enter(t0);
        __monitor_exit(t0);
        return this.e;
    }

    public final int missCount() {
        t t0 = this.a;
        __monitor_enter(t0);
        __monitor_exit(t0);
        return this.i;
    }

    public final Object put(Object object0, Object object1) {
        Object object2;
        if(object0 == null || object1 == null) {
            throw null;
        }
        t t0 = this.a;
        __monitor_enter(t0);
        try {
            ++this.f;
            this.d = this.size() + 1;
            object2 = this.b.put(object0, object1);
            if(object2 != null) {
                this.d = this.size() - 1;
            }
            if(this.c.contains(object0)) {
                this.c.remove(object0);
            }
            this.c.add(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        this.trimToSize(this.e);
        return object2;
    }

    public final int putCount() {
        t t0 = this.a;
        __monitor_enter(t0);
        __monitor_exit(t0);
        return this.f;
    }

    public final Object remove(Object object0) {
        Object object1;
        object0.getClass();
        t t0 = this.a;
        __monitor_enter(t0);
        try {
            object1 = this.b.remove(object0);
            this.c.remove(object0);
            if(object1 != null) {
                this.d = this.size() - 1;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        return object1;
    }

    public void resize(int v) {
        if(v <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        __monitor_enter(this.a);
        this.e = v;
        __monitor_exit(this.a);
        this.trimToSize(v);
    }

    public final int size() {
        t t0 = this.a;
        __monitor_enter(t0);
        __monitor_exit(t0);
        return this.d;
    }

    public final Map snapshot() {
        Map map0;
        t t0 = this.a;
        __monitor_enter(t0);
        try {
            map0 = new LinkedHashMap();
            for(Object object0: this.c) {
                Object object1 = this.b.get(object0);
                A.checkNotNull(object1);
                ((AbstractMap)map0).put(object0, object1);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        return map0;
    }

    public final Object synchronizedValue$ui_text_release(a a0) {
        Object object0;
        t t0 = this.a;
        __monitor_enter(t0);
        try {
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        return object0;
    }

    @Override
    public String toString() {
        int v2;
        t t0 = this.a;
        __monitor_enter(t0);
        try {
            int v = this.h;
            int v1 = this.i + v;
            v2 = v1 == 0 ? 0 : v * 100 / v1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        return "LruCache[maxSize=" + this.e + ",hits=" + this.h + ",misses=" + this.i + ",hitRate=" + v2 + "%]";
    }

    public void trimToSize(int v) {
        Object object1;
        Object object0;
        while(true) {
            t t0 = this.a;
            __monitor_enter(t0);
            try {
                if(this.size() < 0 || this.b.isEmpty() && this.size() != 0 || this.b.isEmpty() != this.c.isEmpty()) {
                    throw new IllegalStateException("map/keySet size inconsistency");
                }
                if(this.size() <= v || this.b.isEmpty()) {
                    object0 = null;
                    object1 = null;
                }
                else {
                    object0 = s0.first(this.c);
                    object1 = this.b.get(object0);
                    if(object1 == null) {
                        throw new IllegalStateException("inconsistent state");
                    }
                    M.asMutableMap(this.b).remove(object0);
                    M.asMutableCollection(this.c).remove(object0);
                    A.checkNotNull(object0);
                    A.checkNotNull(object1);
                    this.d = this.size() - 1;
                    ++this.g;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(t0);
                throw throwable0;
            }
            __monitor_exit(t0);
            if(object0 == null && object1 == null) {
                return;
            }
            A.checkNotNull(object0);
            A.checkNotNull(object1);
        }
    }
}

