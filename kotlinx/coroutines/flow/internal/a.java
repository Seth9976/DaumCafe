package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.e0;

public abstract class a {
    public c[] b;
    public int c;
    public int d;
    public w e;

    public a() {
        super();
    }

    public final c a() {
        w w0;
        c c0;
        __monitor_enter(this);
        try {
            c[] arr_c = this.b;
            if(arr_c == null) {
                arr_c = this.createSlotArray(2);
                this.b = arr_c;
            }
            else if(this.c >= arr_c.length) {
                Object[] arr_object = Arrays.copyOf(arr_c, arr_c.length * 2);
                A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
                this.b = (c[])arr_object;
                arr_c = (c[])arr_object;
            }
            int v = this.d;
            do {
                c0 = arr_c[v];
                if(c0 == null) {
                    c0 = this.createSlot();
                    arr_c[v] = c0;
                }
                ++v;
                v = v < arr_c.length ? v + 1 : 0;
                A.checkNotNull(c0, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
            }
            while(!c0.allocateLocked(this));
            this.d = v;
            ++this.c;
            w0 = this.e;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(w0 != null) {
            w0.increment(1);
        }
        return c0;
    }

    public final void b(c c0) {
        d[] arr_d;
        w w0;
        __monitor_enter(this);
        try {
            int v = this.c - 1;
            this.c = v;
            w0 = this.e;
            if(v == 0) {
                this.d = 0;
            }
            A.checkNotNull(c0, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
            arr_d = c0.freeLocked(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        for(int v1 = 0; v1 < arr_d.length; ++v1) {
            d d0 = arr_d[v1];
            if(d0 != null) {
                d0.resumeWith(L.INSTANCE);
            }
        }
        if(w0 != null) {
            w0.increment(-1);
        }
    }

    public abstract c createSlot();

    public abstract c[] createSlotArray(int arg1);

    public final e0 getSubscriptionCount() {
        w w0;
        __monitor_enter(this);
        try {
            w0 = this.e;
            if(w0 == null) {
                w0 = new w(this.c);
                this.e = w0;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return w0;
    }
}

