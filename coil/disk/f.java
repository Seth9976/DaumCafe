package coil.disk;

import coil.util.e;
import kotlin.jvm.internal.A;
import okio.V;

public final class f {
    public final g a;
    public boolean b;
    public final boolean[] c;
    public final j d;

    public f(j j0, g g0) {
        this.d = j0;
        super();
        this.a = g0;
        this.c = new boolean[j.access$getValueCount$p(j0)];
    }

    public final void a(boolean z) {
        j j0 = this.d;
        __monitor_enter(j0);
        try {
            if(this.b) {
                throw new IllegalStateException("editor is closed");
            }
            if(A.areEqual(this.a.getCurrentEditor(), this)) {
                j.access$completeEdit(j0, this, z);
            }
            this.b = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(j0);
            throw throwable0;
        }
        __monitor_exit(j0);
    }

    public final void abort() {
        this.a(false);
    }

    public final void commit() {
        this.a(true);
    }

    public final h commitAndGet() {
        h h0;
        j j0 = this.d;
        __monitor_enter(j0);
        try {
            this.commit();
            h0 = j0.get(this.a.getKey());
        }
        catch(Throwable throwable0) {
            __monitor_exit(j0);
            throw throwable0;
        }
        __monitor_exit(j0);
        return h0;
    }

    public final void detach() {
        g g0 = this.a;
        if(A.areEqual(g0.getCurrentEditor(), this)) {
            g0.setZombie(true);
        }
    }

    public final V file(int v) {
        V v1;
        j j0 = this.d;
        __monitor_enter(j0);
        try {
            if(this.b) {
                throw new IllegalStateException("editor is closed");
            }
            this.c[v] = true;
            Object object0 = this.a.getDirtyFiles().get(v);
            e.createFile(j.access$getFileSystem$p(j0), ((V)object0));
            v1 = (V)object0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(j0);
            throw throwable0;
        }
        __monitor_exit(j0);
        return v1;
    }

    public final g getEntry() {
        return this.a;
    }

    public final boolean[] getWritten() {
        return this.c;
    }
}

