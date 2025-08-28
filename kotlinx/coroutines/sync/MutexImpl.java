package kotlinx.coroutines.sync;

import O7.f;
import U7.l;
import U7.q;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.M;
import kotlinx.coroutines.Y;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.s;
import kotlinx.coroutines.selects.i;
import kotlinx.coroutines.selects.j;
import kotlinx.coroutines.selects.n;
import kotlinx.coroutines.selects.o;
import kotlinx.coroutines.u;

public final class MutexImpl extends SemaphoreImpl implements b {
    public final q i;
    public static final AtomicReferenceFieldUpdater j;
    private volatile Object owner$volatile;

    static {
        MutexImpl.j = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "owner$volatile");
    }

    public MutexImpl(boolean z) {
        super(1, ((int)z));
        this.owner$volatile = z ? null : MutexKt.access$getNO_OWNER$p();
        this.i = new q() {
            {
                MutexImpl.this = mutexImpl0;
                super(3);
            }

            public final l invoke(n n0, Object object0, Object object1) {
                return new l(object0) {
                    final Object $owner;

                    {
                        MutexImpl.this = mutexImpl0;
                        this.$owner = object0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Throwable)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Throwable throwable0) {
                        MutexImpl.this.unlock(this.$owner);
                    }
                };
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((n)object0), object1, object2);
            }
        };
    }

    public static final Object access$lockSuspend(MutexImpl mutexImpl0, Object object0, d d0) {
        return mutexImpl0.c(object0, d0);
    }

    public final Object c(Object object0, d d0) {
        s s0 = u.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0));
        try {
            MutexImpl.CancellableContinuationWithOwner mutexImpl$CancellableContinuationWithOwner0 = new MutexImpl.CancellableContinuationWithOwner(this, s0, object0);
            while(true) {
                do {
                label_2:
                    int v = SemaphoreImpl.h.getAndDecrement(this);
                }
                while(v > this.b);
                if(v > 0) {
                    mutexImpl$CancellableContinuationWithOwner0.resume(L.INSTANCE, this.c);
                    goto label_14;
                }
                A.checkNotNull(mutexImpl$CancellableContinuationWithOwner0, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
                if(this.b(mutexImpl$CancellableContinuationWithOwner0)) {
                    goto label_14;
                }
            }
        }
        catch(Throwable throwable0) {
            s0.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw throwable0;
        }
        goto label_2;
    label_14:
        Object object1 = s0.getResult();
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.sync.b
    public i getOnLock() {
        A.checkNotNull(kotlinx.coroutines.sync.MutexImpl.onLock.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        q q0 = (q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.sync.MutexImpl.onLock.1.INSTANCE, 3);
        A.checkNotNull(kotlinx.coroutines.sync.MutexImpl.onLock.2.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'param\')] kotlin.Any?, @[ParameterName(name = \'clauseResult\')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new j(this, q0, ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.sync.MutexImpl.onLock.2.INSTANCE, 3)), this.i);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.sync.MutexImpl.onLock.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.sync.MutexImpl.onLock.1 INSTANCE;

            static {
                kotlinx.coroutines.sync.MutexImpl.onLock.1.INSTANCE = new kotlinx.coroutines.sync.MutexImpl.onLock.1();
            }

            public kotlinx.coroutines.sync.MutexImpl.onLock.1() {
                super(3, MutexImpl.class, "onLockRegFunction", "onLockRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((MutexImpl)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(MutexImpl mutexImpl0, n n0, Object object0) {
                if(object0 == null) {
                    mutexImpl0.getClass();
                }
                else if(mutexImpl0.holdsLock(object0)) {
                    n0.selectInRegistrationPhase(MutexKt.access$getON_LOCK_ALREADY_LOCKED_BY_OWNER$p());
                    return;
                }
                A.checkNotNull(n0, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
                c c0 = new c(mutexImpl0, ((o)n0), object0);
                do {
                    mutexImpl0.getClass();
                    do {
                        int v = SemaphoreImpl.h.getAndDecrement(mutexImpl0);
                    }
                    while(v > mutexImpl0.b);
                    if(v > 0) {
                        c0.selectInRegistrationPhase(L.INSTANCE);
                        return;
                    }
                    A.checkNotNull(c0, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
                }
                while(!mutexImpl0.b(c0));
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.sync.MutexImpl.onLock.2 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.sync.MutexImpl.onLock.2 INSTANCE;

            static {
                kotlinx.coroutines.sync.MutexImpl.onLock.2.INSTANCE = new kotlinx.coroutines.sync.MutexImpl.onLock.2();
            }

            public kotlinx.coroutines.sync.MutexImpl.onLock.2() {
                super(3, MutexImpl.class, "onLockProcessResult", "onLockProcessResult(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((MutexImpl)object0), object1, object2);
            }

            public final Object invoke(MutexImpl mutexImpl0, Object object0, Object object1) {
                mutexImpl0.getClass();
                if(A.areEqual(object1, MutexKt.access$getON_LOCK_ALREADY_LOCKED_BY_OWNER$p())) {
                    throw new IllegalStateException(("This mutex is already locked by the specified owner: " + object0).toString());
                }
                return mutexImpl0;
            }
        }

    }

    public static void getOnLock$annotations() {
    }

    @Override  // kotlinx.coroutines.sync.b
    public boolean holdsLock(Object object0) {
        Object object1;
        do {
            if(!this.isLocked()) {
                return false;
            }
            object1 = MutexImpl.j.get(this);
        }
        while(object1 == MutexKt.access$getNO_OWNER$p());
        return object1 == object0;
    }

    @Override  // kotlinx.coroutines.sync.b
    public boolean isLocked() {
        return this.getAvailablePermits() == 0;
    }

    @Override  // kotlinx.coroutines.sync.b
    public Object lock(Object object0, d d0) {
        if(this.tryLock(object0)) {
            return L.INSTANCE;
        }
        Object object1 = this.c(object0, d0);
        return object1 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object1;
    }

    @Override
    public String toString() {
        return "Mutex@" + Y.getHexAddress(this) + "[isLocked=" + this.isLocked() + ",owner=" + MutexImpl.j.get(this) + ']';
    }

    @Override  // kotlinx.coroutines.sync.b
    public boolean tryLock(Object object0) {
    alab1:
        while(true) {
            boolean z = this.tryAcquire();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = MutexImpl.j;
            if(z) {
                atomicReferenceFieldUpdater0.set(this, object0);
                return true;
            }
            if(object0 == null) {
                break;
            }
            while(this.isLocked()) {
                Object object1 = atomicReferenceFieldUpdater0.get(this);
                if(object1 == MutexKt.access$getNO_OWNER$p()) {
                    continue;
                }
                if(object1 == object0) {
                    throw new IllegalStateException(("This mutex is already locked by the specified owner: " + object0).toString());
                }
                break alab1;
            }
        }
        return false;
    }

    @Override  // kotlinx.coroutines.sync.b
    public void unlock(Object object0) {
        while(this.isLocked()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = MutexImpl.j;
            Object object1 = atomicReferenceFieldUpdater0.get(this);
            if(object1 != MutexKt.access$getNO_OWNER$p()) {
                if(object1 != object0 && object0 != null) {
                    throw new IllegalStateException(("This mutex is locked by " + object1 + ", but " + object0 + " is expected").toString());
                }
                N n0 = MutexKt.access$getNO_OWNER$p();
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object1, n0)) {
                        this.release();
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object1);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }
}

