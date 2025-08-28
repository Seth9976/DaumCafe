package t4;

import android.os.Looper;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import u4.s;

public final class o {
    public final Set a;

    public o() {
        super();
        this.a = Collections.newSetFromMap(new WeakHashMap());
    }

    public static n createListenerHolder(Object object0, Looper looper0, String s) {
        s.checkNotNull(object0, "Listener must not be null");
        s.checkNotNull(looper0, "Looper must not be null");
        s.checkNotNull(s, "Listener type must not be null");
        return new n(object0, looper0, s);
    }

    public static n createListenerHolder(Object object0, Executor executor0, String s) {
        s.checkNotNull(object0, "Listener must not be null");
        s.checkNotNull(executor0, "Executor must not be null");
        s.checkNotNull(s, "Listener type must not be null");
        return new n(object0, executor0, s);
    }

    public static l createListenerKey(Object object0, String s) {
        s.checkNotNull(object0, "Listener must not be null");
        s.checkNotNull(s, "Listener type must not be null");
        s.checkNotEmpty(s, "Listener type must not be empty");
        return new l(object0, s);
    }

    public final n zaa(Object object0, Looper looper0, String s) {
        n n0 = o.createListenerHolder(object0, looper0, "NO_TYPE");
        this.a.add(n0);
        return n0;
    }

    public final void zab() {
        Set set0 = this.a;
        for(Object object0: set0) {
            ((n)object0).clear();
        }
        set0.clear();
    }
}

