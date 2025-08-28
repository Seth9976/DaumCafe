package androidx.work.impl;

import androidx.work.impl.model.K;
import androidx.work.impl.model.q0;
import androidx.work.impl.model.w;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class y {
    public final Object a;
    public final LinkedHashMap b;

    public y() {
        super();
        this.a = new Object();
        this.b = new LinkedHashMap();
    }

    public final boolean contains(w w0) {
        boolean z;
        A.checkNotNullParameter(w0, "id");
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            z = this.b.containsKey(w0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z;
    }

    public final x remove(K k0) {
        A.checkNotNullParameter(k0, "spec");
        return this.remove(q0.generationalId(k0));
    }

    public final x remove(w w0) {
        x x0;
        A.checkNotNullParameter(w0, "id");
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            x0 = (x)this.b.remove(w0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return x0;
    }

    public final List remove(String s) {
        List list0;
        A.checkNotNullParameter(s, "workSpecId");
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            LinkedHashMap linkedHashMap0 = new LinkedHashMap();
            for(Object object1: this.b.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object1;
                if(A.areEqual(((w)map$Entry0.getKey()).getWorkSpecId(), s)) {
                    linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
                }
            }
            for(Object object2: linkedHashMap0.keySet()) {
                this.b.remove(((w)object2));
            }
            list0 = s0.toList(linkedHashMap0.values());
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return list0;
    }

    public final x tokenFor(K k0) {
        A.checkNotNullParameter(k0, "spec");
        return this.tokenFor(q0.generationalId(k0));
    }

    public final x tokenFor(w w0) {
        x x0;
        A.checkNotNullParameter(w0, "id");
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            LinkedHashMap linkedHashMap0 = this.b;
            Object object1 = linkedHashMap0.get(w0);
            if(object1 == null) {
                object1 = new x(w0);
                linkedHashMap0.put(w0, object1);
            }
            x0 = (x)object1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return x0;
    }
}

