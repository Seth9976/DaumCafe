package com.google.common.base;

import B.e;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

class Suppliers.ExpiringMemoizingSupplier implements E0, Serializable {
    final E0 delegate;
    final long durationNanos;
    volatile transient long expirationNanos;
    private static final long serialVersionUID;
    volatile transient Object value;

    public Suppliers.ExpiringMemoizingSupplier(E0 e00, long v, TimeUnit timeUnit0) {
        super();
        this.delegate = (E0)j0.checkNotNull(e00);
        this.durationNanos = timeUnit0.toNanos(v);
        j0.checkArgument(v > 0L, "duration (%s %s) must be > 0", v, timeUnit0);
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        Object object0;
        long v = this.expirationNanos;
        long v1 = System.nanoTime();
        if(v == 0L || v1 - v >= 0L) {
            __monitor_enter(this);
            try {
                if(v == this.expirationNanos) {
                    object0 = this.delegate.get();
                    this.value = object0;
                    this.expirationNanos = v1 + this.durationNanos == 0L ? 1L : v1 + this.durationNanos;
                    goto label_12;
                }
                goto label_14;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_12:
            __monitor_exit(this);
            return object0;
        label_14:
            __monitor_exit(this);
        }
        return this.value;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.delegate);
        StringBuilder stringBuilder0 = new StringBuilder(s.length() + 62);
        stringBuilder0.append("Suppliers.memoizeWithExpiration(");
        stringBuilder0.append(s);
        stringBuilder0.append(", ");
        return e.n(this.durationNanos, ", NANOS)", stringBuilder0);
    }
}

