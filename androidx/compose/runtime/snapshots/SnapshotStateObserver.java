package androidx.compose.runtime.snapshots;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.T0;
import androidx.compose.runtime.c;
import androidx.compose.runtime.collection.e;
import androidx.compose.runtime.t;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.collections.G;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class SnapshotStateObserver {
    public static final int $stable = 8;
    public final l a;
    public final AtomicReference b;
    public boolean c;
    public final p d;
    public final l e;
    public final e f;
    public f g;
    public boolean h;
    public E i;
    public long j;

    public SnapshotStateObserver(l l0) {
        super();
        this.a = l0;
        this.b = new AtomicReference(null);
        this.d = new p() {
            {
                SnapshotStateObserver.this = snapshotStateObserver0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Set)object0), ((androidx.compose.runtime.snapshots.l)object1));
                return L.INSTANCE;
            }

            public final void invoke(Set set0, androidx.compose.runtime.snapshots.l l0) {
                SnapshotStateObserver.access$addChanges(SnapshotStateObserver.this, set0);
                if(SnapshotStateObserver.access$drainChanges(SnapshotStateObserver.this)) {
                    SnapshotStateObserver.access$sendNotifications(SnapshotStateObserver.this);
                }
            }
        };
        this.e = new l() {
            {
                SnapshotStateObserver.this = snapshotStateObserver0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(object0);
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
                if(!SnapshotStateObserver.access$isPaused$p(SnapshotStateObserver.this)) {
                    e e0 = SnapshotStateObserver.access$getObservedScopeMaps$p(SnapshotStateObserver.this);
                    __monitor_enter(e0);
                    try {
                        E e1 = SnapshotStateObserver.access$getCurrentMap$p(SnapshotStateObserver.this);
                        A.checkNotNull(e1);
                        e1.recordRead(object0);
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(e0);
                        throw throwable0;
                    }
                    __monitor_exit(e0);
                }
            }
        };
        this.f = new e(new E[16], 0);
        this.j = -1L;
    }

    public static final void access$addChanges(SnapshotStateObserver snapshotStateObserver0, Set set0) {
        Collection collection0;
        while(true) {
            AtomicReference atomicReference0 = snapshotStateObserver0.b;
            Object object0 = atomicReference0.get();
            if(object0 == null) {
                collection0 = set0;
            }
            else if(object0 instanceof Set) {
                collection0 = h0.listOf(new Set[]{object0, set0});
            }
            else {
                if(!(object0 instanceof List)) {
                    break;
                }
                collection0 = s0.plus(((Collection)object0), f0.listOf(set0));
            }
            do {
                if(atomicReference0.compareAndSet(object0, collection0)) {
                    return;
                }
            }
            while(atomicReference0.get() == object0);
        }
        t.composeRuntimeError("Unexpected notification");
        throw new KotlinNothingValueException();
    }

    public static final boolean access$drainChanges(SnapshotStateObserver snapshotStateObserver0) {
        Set set0;
        __monitor_enter(snapshotStateObserver0.f);
        __monitor_exit(snapshotStateObserver0.f);
        if(!snapshotStateObserver0.c) {
            boolean z = false;
            while(true) {
                AtomicReference atomicReference0 = snapshotStateObserver0.b;
                Object object0 = atomicReference0.get();
                Object object1 = null;
                if(object0 != null) {
                    if(object0 instanceof Set) {
                        set0 = (Set)object0;
                        goto label_19;
                    }
                    else {
                        if(object0 instanceof List) {
                            Set set1 = (Set)((List)object0).get(0);
                            if(((List)object0).size() == 2) {
                                object1 = ((List)object0).get(1);
                            }
                            else if(((List)object0).size() > 2) {
                                object1 = ((List)object0).subList(1, ((List)object0).size());
                            }
                            set0 = set1;
                            do {
                            label_19:
                                if(atomicReference0.compareAndSet(object0, object1)) {
                                    object1 = set0;
                                    goto label_26;
                                }
                            }
                            while(atomicReference0.get() == object0);
                            continue;
                        }
                        t.composeRuntimeError("Unexpected notification");
                        throw new KotlinNothingValueException();
                    }
                }
            label_26:
                if(object1 == null) {
                    return z;
                }
                e e0 = snapshotStateObserver0.f;
                __monitor_enter(e0);
                try {
                    e e1 = snapshotStateObserver0.f;
                    int v = e1.getSize();
                    if(v > 0) {
                        Object[] arr_object = e1.getContent();
                        for(int v1 = 0; true; ++v1) {
                            z = ((E)arr_object[v1]).recordInvalidation(((Set)object1)) || z;
                            if(v1 + 1 >= v) {
                                break;
                            }
                        }
                    }
                }
                catch(Throwable throwable0) {
                    __monitor_exit(e0);
                    throw throwable0;
                }
                __monitor_exit(e0);
            }
        }
        return false;
    }

    public static final E access$getCurrentMap$p(SnapshotStateObserver snapshotStateObserver0) {
        return snapshotStateObserver0.i;
    }

    public static final e access$getObservedScopeMaps$p(SnapshotStateObserver snapshotStateObserver0) {
        return snapshotStateObserver0.f;
    }

    public static final boolean access$getSendingNotifications$p(SnapshotStateObserver snapshotStateObserver0) {
        return snapshotStateObserver0.c;
    }

    public static final boolean access$isPaused$p(SnapshotStateObserver snapshotStateObserver0) {
        return snapshotStateObserver0.h;
    }

    public static final void access$sendNotifications(SnapshotStateObserver snapshotStateObserver0) {
        snapshotStateObserver0.getClass();
        SnapshotStateObserver.sendNotifications.1 snapshotStateObserver$sendNotifications$10 = new SnapshotStateObserver.sendNotifications.1(snapshotStateObserver0);
        snapshotStateObserver0.a.invoke(snapshotStateObserver$sendNotifications$10);
    }

    public static final void access$setSendingNotifications$p(SnapshotStateObserver snapshotStateObserver0, boolean z) {
        snapshotStateObserver0.c = z;
    }

    public final void clear() {
        e e0 = this.f;
        __monitor_enter(e0);
        try {
            e e1 = this.f;
            int v = e1.getSize();
            if(v > 0) {
                Object[] arr_object = e1.getContent();
                int v1 = 0;
                do {
                    ((E)arr_object[v1]).clear();
                    ++v1;
                }
                while(v1 < v);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
    }

    public final void clear(Object object0) {
        e e0 = this.f;
        __monitor_enter(e0);
        try {
            e e1 = this.f;
            int v = e1.getSize();
            int v2 = 0;
            for(int v1 = 0; v1 < v; ++v1) {
                E e2 = (E)e1.getContent()[v1];
                e2.clearScopeObservations(object0);
                if(!e2.hasScopeObservations()) {
                    ++v2;
                }
                else if(v2 > 0) {
                    e1.getContent()[v1 - v2] = e1.getContent()[v1];
                }
            }
            int v3 = v - v2;
            G.fill(e1.getContent(), null, v3, v);
            e1.setSize(v3);
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
    }

    public final void clearIf(l l0) {
        e e0 = this.f;
        __monitor_enter(e0);
        try {
            e e1 = this.f;
            int v = e1.getSize();
            int v2 = 0;
            for(int v1 = 0; v1 < v; ++v1) {
                E e2 = (E)e1.getContent()[v1];
                e2.removeScopeIf(l0);
                if(!e2.hasScopeObservations()) {
                    ++v2;
                }
                else if(v2 > 0) {
                    e1.getContent()[v1 - v2] = e1.getContent()[v1];
                }
            }
            int v3 = v - v2;
            G.fill(e1.getContent(), null, v3, v);
            e1.setSize(v3);
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
    }

    public final void notifyChanges(Set set0, androidx.compose.runtime.snapshots.l l0) {
        this.d.invoke(set0, l0);
    }

    public final void observeReads(Object object0, l l0, a a0) {
        E e2;
        Object object2;
        Object object1;
        e e0 = this.f;
        __monitor_enter(e0);
        try {
            e e1 = this.f;
            int v = e1.getSize();
            if(v > 0) {
                Object[] arr_object = e1.getContent();
                int v1 = 0;
                do {
                    object1 = arr_object[v1];
                    if(((E)object1).getOnChanged() == l0) {
                        goto label_12;
                    }
                    ++v1;
                }
                while(v1 < v);
                goto label_14;
            label_12:
                object2 = object1;
            }
            else {
            label_14:
                object2 = null;
            }
            e2 = (E)object2;
            if(e2 == null) {
                A.checkNotNull(l0, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                e2 = new E(((l)M.beforeCheckcastToFunctionOfArity(l0, 1)));
                e1.add(e2);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
        boolean z = this.h;
        E e3 = this.i;
        long v2 = this.j;
        if(v2 != -1L && v2 != c.currentThreadId()) {
            T0.throwIllegalArgumentException(("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + v2 + "), currentThread={id=" + c.currentThreadId() + ", name=" + c.currentThreadName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread."));
        }
        try {
            this.h = false;
            this.i = e2;
            this.j = c.currentThreadId();
            e2.observe(object0, this.e, a0);
            this.i = e3;
            this.h = z;
            this.j = v2;
        }
        catch(Throwable throwable1) {
            this.i = e3;
            this.h = z;
            this.j = v2;
            throw throwable1;
        }
    }

    public final void start() {
        this.g = androidx.compose.runtime.snapshots.l.Companion.registerApplyObserver(this.d);
    }

    public final void stop() {
        f f0 = this.g;
        if(f0 != null) {
            f0.dispose();
        }
    }

    @kotlin.f
    public final void withNoObservations(a a0) {
        boolean z;
        try {
            z = this.h;
            this.h = true;
            a0.invoke();
            this.h = z;
        }
        catch(Throwable throwable0) {
            this.h = z;
            throw throwable0;
        }
    }
}

