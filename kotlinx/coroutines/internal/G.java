package kotlinx.coroutines.internal;

import U7.a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;

public abstract class g {
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;
    public static final AtomicReferenceFieldUpdater b;
    public static final AtomicReferenceFieldUpdater c;

    static {
        g.b = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_next$volatile");
        g.c = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_prev$volatile");
    }

    public g(g g0) {
        super();
        this._prev$volatile = g0;
    }

    public static final Object access$getNextOrClosed(g g0) {
        g0.getClass();
        return g.b.get(g0);
    }

    public final void cleanPrev() {
        g.c.set(this, null);
    }

    public final g getNext() {
        Object object0 = g.access$getNextOrClosed(this);
        return object0 == f.access$getCLOSED$p() ? null : ((g)object0);
    }

    public final g getPrev() {
        return (g)g.c.get(this);
    }

    public abstract boolean isRemoved();

    public final boolean isTail() {
        return this.getNext() == null;
    }

    public final boolean markAsClosed() {
        N n0 = f.access$getCLOSED$p();
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = g.b;
            if(atomicReferenceFieldUpdater0.compareAndSet(this, null, n0)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(this) == null);
        return false;
    }

    public final g nextOrIfClosed(a a0) {
        Object object0 = g.access$getNextOrClosed(this);
        if(object0 != f.access$getCLOSED$p()) {
            return (g)object0;
        }
        a0.invoke();
        throw new KotlinNothingValueException();
    }

    public final void remove() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0;
        if(this.isTail()) {
            return;
        }
        do {
            g g0;
            for(g0 = this.getPrev(); true; g0 = (g)atomicReferenceFieldUpdater0.get(g0)) {
                atomicReferenceFieldUpdater0 = g.c;
                if(g0 == null || !g0.isRemoved()) {
                    break;
                }
            }
            g g1 = this.getNext();
            A.checkNotNull(g1);
            while(g1.isRemoved()) {
                g g2 = g1.getNext();
                if(g2 == null) {
                    break;
                }
                g1 = g2;
            }
            while(true) {
                Object object0 = atomicReferenceFieldUpdater0.get(g1);
                g g3 = ((g)object0) == null ? null : g0;
            label_16:
                if(atomicReferenceFieldUpdater0.compareAndSet(g1, object0, g3)) {
                    break;
                }
                if(atomicReferenceFieldUpdater0.get(g1) != object0) {
                    continue;
                }
                if(false) {
                    break;
                }
                goto label_16;
            }
            if(g0 != null) {
                g.b.set(g0, g1);
            }
        }
        while(g1.isRemoved() && !g1.isTail() || g0 != null && g0.isRemoved());
    }

    public final boolean trySetNext(g g0) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = g.b;
            if(atomicReferenceFieldUpdater0.compareAndSet(this, null, g0)) {
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(this) == null);
        return false;
    }
}

