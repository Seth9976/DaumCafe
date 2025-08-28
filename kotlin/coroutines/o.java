package kotlin.coroutines;

import O7.c;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result.Failure;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;

public final class o implements c, d {
    public final d b;
    public static final AtomicReferenceFieldUpdater c;
    private volatile Object result;

    static {
        new n(null);
        o.c = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "result");
    }

    public o(d d0) {
        A.checkNotNullParameter(d0, "delegate");
        this(d0, CoroutineSingletons.UNDECIDED);
    }

    public o(d d0, Object object0) {
        A.checkNotNullParameter(d0, "delegate");
        super();
        this.b = d0;
        this.result = object0;
    }

    // 去混淆评级： 低(20)
    @Override  // O7.c
    public c getCallerFrame() {
        return this.b instanceof c ? ((c)this.b) : null;
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        return this.b.getContext();
    }

    public final Object getOrThrow() {
        Object object0 = this.result;
        CoroutineSingletons coroutineSingletons0 = CoroutineSingletons.UNDECIDED;
        if(object0 == coroutineSingletons0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = o.c;
            Object object1 = a.getCOROUTINE_SUSPENDED();
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, coroutineSingletons0, object1)) {
                    return a.getCOROUTINE_SUSPENDED();
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == coroutineSingletons0);
            object0 = this.result;
        }
        if(object0 == CoroutineSingletons.RESUMED) {
            return a.getCOROUTINE_SUSPENDED();
        }
        if(object0 instanceof Failure) {
            throw ((Failure)object0).exception;
        }
        return object0;
    }

    @Override  // O7.c
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        while(true) {
            Object object1 = this.result;
            CoroutineSingletons coroutineSingletons0 = CoroutineSingletons.UNDECIDED;
            if(object1 == coroutineSingletons0) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = o.c;
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, coroutineSingletons0, object0)) {
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == coroutineSingletons0);
            }
            else {
                if(object1 != a.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = o.c;
                Object object2 = a.getCOROUTINE_SUSPENDED();
                CoroutineSingletons coroutineSingletons1 = CoroutineSingletons.RESUMED;
                do {
                    if(atomicReferenceFieldUpdater1.compareAndSet(this, object2, coroutineSingletons1)) {
                        this.b.resumeWith(object0);
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater1.get(this) == object2);
            }
        }
        throw new IllegalStateException("Already resumed");
    }

    @Override
    public String toString() {
        return "SafeContinuation for " + this.b;
    }
}

