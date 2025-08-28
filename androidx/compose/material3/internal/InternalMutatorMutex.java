package androidx.compose.material3.internal;

import U7.l;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class InternalMutatorMutex {
    public static final int $stable;
    public final AtomicReference a;
    public final b b;

    public InternalMutatorMutex() {
        super();
        this.a = new AtomicReference(null);
        this.b = MutexKt.Mutex$default(false, 1, null);
    }

    public static final void access$tryMutateOrCancel(InternalMutatorMutex internalMutatorMutex0, z z0) {
        while(true) {
            AtomicReference atomicReference0 = internalMutatorMutex0.a;
            z z1 = (z)atomicReference0.get();
            if(z1 != null && !z0.canInterrupt(z1)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if(atomicReference0.compareAndSet(z1, z0)) {
                    if(z1 != null) {
                        z1.cancel();
                    }
                    return;
                }
            }
            while(atomicReference0.get() == z1);
        }
    }

    public final Object mutate(MutatePriority mutatePriority0, l l0, d d0) {
        return W.coroutineScope(new p(this, l0, null) {
            final l $block;
            final MutatePriority $priority;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$priority = mutatePriority0;
                InternalMutatorMutex.this = internalMutatorMutex0;
                this.$block = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.material3.internal.InternalMutatorMutex.mutate.2(this.$priority, InternalMutatorMutex.this, this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.internal.InternalMutatorMutex.mutate.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                InternalMutatorMutex internalMutatorMutex2;
                Throwable throwable1;
                b b2;
                z z2;
                Object object2;
                InternalMutatorMutex internalMutatorMutex1;
                z z1;
                l l1;
                b b0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        k k0 = ((V)this.L$0).getCoroutineContext().get(N0.Key);
                        A.checkNotNull(k0);
                        z z0 = new z(this.$priority, ((N0)k0));
                        InternalMutatorMutex.access$tryMutateOrCancel(InternalMutatorMutex.this, z0);
                        b0 = InternalMutatorMutex.this.b;
                        l l0 = this.$block;
                        InternalMutatorMutex internalMutatorMutex0 = InternalMutatorMutex.this;
                        this.L$0 = z0;
                        this.L$1 = b0;
                        this.L$2 = l0;
                        this.L$3 = internalMutatorMutex0;
                        this.label = 1;
                        if(b0.lock(null, this) == object1) {
                            return object1;
                        }
                        l1 = l0;
                        z1 = z0;
                        internalMutatorMutex1 = internalMutatorMutex0;
                        goto label_28;
                    }
                    case 1: {
                        internalMutatorMutex1 = (InternalMutatorMutex)this.L$3;
                        l1 = (l)this.L$2;
                        b b1 = (b)this.L$1;
                        z1 = (z)this.L$0;
                        r.throwOnFailure(object0);
                        b0 = b1;
                        try {
                        label_28:
                            this.L$0 = z1;
                            this.L$1 = b0;
                            this.L$2 = internalMutatorMutex1;
                            this.L$3 = null;
                            this.label = 2;
                            object2 = l1.invoke(this);
                        }
                        catch(Throwable throwable0) {
                            z2 = z1;
                            b2 = b0;
                            throwable1 = throwable0;
                            internalMutatorMutex2 = internalMutatorMutex1;
                            goto label_54;
                        }
                        if(object2 == object1) {
                            return object1;
                        }
                        internalMutatorMutex2 = internalMutatorMutex1;
                        b2 = b0;
                        object0 = object2;
                        z2 = z1;
                        goto label_58;
                    }
                    case 2: {
                        internalMutatorMutex2 = (InternalMutatorMutex)this.L$2;
                        b2 = (b)this.L$1;
                        z2 = (z)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_58;
                        }
                        catch(Throwable throwable1) {
                        }
                        try {
                        label_54:
                            AtomicReference atomicReference0 = internalMutatorMutex2.a;
                            while(true) {
                                if(atomicReference0.compareAndSet(z2, null) || atomicReference0.get() != z2) {
                                    throw throwable1;
                                }
                            }
                        label_58:
                            AtomicReference atomicReference1 = internalMutatorMutex2.a;
                            while(true) {
                                if(atomicReference1.compareAndSet(z2, null) || atomicReference1.get() != z2) {
                                    goto label_64;
                                }
                            }
                        }
                        catch(Throwable throwable2) {
                            break;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                b2.unlock(null);
                throw throwable2;
            label_64:
                b2.unlock(null);
                return object0;
            }
        }, d0);
    }

    public static Object mutate$default(InternalMutatorMutex internalMutatorMutex0, MutatePriority mutatePriority0, l l0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            mutatePriority0 = MutatePriority.Default;
        }
        return internalMutatorMutex0.mutate(mutatePriority0, l0, d0);
    }

    public final Object mutateWith(Object object0, MutatePriority mutatePriority0, p p0, d d0) {
        return W.coroutineScope(new p(this, p0, object0, null) {
            final p $block;
            final MutatePriority $priority;
            final Object $receiver;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            {
                this.$priority = mutatePriority0;
                InternalMutatorMutex.this = internalMutatorMutex0;
                this.$block = p0;
                this.$receiver = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.material3.internal.InternalMutatorMutex.mutateWith.2(this.$priority, InternalMutatorMutex.this, this.$block, this.$receiver, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.internal.InternalMutatorMutex.mutateWith.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                InternalMutatorMutex internalMutatorMutex2;
                Throwable throwable1;
                b b2;
                z z2;
                Object object4;
                InternalMutatorMutex internalMutatorMutex1;
                z z1;
                Object object3;
                p p0;
                b b0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        k k0 = ((V)this.L$0).getCoroutineContext().get(N0.Key);
                        A.checkNotNull(k0);
                        z z0 = new z(this.$priority, ((N0)k0));
                        InternalMutatorMutex.access$tryMutateOrCancel(InternalMutatorMutex.this, z0);
                        b0 = InternalMutatorMutex.this.b;
                        p0 = this.$block;
                        Object object2 = this.$receiver;
                        InternalMutatorMutex internalMutatorMutex0 = InternalMutatorMutex.this;
                        this.L$0 = z0;
                        this.L$1 = b0;
                        this.L$2 = p0;
                        this.L$3 = object2;
                        this.L$4 = internalMutatorMutex0;
                        this.label = 1;
                        if(b0.lock(null, this) == object1) {
                            return object1;
                        }
                        object3 = object2;
                        z1 = z0;
                        internalMutatorMutex1 = internalMutatorMutex0;
                        goto label_31;
                    }
                    case 1: {
                        internalMutatorMutex1 = (InternalMutatorMutex)this.L$4;
                        object3 = this.L$3;
                        p0 = (p)this.L$2;
                        b b1 = (b)this.L$1;
                        z1 = (z)this.L$0;
                        r.throwOnFailure(object0);
                        b0 = b1;
                        try {
                        label_31:
                            this.L$0 = z1;
                            this.L$1 = b0;
                            this.L$2 = internalMutatorMutex1;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 2;
                            object4 = p0.invoke(object3, this);
                        }
                        catch(Throwable throwable0) {
                            z2 = z1;
                            b2 = b0;
                            throwable1 = throwable0;
                            internalMutatorMutex2 = internalMutatorMutex1;
                            goto label_58;
                        }
                        if(object4 == object1) {
                            return object1;
                        }
                        internalMutatorMutex2 = internalMutatorMutex1;
                        b2 = b0;
                        object0 = object4;
                        z2 = z1;
                        goto label_62;
                    }
                    case 2: {
                        internalMutatorMutex2 = (InternalMutatorMutex)this.L$2;
                        b2 = (b)this.L$1;
                        z2 = (z)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_62;
                        }
                        catch(Throwable throwable1) {
                        }
                        try {
                        label_58:
                            AtomicReference atomicReference0 = internalMutatorMutex2.a;
                            while(true) {
                                if(atomicReference0.compareAndSet(z2, null) || atomicReference0.get() != z2) {
                                    throw throwable1;
                                }
                            }
                        label_62:
                            AtomicReference atomicReference1 = internalMutatorMutex2.a;
                            while(true) {
                                if(atomicReference1.compareAndSet(z2, null) || atomicReference1.get() != z2) {
                                    goto label_68;
                                }
                            }
                        }
                        catch(Throwable throwable2) {
                            break;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                b2.unlock(null);
                throw throwable2;
            label_68:
                b2.unlock(null);
                return object0;
            }
        }, d0);
    }

    public static Object mutateWith$default(InternalMutatorMutex internalMutatorMutex0, Object object0, MutatePriority mutatePriority0, p p0, d d0, int v, Object object1) {
        if((v & 2) != 0) {
            mutatePriority0 = MutatePriority.Default;
        }
        return internalMutatorMutex0.mutateWith(object0, mutatePriority0, p0, d0);
    }

    public final boolean tryMutate(U7.a a0) {
        b b0 = this.b;
        if(kotlinx.coroutines.sync.a.tryLock$default(b0, null, 1, null)) {
            try {
                a0.invoke();
            }
            catch(Throwable throwable0) {
                kotlinx.coroutines.sync.a.unlock$default(b0, null, 1, null);
                throw throwable0;
            }
            kotlinx.coroutines.sync.a.unlock$default(b0, null, 1, null);
            return true;
        }
        return false;
    }
}

