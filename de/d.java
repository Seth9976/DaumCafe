package de;

import okio.A;
import okio.e0;
import okio.j0;
import okio.l;

public final class d implements e0 {
    public final A b;
    public boolean c;
    public final j d;

    public d(j j0) {
        this.d = j0;
        super();
        this.b = new A(j.access$getSink$p(j0).timeout());
    }

    @Override  // okio.e0
    public void close() {
        __monitor_enter(this);
        try {
            if(!this.c) {
                this.c = true;
                j.access$getSink$p(this.d).writeUtf8("0\r\n\r\n");
                j.access$detachTimeout(this.d, this.b);
                j.access$setState$p(this.d, 3);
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
        return;
    label_12:
        __monitor_exit(this);
    }

    @Override  // okio.e0
    public void flush() {
        __monitor_enter(this);
        try {
            if(!this.c) {
                j.access$getSink$p(this.d).flush();
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_7:
        __monitor_exit(this);
        return;
    label_9:
        __monitor_exit(this);
    }

    @Override  // okio.e0
    public j0 timeout() {
        return this.b;
    }

    @Override  // okio.e0
    public void write(l l0, long v) {
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "source");
        if(this.c) {
            throw new IllegalStateException("closed");
        }
        if(v == 0L) {
            return;
        }
        j.access$getSink$p(this.d).writeHexadecimalUnsignedLong(v);
        j.access$getSink$p(this.d).writeUtf8("\r\n");
        j.access$getSink$p(this.d).write(l0, v);
        j.access$getSink$p(this.d).writeUtf8("\r\n");
    }
}

