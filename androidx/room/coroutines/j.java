package androidx.room.coroutines;

import B1.b;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import kotlinx.coroutines.selects.i;
import kotlinx.coroutines.sync.MutexKt;

public final class j implements b, kotlinx.coroutines.sync.b {
    public final b b;
    public final kotlinx.coroutines.sync.b c;
    public m d;
    public Throwable e;

    public j(b b0, kotlinx.coroutines.sync.b b1) {
        A.checkNotNullParameter(b0, "delegate");
        A.checkNotNullParameter(b1, "lock");
        super();
        this.b = b0;
        this.c = b1;
    }

    public j(b b0, kotlinx.coroutines.sync.b b1, int v, s s0) {
        if((v & 2) != 0) {
            b1 = MutexKt.Mutex$default(false, 1, null);
        }
        this(b0, b1);
    }

    @Override  // B1.b
    public void close() {
        this.b.close();
    }

    public final void dump(StringBuilder stringBuilder0) {
        A.checkNotNullParameter(stringBuilder0, "builder");
        if(this.d == null && this.e == null) {
            stringBuilder0.append("\t\tStatus: Free connection");
            stringBuilder0.append('\n');
            return;
        }
        stringBuilder0.append("\t\tStatus: Acquired connection");
        stringBuilder0.append('\n');
        m m0 = this.d;
        if(m0 != null) {
            stringBuilder0.append("\t\tCoroutine: " + m0);
            stringBuilder0.append('\n');
        }
        Throwable throwable0 = this.e;
        if(throwable0 != null) {
            stringBuilder0.append("\t\tAcquired:");
            stringBuilder0.append('\n');
            for(Object object0: s0.drop(T.lines(g.stackTraceToString(throwable0)), 1)) {
                stringBuilder0.append("\t\t" + ((String)object0));
                stringBuilder0.append('\n');
            }
        }
    }

    @Override  // kotlinx.coroutines.sync.b
    public i getOnLock() {
        return this.c.getOnLock();
    }

    @Override  // kotlinx.coroutines.sync.b
    public boolean holdsLock(Object object0) {
        A.checkNotNullParameter(object0, "owner");
        return this.c.holdsLock(object0);
    }

    @Override  // kotlinx.coroutines.sync.b
    public boolean isLocked() {
        return this.c.isLocked();
    }

    @Override  // kotlinx.coroutines.sync.b
    public Object lock(Object object0, d d0) {
        return this.c.lock(object0, d0);
    }

    public final j markAcquired(m m0) {
        A.checkNotNullParameter(m0, "context");
        this.d = m0;
        this.e = new Throwable();
        return this;
    }

    public final j markReleased() {
        this.d = null;
        this.e = null;
        return this;
    }

    @Override  // B1.b
    public B1.d prepare(String s) {
        A.checkNotNullParameter(s, "sql");
        return this.b.prepare(s);
    }

    @Override
    public String toString() {
        return this.b.toString();
    }

    @Override  // kotlinx.coroutines.sync.b
    public boolean tryLock(Object object0) {
        return this.c.tryLock(object0);
    }

    @Override  // kotlinx.coroutines.sync.b
    public void unlock(Object object0) {
        this.c.unlock(object0);
    }
}

