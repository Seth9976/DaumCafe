package kotlinx.coroutines.internal;

import O7.c;
import U7.l;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.A1;
import kotlinx.coroutines.G;
import kotlinx.coroutines.H;
import kotlinx.coroutines.J;
import kotlinx.coroutines.L;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Y;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.s1;
import kotlinx.coroutines.s;

public final class m extends g0 implements c, d {
    private volatile Object _reusableCancellableContinuation$volatile;
    public Object _state;
    public static final AtomicReferenceFieldUpdater b;
    public final d continuation;
    public final Object countOrElement;
    public final L dispatcher;

    static {
        m.b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_reusableCancellableContinuation$volatile");
    }

    public m(L l0, d d0) {
        super(-1);
        this.dispatcher = l0;
        this.continuation = d0;
        this._state = n.access$getUNDEFINED$p();
        this.countOrElement = S.threadContextElements(this.getContext());
    }

    public final void awaitReusability$kotlinx_coroutines_core() {
        while(m.b.get(this) == n.REUSABLE_CLAIMED) {
        }
    }

    @Override  // kotlinx.coroutines.g0
    public void cancelCompletedResult$kotlinx_coroutines_core(Object object0, Throwable throwable0) {
        if(object0 instanceof G) {
            ((G)object0).onCancellation.invoke(throwable0);
        }
    }

    public final s claimReusableCancellableContinuation$kotlinx_coroutines_core() {
        Object object0;
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = m.b;
            object0 = atomicReferenceFieldUpdater0.get(this);
            if(object0 == null) {
                atomicReferenceFieldUpdater0.set(this, n.REUSABLE_CLAIMED);
                return null;
            }
            if(object0 instanceof s) {
                N n0 = n.REUSABLE_CLAIMED;
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, n0)) {
                        return (s)object0;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object0);
            }
            else if(object0 != n.REUSABLE_CLAIMED && !(object0 instanceof Throwable)) {
                break;
            }
        }
        throw new IllegalStateException(("Inconsistent state " + object0).toString());
    }

    public final void dispatchYield$kotlinx_coroutines_core(kotlin.coroutines.m m0, Object object0) {
        this._state = object0;
        this.resumeMode = 1;
        this.dispatcher.dispatchYield(m0, this);
    }

    // 去混淆评级： 低(20)
    @Override  // O7.c
    public c getCallerFrame() {
        return this.continuation instanceof c ? ((c)this.continuation) : null;
    }

    @Override  // kotlin.coroutines.d
    public kotlin.coroutines.m getContext() {
        return this.continuation.getContext();
    }

    @Override  // kotlinx.coroutines.g0
    public d getDelegate$kotlinx_coroutines_core() {
        return this;
    }

    @Override  // O7.c
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public static void get_state$kotlinx_coroutines_core$annotations() {
    }

    public final boolean isReusable$kotlinx_coroutines_core() {
        return m.b.get(this) != null;
    }

    public final boolean postponeCancellation$kotlinx_coroutines_core(Throwable throwable0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = m.b;
            Object object0 = atomicReferenceFieldUpdater0.get(this);
            N n0 = n.REUSABLE_CLAIMED;
            if(A.areEqual(object0, n0)) {
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, n0, throwable0)) {
                        return true;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == n0);
            }
            else {
                if(object0 instanceof Throwable) {
                    return true;
                }
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, null)) {
                        return false;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object0);
            }
        }
    }

    public final void release$kotlinx_coroutines_core() {
        this.awaitReusability$kotlinx_coroutines_core();
        Object object0 = m.b.get(this);
        s s0 = object0 instanceof s ? ((s)object0) : null;
        if(s0 != null) {
            s0.detachChild$kotlinx_coroutines_core();
        }
    }

    public final void resumeCancellableWith$kotlinx_coroutines_core(Object object0, l l0) {
        Object object2;
        kotlin.coroutines.m m2;
        Object object1 = H.toState(object0, l0);
        kotlin.coroutines.m m0 = this.getContext();
        if(this.dispatcher.isDispatchNeeded(m0)) {
            this._state = object1;
            this.resumeMode = 1;
            kotlin.coroutines.m m1 = this.getContext();
            this.dispatcher.dispatch(m1, this);
            return;
        }
        p0 p00 = s1.INSTANCE.getEventLoop$kotlinx_coroutines_core();
        if(p00.isUnconfinedLoopActive()) {
            this._state = object1;
            this.resumeMode = 1;
            p00.dispatchUnconfined(this);
            return;
        }
        p00.incrementUseCount(true);
        try {
            N0 n00 = (N0)this.getContext().get(N0.Key);
            if(n00 == null || n00.isActive()) {
                m2 = this.continuation.getContext();
                object2 = S.updateThreadContext(m2, this.countOrElement);
                A1 a10 = object2 == S.NO_THREAD_ELEMENTS ? null : J.updateUndispatchedCompletion(this.continuation, m2, object2);
                goto label_24;
            }
            else {
                CancellationException cancellationException0 = n00.getCancellationException();
                this.cancelCompletedResult$kotlinx_coroutines_core(object1, cancellationException0);
                this.resumeWith(Result.constructor-impl(r.createFailure(cancellationException0)));
            }
            goto label_32;
        }
        catch(Throwable throwable0) {
            goto label_35;
        }
        try {
        label_24:
            this.continuation.resumeWith(object0);
            goto label_30;
        }
        catch(Throwable throwable1) {
            try {
                if(a10 == null || a10.clearThreadContext()) {
                    S.restoreThreadContext(m2, object2);
                }
                throw throwable1;
            label_30:
                if(a10 == null || a10.clearThreadContext()) {
                    S.restoreThreadContext(m2, object2);
                }
                while(true) {
                label_32:
                    if(!p00.processUnconfinedEvent()) {
                        goto label_40;
                    }
                }
            }
            catch(Throwable throwable0) {
            }
        }
        try {
        label_35:
            this.handleFatalException$kotlinx_coroutines_core(throwable0, null);
        }
        catch(Throwable throwable2) {
            p00.decrementUseCount(true);
            throw throwable2;
        }
    label_40:
        p00.decrementUseCount(true);
    }

    public final boolean resumeCancelled$kotlinx_coroutines_core(Object object0) {
        N0 n00 = (N0)this.getContext().get(N0.Key);
        if(n00 != null && !n00.isActive()) {
            CancellationException cancellationException0 = n00.getCancellationException();
            this.cancelCompletedResult$kotlinx_coroutines_core(object0, cancellationException0);
            this.resumeWith(Result.constructor-impl(r.createFailure(cancellationException0)));
            return true;
        }
        return false;
    }

    public final void resumeUndispatchedWith$kotlinx_coroutines_core(Object object0) {
        kotlin.coroutines.m m0 = this.continuation.getContext();
        Object object1 = S.updateThreadContext(m0, this.countOrElement);
        A1 a10 = object1 == S.NO_THREAD_ELEMENTS ? null : J.updateUndispatchedCompletion(this.continuation, m0, object1);
        try {
            this.continuation.resumeWith(object0);
        }
        catch(Throwable throwable0) {
            if(a10 == null || a10.clearThreadContext()) {
                S.restoreThreadContext(m0, object1);
            }
            throw throwable0;
        }
        if(a10 == null || a10.clearThreadContext()) {
            S.restoreThreadContext(m0, object1);
        }
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        kotlin.coroutines.m m0 = this.continuation.getContext();
        Object object1 = H.toState$default(object0, null, 1, null);
        if(this.dispatcher.isDispatchNeeded(m0)) {
            this._state = object1;
            this.resumeMode = 0;
            this.dispatcher.dispatch(m0, this);
            return;
        }
        p0 p00 = s1.INSTANCE.getEventLoop$kotlinx_coroutines_core();
        if(p00.isUnconfinedLoopActive()) {
            this._state = object1;
            this.resumeMode = 0;
            p00.dispatchUnconfined(this);
            return;
        }
        p00.incrementUseCount(true);
        try {
            kotlin.coroutines.m m1 = this.getContext();
            Object object2 = S.updateThreadContext(m1, this.countOrElement);
            try {
                this.continuation.resumeWith(object0);
            }
            catch(Throwable throwable1) {
                S.restoreThreadContext(m1, object2);
                throw throwable1;
            }
            S.restoreThreadContext(m1, object2);
            while(p00.processUnconfinedEvent()) {
            }
        }
        catch(Throwable throwable0) {
            try {
                this.handleFatalException$kotlinx_coroutines_core(throwable0, null);
            }
            catch(Throwable throwable2) {
                p00.decrementUseCount(true);
                throw throwable2;
            }
        }
        p00.decrementUseCount(true);
    }

    @Override  // kotlinx.coroutines.g0
    public Object takeState$kotlinx_coroutines_core() {
        Object object0 = this._state;
        this._state = n.access$getUNDEFINED$p();
        return object0;
    }

    @Override
    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + Y.toDebugString(this.continuation) + ']';
    }

    public final Throwable tryReleaseClaimedContinuation$kotlinx_coroutines_core(kotlinx.coroutines.r r0) {
        Object object0;
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = m.b;
            object0 = atomicReferenceFieldUpdater0.get(this);
            N n0 = n.REUSABLE_CLAIMED;
            if(object0 != n0) {
                break;
            }
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, n0, r0)) {
                    return null;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == n0);
        }
        if(!(object0 instanceof Throwable)) {
            throw new IllegalStateException(("Inconsistent state " + object0).toString());
        }
        do {
            if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, null)) {
                return (Throwable)object0;
            }
        }
        while(atomicReferenceFieldUpdater0.get(this) == object0);
        throw new IllegalArgumentException("Failed requirement.");
    }
}

