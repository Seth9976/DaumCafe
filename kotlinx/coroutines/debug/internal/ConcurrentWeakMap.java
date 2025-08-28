package kotlinx.coroutines.debug.internal;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class ConcurrentWeakMap extends p {
    private volatile int _size$volatile;
    public final ReferenceQueue b;
    public static final AtomicIntegerFieldUpdater c;
    private volatile Object core$volatile;
    public static final AtomicReferenceFieldUpdater d;

    static {
        ConcurrentWeakMap.c = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size$volatile");
        ConcurrentWeakMap.d = AtomicReferenceFieldUpdater.newUpdater(ConcurrentWeakMap.class, Object.class, "core$volatile");
    }

    public ConcurrentWeakMap() {
        this(false, 1, null);
    }

    public ConcurrentWeakMap(boolean z) {
        super();
        this.core$volatile = new c(this, 16);
        this.b = z ? new ReferenceQueue() : null;
    }

    public ConcurrentWeakMap(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
        }
        this(z);
    }

    public final Object a(Object object0, Object object1) {
        __monitor_enter(this);
        try {
            c c0 = (c)ConcurrentWeakMap.d.get(this);
            Object object2;
            while((object2 = c.putImpl$default(c0, object0, object1, null, 4, null)) == f.access$getREHASH$p()) {
                c0 = c0.rehash();
                ConcurrentWeakMap.d.set(this, c0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return object2;
    }

    public static final void access$decrementSize(ConcurrentWeakMap concurrentWeakMap0) {
        concurrentWeakMap0.getClass();
        ConcurrentWeakMap.c.decrementAndGet(concurrentWeakMap0);
    }

    @Override
    public void clear() {
        for(Object object0: this.keySet()) {
            this.remove(object0);
        }
    }

    @Override
    public Object get(Object object0) {
        return object0 == null ? null : ((c)ConcurrentWeakMap.d.get(this)).getImpl(object0);
    }

    @Override  // kotlin.collections.p
    public Set getEntries() {
        return new e(this, kotlinx.coroutines.debug.internal.ConcurrentWeakMap.entries.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\'\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0000\u001A\u000E\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0004\"\b\b\u0001\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001A\u0002H\u00022\u0006\u0010\u0006\u001A\u0002H\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "K", "V", "", "k", "v", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map$Entry;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.debug.internal.ConcurrentWeakMap.entries.1 extends Lambda implements U7.p {
            public static final kotlinx.coroutines.debug.internal.ConcurrentWeakMap.entries.1 INSTANCE;

            static {
                kotlinx.coroutines.debug.internal.ConcurrentWeakMap.entries.1.INSTANCE = new kotlinx.coroutines.debug.internal.ConcurrentWeakMap.entries.1();
            }

            public kotlinx.coroutines.debug.internal.ConcurrentWeakMap.entries.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, object1);
            }

            public final Map.Entry invoke(Object object0, Object object1) {
                return new d(object0, object1);
            }
        }

    }

    @Override  // kotlin.collections.p
    public Set getKeys() {
        return new e(this, kotlinx.coroutines.debug.internal.ConcurrentWeakMap.keys.1.INSTANCE);

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0010\u0000\u001A\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001A\u0002H\u00012\u0006\u0010\u0005\u001A\u0002H\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "K", "", "V", "k", "<anonymous parameter 1>", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.debug.internal.ConcurrentWeakMap.keys.1 extends Lambda implements U7.p {
            public static final kotlinx.coroutines.debug.internal.ConcurrentWeakMap.keys.1 INSTANCE;

            static {
                kotlinx.coroutines.debug.internal.ConcurrentWeakMap.keys.1.INSTANCE = new kotlinx.coroutines.debug.internal.ConcurrentWeakMap.keys.1();
            }

            public kotlinx.coroutines.debug.internal.ConcurrentWeakMap.keys.1() {
                super(2);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return object0;
            }
        }

    }

    @Override  // kotlin.collections.p
    public int getSize() {
        return ConcurrentWeakMap.c.get(this);
    }

    @Override  // kotlin.collections.p
    public Object put(Object object0, Object object1) {
        Object object2 = c.putImpl$default(((c)ConcurrentWeakMap.d.get(this)), object0, object1, null, 4, null);
        if(object2 == f.access$getREHASH$p()) {
            object2 = this.a(object0, object1);
        }
        if(object2 == null) {
            ConcurrentWeakMap.c.incrementAndGet(this);
        }
        return object2;
    }

    @Override
    public Object remove(Object object0) {
        if(object0 == null) {
            return null;
        }
        Object object1 = c.putImpl$default(((c)ConcurrentWeakMap.d.get(this)), object0, null, null, 4, null);
        if(object1 == f.access$getREHASH$p()) {
            object1 = this.a(object0, null);
        }
        if(object1 != null) {
            ConcurrentWeakMap.c.decrementAndGet(this);
        }
        return object1;
    }

    public final void runWeakRefQueueCleaningLoopUntilInterrupted() {
        ReferenceQueue referenceQueue0 = this.b;
        if(referenceQueue0 != null) {
            try {
                while(true) {
                    Reference reference0 = referenceQueue0.remove();
                    A.checkNotNull(reference0, "null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
                    ((c)ConcurrentWeakMap.d.get(this)).cleanWeakRef(((n)reference0));
                }
            }
            catch(InterruptedException unused_ex) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        throw new IllegalStateException("Must be created with weakRefQueue = true");
    }
}

