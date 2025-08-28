package be;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class a {
    public final String a;
    public final boolean b;
    public f c;
    public long d;

    public a(String s, boolean z) {
        A.checkNotNullParameter(s, "name");
        super();
        this.a = s;
        this.b = z;
        this.d = -1L;
    }

    public a(String s, boolean z, int v, s s1) {
        if((v & 2) != 0) {
            z = true;
        }
        this(s, z);
    }

    public final boolean getCancelable() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }

    public final long getNextExecuteNanoTime$okhttp() {
        return this.d;
    }

    public final f getQueue$okhttp() {
        return this.c;
    }

    public final void initQueue$okhttp(f f0) {
        A.checkNotNullParameter(f0, "queue");
        f f1 = this.c;
        if(f1 == f0) {
            return;
        }
        if(f1 != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.c = f0;
    }

    public abstract long runOnce();

    public final void setNextExecuteNanoTime$okhttp(long v) {
        this.d = v;
    }

    public final void setQueue$okhttp(f f0) {
        this.c = f0;
    }

    @Override
    public String toString() {
        return this.a;
    }
}

