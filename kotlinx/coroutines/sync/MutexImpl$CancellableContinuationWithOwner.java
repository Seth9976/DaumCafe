package kotlinx.coroutines.sync;

import U7.l;
import kotlin.L;
import kotlin.coroutines.m;
import kotlinx.coroutines.C1;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;

public final class MutexImpl.CancellableContinuationWithOwner implements C1, r {
    public final MutexImpl b;
    public final s cont;
    public final Object owner;

    public MutexImpl.CancellableContinuationWithOwner(MutexImpl mutexImpl0, s s0, Object object0) {
        this.b = mutexImpl0;
        super();
        this.cont = s0;
        this.owner = object0;
    }

    @Override  // kotlinx.coroutines.r
    public boolean cancel(Throwable throwable0) {
        return this.cont.cancel(throwable0);
    }

    @Override  // kotlinx.coroutines.r
    public void completeResume(Object object0) {
        this.cont.completeResume(object0);
    }

    @Override  // kotlinx.coroutines.r
    public m getContext() {
        return this.cont.getContext();
    }

    @Override  // kotlinx.coroutines.r
    public void initCancellability() {
        this.cont.initCancellability();
    }

    @Override  // kotlinx.coroutines.r
    public void invokeOnCancellation(l l0) {
        this.cont.invokeOnCancellation(l0);
    }

    @Override  // kotlinx.coroutines.C1
    public void invokeOnCancellation(K k0, int v) {
        this.cont.invokeOnCancellation(k0, v);
    }

    @Override  // kotlinx.coroutines.r
    public boolean isActive() {
        return this.cont.isActive();
    }

    @Override  // kotlinx.coroutines.r
    public boolean isCancelled() {
        return this.cont.isCancelled();
    }

    @Override  // kotlinx.coroutines.r
    public boolean isCompleted() {
        return this.cont.isCompleted();
    }

    @Override  // kotlinx.coroutines.r
    public void resume(Object object0, l l0) {
        this.resume(((L)object0), l0);
    }

    public void resume(L l0, l l1) {
        MutexImpl.access$getOwner$volatile$FU().set(this.b, this.owner);
        kotlinx.coroutines.sync.MutexImpl.CancellableContinuationWithOwner.resume.2 mutexImpl$CancellableContinuationWithOwner$resume$20 = new l(this) {
            {
                MutexImpl.this = mutexImpl0;
                MutexImpl.CancellableContinuationWithOwner.this = mutexImpl$CancellableContinuationWithOwner0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                MutexImpl.this.unlock(MutexImpl.CancellableContinuationWithOwner.this.owner);
            }
        };
        this.cont.resume(l0, mutexImpl$CancellableContinuationWithOwner$resume$20);
    }

    @Override  // kotlinx.coroutines.r
    public void resumeUndispatched(kotlinx.coroutines.L l0, Object object0) {
        this.resumeUndispatched(l0, ((L)object0));
    }

    public void resumeUndispatched(kotlinx.coroutines.L l0, L l1) {
        this.cont.resumeUndispatched(l0, l1);
    }

    @Override  // kotlinx.coroutines.r
    public void resumeUndispatchedWithException(kotlinx.coroutines.L l0, Throwable throwable0) {
        this.cont.resumeUndispatchedWithException(l0, throwable0);
    }

    @Override  // kotlinx.coroutines.r
    public void resumeWith(Object object0) {
        this.cont.resumeWith(object0);
    }

    @Override  // kotlinx.coroutines.r
    public Object tryResume(Object object0, Object object1) {
        return this.tryResume(((L)object0), object1);
    }

    @Override  // kotlinx.coroutines.r
    public Object tryResume(Object object0, Object object1, l l0) {
        return this.tryResume(((L)object0), object1, l0);
    }

    public Object tryResume(L l0, Object object0) {
        return this.cont.tryResume(l0, object0);
    }

    public Object tryResume(L l0, Object object0, l l1) {
        MutexImpl mutexImpl0 = this.b;
        kotlinx.coroutines.sync.MutexImpl.CancellableContinuationWithOwner.tryResume.token.1 mutexImpl$CancellableContinuationWithOwner$tryResume$token$10 = new l(this) {
            {
                MutexImpl.this = mutexImpl0;
                MutexImpl.CancellableContinuationWithOwner.this = mutexImpl$CancellableContinuationWithOwner0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                MutexImpl.access$getOwner$volatile$FU().set(MutexImpl.this, MutexImpl.CancellableContinuationWithOwner.this.owner);
                MutexImpl.this.unlock(MutexImpl.CancellableContinuationWithOwner.this.owner);
            }
        };
        Object object1 = this.cont.tryResume(l0, object0, mutexImpl$CancellableContinuationWithOwner$tryResume$token$10);
        if(object1 != null) {
            MutexImpl.access$getOwner$volatile$FU().set(mutexImpl0, this.owner);
        }
        return object1;
    }

    @Override  // kotlinx.coroutines.r
    public Object tryResumeWithException(Throwable throwable0) {
        return this.cont.tryResumeWithException(throwable0);
    }
}

