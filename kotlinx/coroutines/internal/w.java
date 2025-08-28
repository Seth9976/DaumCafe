package kotlinx.coroutines.internal;

import U7.l;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s0;

public class W {
    private volatile int _size$volatile;
    public X[] a;
    public static final AtomicIntegerFieldUpdater b;

    static {
        W.b = AtomicIntegerFieldUpdater.newUpdater(W.class, "_size$volatile");
    }

    public W() {
        super();
    }

    public final void a(int v) {
        while(true) {
            if(v <= 0) {
                return;
            }
            X[] arr_x = this.a;
            A.checkNotNull(arr_x);
            int v1 = (v - 1) / 2;
            X x0 = arr_x[v1];
            A.checkNotNull(x0);
            X x1 = arr_x[v];
            A.checkNotNull(x1);
            if(((Comparable)x0).compareTo(x1) <= 0) {
                return;
            }
            this.b(v, v1);
            v = v1;
        }
    }

    public final void addImpl(X x0) {
        ((s0)x0).setHeap(this);
        X[] arr_x = this.a;
        if(arr_x == null) {
            arr_x = new X[4];
            this.a = arr_x;
        }
        else if(this.getSize() >= arr_x.length) {
            Object[] arr_object = Arrays.copyOf(arr_x, this.getSize() * 2);
            A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
            arr_x = (X[])arr_object;
            this.a = arr_x;
        }
        int v = this.getSize();
        W.b.set(this, v + 1);
        arr_x[v] = (s0)x0;
        ((s0)x0).setIndex(v);
        this.a(v);
    }

    public final void addLast(X x0) {
        __monitor_enter(this);
        try {
            this.addImpl(x0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final boolean addLastIf(X x0, l l0) {
        boolean z;
        __monitor_enter(this);
        try {
            if(((Boolean)l0.invoke(this.firstImpl())).booleanValue()) {
                this.addImpl(x0);
                z = true;
            }
            else {
                z = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z;
    }

    public final void b(int v, int v1) {
        X[] arr_x = this.a;
        A.checkNotNull(arr_x);
        X x0 = arr_x[v1];
        A.checkNotNull(x0);
        X x1 = arr_x[v];
        A.checkNotNull(x1);
        arr_x[v] = x0;
        arr_x[v1] = x1;
        ((s0)x0).setIndex(v);
        ((s0)x1).setIndex(v1);
    }

    public final X find(l l0) {
        X x0;
        int v1;
        __monitor_enter(this);
        try {
            int v = this.getSize();
            v1 = 0;
            while(true) {
                x0 = null;
                if(v1 >= v) {
                    goto label_16;
                }
                X[] arr_x = this.a;
                if(arr_x != null) {
                    x0 = arr_x[v1];
                }
                A.checkNotNull(x0);
                if(((Boolean)l0.invoke(x0)).booleanValue()) {
                    goto label_16;
                }
                ++v1;
            }
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(this);
        throw throwable0;
    label_16:
        __monitor_exit(this);
        return x0;
    }

    public final X firstImpl() {
        return this.a == null ? null : this.a[0];
    }

    public final int getSize() {
        return W.b.get(this);
    }

    public final boolean isEmpty() {
        return this.getSize() == 0;
    }

    public final X peek() {
        X x0;
        __monitor_enter(this);
        try {
            x0 = this.firstImpl();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return x0;
    }

    public final boolean remove(X x0) {
        boolean z;
        __monitor_enter(this);
        try {
            if(((s0)x0).getHeap() == null) {
                z = false;
            }
            else {
                this.removeAtImpl(((s0)x0).getIndex());
                z = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z;
    }

    public final X removeAtImpl(int v) {
        X[] arr_x = this.a;
        A.checkNotNull(arr_x);
        int v1 = this.getSize();
        W.b.set(this, v1 - 1);
        if(v < this.getSize()) {
            this.b(v, this.getSize());
            int v2 = (v - 1) / 2;
            if(v > 0) {
                X x0 = arr_x[v];
                A.checkNotNull(x0);
                X x1 = arr_x[v2];
                A.checkNotNull(x1);
                if(((Comparable)x0).compareTo(x1) < 0) {
                    this.b(v, v2);
                    this.a(v2);
                    goto label_38;
                }
                goto label_16;
            }
            else {
                while(true) {
                label_16:
                    int v3 = v * 2 + 1;
                    if(v3 >= this.getSize()) {
                        break;
                    }
                    X[] arr_x1 = this.a;
                    A.checkNotNull(arr_x1);
                    int v4 = v * 2 + 2;
                    if(v4 < this.getSize()) {
                        X x2 = arr_x1[v4];
                        A.checkNotNull(x2);
                        X x3 = arr_x1[v3];
                        A.checkNotNull(x3);
                        if(((Comparable)x2).compareTo(x3) >= 0) {
                            v4 = v3;
                        }
                    }
                    else {
                        v4 = v3;
                    }
                    X x4 = arr_x1[v];
                    A.checkNotNull(x4);
                    X x5 = arr_x1[v4];
                    A.checkNotNull(x5);
                    if(((Comparable)x4).compareTo(x5) <= 0) {
                        break;
                    }
                    this.b(v, v4);
                    v = v4;
                }
            }
        }
    label_38:
        X x6 = arr_x[this.getSize()];
        A.checkNotNull(x6);
        ((s0)x6).setHeap(null);
        ((s0)x6).setIndex(-1);
        arr_x[this.getSize()] = null;
        return (s0)x6;
    }

    public final X removeFirstIf(l l0) {
        X x0;
        __monitor_enter(this);
        try {
            x0 = null;
            X x1 = this.firstImpl();
            if(x1 != null) {
                if(((Boolean)l0.invoke(x1)).booleanValue()) {
                    x0 = this.removeAtImpl(0);
                }
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return x0;
    label_12:
        __monitor_exit(this);
        return null;
    }

    public final X removeFirstOrNull() {
        X x0;
        __monitor_enter(this);
        try {
            x0 = this.getSize() > 0 ? this.removeAtImpl(0) : null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return x0;
    }
}

