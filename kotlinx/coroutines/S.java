package kotlinx.coroutines;

import O7.c;
import U7.l;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.internal.N;

public class s extends g0 implements c, C1, r {
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final d b;
    public final m c;
    public static final AtomicIntegerFieldUpdater d;
    public static final AtomicReferenceFieldUpdater e;
    public static final AtomicReferenceFieldUpdater f;

    static {
        s.d = AtomicIntegerFieldUpdater.newUpdater(s.class, "_decisionAndIndex$volatile");
        s.e = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_state$volatile");
        s.f = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_parentHandle$volatile");
    }

    public s(d d0, int v) {
        super(v);
        this.b = d0;
        this.c = d0.getContext();
        this._decisionAndIndex$volatile = 0x1FFFFFFF;
        this._state$volatile = kotlinx.coroutines.d.INSTANCE;
    }

    public final void a(K k0, Throwable throwable0) {
        int v = s.d.get(this);
        if((v & 0x1FFFFFFF) == 0x1FFFFFFF) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            k0.onCancellation(v & 0x1FFFFFFF, throwable0, this.getContext());
        }
        catch(Throwable throwable1) {
            P.handleCoroutineException(this.getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, throwable1));
        }
    }

    public final void b(int v) {
    alab1:
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = s.d;
            int v1 = atomicIntegerFieldUpdater0.get(this);
            switch(v1 >> 29) {
                case 0: {
                    if(!atomicIntegerFieldUpdater0.compareAndSet(this, v1, 0x40000000 + (0x1FFFFFFF & v1))) {
                        break;
                    }
                    break alab1;
                }
                case 1: {
                    h0.dispatch(this, v);
                    return;
                }
                default: {
                    throw new IllegalStateException("Already resumed");
                }
            }
        }
    }

    public final l0 c() {
        k k0 = this.getContext().get(N0.Key);
        if(((N0)k0) == null) {
            return null;
        }
        l0 l00 = JobKt__JobKt.invokeOnCompletion$default(((N0)k0), true, false, new w(this), 2, null);
        while(!s.f.compareAndSet(this, null, l00) && s.f.get(this) == null) {
        }
        return l00;
    }

    public final void callCancelHandler(p p0, Throwable throwable0) {
        try {
            p0.invoke(throwable0);
        }
        catch(Throwable throwable1) {
            P.handleCoroutineException(this.getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, throwable1));
        }
    }

    public final void callOnCancellation(l l0, Throwable throwable0) {
        try {
            l0.invoke(throwable0);
        }
        catch(Throwable throwable1) {
            P.handleCoroutineException(this.getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, throwable1));
        }
    }

    @Override  // kotlinx.coroutines.r
    public boolean cancel(Throwable throwable0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = s.e;
            Object object0 = atomicReferenceFieldUpdater0.get(this);
            boolean z = false;
            if(!(object0 instanceof g1)) {
                return false;
            }
            if(object0 instanceof p || object0 instanceof K) {
                z = true;
            }
            v v0 = new v(this, throwable0, z);
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, v0)) {
                    if(((g1)object0) instanceof p) {
                        this.callCancelHandler(((p)object0), throwable0);
                    }
                    else if(((g1)object0) instanceof K) {
                        this.a(((K)object0), throwable0);
                    }
                    if(!this.e()) {
                        this.detachChild$kotlinx_coroutines_core();
                    }
                    this.b(this.resumeMode);
                    return true;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object0);
        }
    }

    @Override  // kotlinx.coroutines.g0
    public void cancelCompletedResult$kotlinx_coroutines_core(Object object0, Throwable throwable0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = s.e;
            Object object1 = atomicReferenceFieldUpdater0.get(this);
            if(object1 instanceof g1) {
                break;
            }
            if(object1 instanceof F) {
                return;
            }
            if(object1 instanceof E) {
                if(((E)object1).getCancelled()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                E e0 = E.copy$default(((E)object1), null, null, null, null, throwable0, 15, null);
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object1, e0)) {
                        ((E)object1).invokeHandlers(this, throwable0);
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object1);
            }
            else {
                E e1 = new E(object1, null, null, null, throwable0, 14, null);
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object1, e1)) {
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object1);
            }
        }
        throw new IllegalStateException("Not completed");
    }

    @Override  // kotlinx.coroutines.r
    public void completeResume(Object object0) {
        this.b(this.resumeMode);
    }

    public final void d(g1 g10) {
        Object object0;
        while(true) {
            Throwable throwable0 = null;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = s.e;
            object0 = atomicReferenceFieldUpdater0.get(this);
            if(object0 instanceof kotlinx.coroutines.d) {
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, g10)) {
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object0);
            }
            else {
                if((object0 instanceof p ? true : object0 instanceof K)) {
                    break;
                }
                if(object0 instanceof F) {
                    F f0 = (F)object0;
                    if(f0.makeHandled()) {
                        if(object0 instanceof v) {
                            if(!(object0 instanceof F)) {
                                f0 = null;
                            }
                            if(f0 != null) {
                                throwable0 = f0.cause;
                            }
                            if(g10 instanceof p) {
                                this.callCancelHandler(((p)g10), throwable0);
                                return;
                            }
                            A.checkNotNull(g10, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            this.a(((K)g10), throwable0);
                        }
                        return;
                    }
                    s.f(g10, object0);
                    throw null;
                }
                if(object0 instanceof E) {
                    if(((E)object0).cancelHandler == null) {
                        if(g10 instanceof K) {
                            return;
                        }
                        A.checkNotNull(g10, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        if(((E)object0).getCancelled()) {
                            this.callCancelHandler(((p)g10), ((E)object0).cancelCause);
                            return;
                        }
                        E e0 = E.copy$default(((E)object0), null, ((p)g10), null, null, null, 29, null);
                        do {
                            if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, e0)) {
                                return;
                            }
                        }
                        while(atomicReferenceFieldUpdater0.get(this) == object0);
                        continue;
                    }
                    s.f(g10, object0);
                    throw null;
                }
                if(g10 instanceof K) {
                    return;
                }
                A.checkNotNull(g10, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                E e1 = new E(object0, ((p)g10), null, null, null, 28, null);
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, e1)) {
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object0);
            }
        }
        s.f(g10, object0);
        throw null;
    }

    public final void detachChild$kotlinx_coroutines_core() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = s.f;
        l0 l00 = (l0)atomicReferenceFieldUpdater0.get(this);
        if(l00 == null) {
            return;
        }
        l00.dispose();
        atomicReferenceFieldUpdater0.set(this, f1.INSTANCE);
    }

    public final boolean e() {
        if(h0.isReusableMode(this.resumeMode)) {
            A.checkNotNull(this.b, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            return ((kotlinx.coroutines.internal.m)this.b).isReusable$kotlinx_coroutines_core();
        }
        return false;
    }

    public static void f(g1 g10, Object object0) {
        throw new IllegalStateException(("It\'s prohibited to register multiple handlers, tried to register " + g10 + ", already has " + object0).toString());
    }

    public String g() {
        return "CancellableContinuation";
    }

    // 去混淆评级： 低(20)
    @Override  // O7.c
    public c getCallerFrame() {
        return this.b instanceof c ? ((c)this.b) : null;
    }

    @Override  // kotlinx.coroutines.r
    public m getContext() {
        return this.c;
    }

    public Throwable getContinuationCancellationCause(N0 n00) {
        return n00.getCancellationException();
    }

    @Override  // kotlinx.coroutines.g0
    public final d getDelegate$kotlinx_coroutines_core() {
        return this.b;
    }

    @Override  // kotlinx.coroutines.g0
    public Throwable getExceptionalResult$kotlinx_coroutines_core(Object object0) {
        Throwable throwable0 = super.getExceptionalResult$kotlinx_coroutines_core(object0);
        return throwable0 == null ? null : throwable0;
    }

    public final Object getResult() {
        boolean z = this.e();
    alab1:
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = s.d;
            int v = atomicIntegerFieldUpdater0.get(this);
            switch(v >> 29) {
                case 0: {
                    if(!atomicIntegerFieldUpdater0.compareAndSet(this, v, 0x20000000 + (0x1FFFFFFF & v))) {
                        break;
                    }
                    break alab1;
                }
                case 2: {
                    if(z) {
                        this.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                    }
                    Object object0 = this.getState$kotlinx_coroutines_core();
                    if(object0 instanceof F) {
                        throw ((F)object0).cause;
                    }
                    if(h0.isCancellableMode(this.resumeMode)) {
                        N0 n00 = (N0)this.getContext().get(N0.Key);
                        if(n00 != null && !n00.isActive()) {
                            CancellationException cancellationException0 = n00.getCancellationException();
                            this.cancelCompletedResult$kotlinx_coroutines_core(object0, cancellationException0);
                            throw cancellationException0;
                        }
                    }
                    return this.getSuccessfulResult$kotlinx_coroutines_core(object0);
                }
                default: {
                    throw new IllegalStateException("Already suspended");
                }
            }
        }
        if(((l0)s.f.get(this)) == null) {
            this.c();
        }
        if(z) {
            this.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
        }
        return a.getCOROUTINE_SUSPENDED();
    }

    @Override  // O7.c
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final Object getState$kotlinx_coroutines_core() {
        return s.e.get(this);
    }

    // 去混淆评级： 低(20)
    @Override  // kotlinx.coroutines.g0
    public Object getSuccessfulResult$kotlinx_coroutines_core(Object object0) {
        return object0 instanceof E ? ((E)object0).result : object0;
    }

    public final void h(int v, l l0, Object object0) {
        Object object1;
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = s.e;
            object1 = atomicReferenceFieldUpdater0.get(this);
            if(!(object1 instanceof g1)) {
                break;
            }
            Object object2 = s.i(((g1)object1), object0, v, l0, null);
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object1, object2)) {
                    if(!this.e()) {
                        this.detachChild$kotlinx_coroutines_core();
                    }
                    this.b(v);
                    return;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object1);
        }
        if(!(object1 instanceof v) || !((v)object1).makeResumed()) {
            throw new IllegalStateException(("Already resumed, but proposed with update " + object0).toString());
        }
        if(l0 != null) {
            this.callOnCancellation(l0, ((v)object1).cause);
        }
    }

    public static Object i(g1 g10, Object object0, int v, l l0, Object object1) {
        if(!(object0 instanceof F) && (h0.isCancellableMode(v) || object1 != null) && (l0 != null || g10 instanceof p || object1 != null)) {
            return g10 instanceof p ? new E(object0, ((p)g10), l0, object1, null, 16, null) : new E(object0, null, l0, object1, null, 16, null);
        }
        return object0;
    }

    @Override  // kotlinx.coroutines.r
    public void initCancellability() {
        l0 l00 = this.c();
        if(l00 == null) {
            return;
        }
        if(this.isCompleted()) {
            l00.dispose();
            s.f.set(this, f1.INSTANCE);
        }
    }

    @Override  // kotlinx.coroutines.r
    public void invokeOnCancellation(l l0) {
        u.invokeOnCancellation(this, new o(l0));
    }

    @Override  // kotlinx.coroutines.C1
    public void invokeOnCancellation(K k0, int v) {
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = s.d;
            int v1 = atomicIntegerFieldUpdater0.get(this);
            if((v1 & 0x1FFFFFFF) != 0x1FFFFFFF) {
                break;
            }
            if(atomicIntegerFieldUpdater0.compareAndSet(this, v1, (v1 >> 29 << 29) + v)) {
                this.d(k0);
                return;
            }
        }
        throw new IllegalStateException("invokeOnCancellation should be called at most once");
    }

    public final void invokeOnCancellationInternal$kotlinx_coroutines_core(p p0) {
        this.d(p0);
    }

    @Override  // kotlinx.coroutines.r
    public boolean isActive() {
        return this.getState$kotlinx_coroutines_core() instanceof g1;
    }

    @Override  // kotlinx.coroutines.r
    public boolean isCancelled() {
        return this.getState$kotlinx_coroutines_core() instanceof v;
    }

    @Override  // kotlinx.coroutines.r
    public boolean isCompleted() {
        return !(this.getState$kotlinx_coroutines_core() instanceof g1);
    }

    public final N j(Object object0, Object object1, l l0) {
        Object object2;
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = s.e;
            object2 = atomicReferenceFieldUpdater0.get(this);
            if(!(object2 instanceof g1)) {
                break;
            }
            Object object3 = s.i(((g1)object2), object0, this.resumeMode, l0, object1);
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object2, object3)) {
                    if(!this.e()) {
                        this.detachChild$kotlinx_coroutines_core();
                    }
                    return t.RESUME_TOKEN;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object2);
        }
        return !(object2 instanceof E) || object1 == null || ((E)object2).idempotentResume != object1 ? null : t.RESUME_TOKEN;
    }

    public final void parentCancelled$kotlinx_coroutines_core(Throwable throwable0) {
        boolean z;
        if(this.e()) {
            A.checkNotNull(this.b, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            z = ((kotlinx.coroutines.internal.m)this.b).postponeCancellation$kotlinx_coroutines_core(throwable0);
        }
        else {
            z = false;
        }
        if(z) {
            return;
        }
        this.cancel(throwable0);
        if(!this.e()) {
            this.detachChild$kotlinx_coroutines_core();
        }
    }

    public final void releaseClaimedReusableContinuation$kotlinx_coroutines_core() {
        kotlinx.coroutines.internal.m m0 = this.b instanceof kotlinx.coroutines.internal.m ? ((kotlinx.coroutines.internal.m)this.b) : null;
        if(m0 != null) {
            Throwable throwable0 = m0.tryReleaseClaimedContinuation$kotlinx_coroutines_core(this);
            if(throwable0 != null) {
                this.detachChild$kotlinx_coroutines_core();
                this.cancel(throwable0);
            }
        }
    }

    public final boolean resetStateReusable() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = s.e;
        Object object0 = atomicReferenceFieldUpdater0.get(this);
        if(object0 instanceof E && ((E)object0).idempotentResume != null) {
            this.detachChild$kotlinx_coroutines_core();
            return false;
        }
        s.d.set(this, 0x1FFFFFFF);
        atomicReferenceFieldUpdater0.set(this, kotlinx.coroutines.d.INSTANCE);
        return true;
    }

    @Override  // kotlinx.coroutines.r
    public void resume(Object object0, l l0) {
        this.h(this.resumeMode, l0, object0);
    }

    @Override  // kotlinx.coroutines.r
    public void resumeUndispatched(L l0, Object object0) {
        kotlinx.coroutines.internal.m m0 = this.b instanceof kotlinx.coroutines.internal.m ? ((kotlinx.coroutines.internal.m)this.b) : null;
        this.h(((m0 == null ? null : m0.dispatcher) == l0 ? 4 : this.resumeMode), null, object0);
    }

    @Override  // kotlinx.coroutines.r
    public void resumeUndispatchedWithException(L l0, Throwable throwable0) {
        kotlinx.coroutines.internal.m m0 = this.b instanceof kotlinx.coroutines.internal.m ? ((kotlinx.coroutines.internal.m)this.b) : null;
        F f0 = new F(throwable0, false, 2, null);
        this.h(((m0 == null ? null : m0.dispatcher) == l0 ? 4 : this.resumeMode), null, f0);
    }

    @Override  // kotlinx.coroutines.r
    public void resumeWith(Object object0) {
        Object object1 = H.toState(object0, this);
        this.h(this.resumeMode, null, object1);
    }

    @Override  // kotlinx.coroutines.g0
    public Object takeState$kotlinx_coroutines_core() {
        return this.getState$kotlinx_coroutines_core();
    }

    @Override
    public String toString() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.g());
        stringBuilder0.append('(');
        stringBuilder0.append(Y.toDebugString(this.b));
        stringBuilder0.append("){");
        Object object0 = this.getState$kotlinx_coroutines_core();
        if(object0 instanceof g1) {
            s = "Active";
        }
        else {
            s = object0 instanceof v ? "Cancelled" : "Completed";
        }
        stringBuilder0.append(s);
        stringBuilder0.append("}@");
        stringBuilder0.append(Y.getHexAddress(this));
        return stringBuilder0.toString();
    }

    @Override  // kotlinx.coroutines.r
    public Object tryResume(Object object0, Object object1) {
        return this.j(object0, object1, null);
    }

    @Override  // kotlinx.coroutines.r
    public Object tryResume(Object object0, Object object1, l l0) {
        return this.j(object0, object1, l0);
    }

    @Override  // kotlinx.coroutines.r
    public Object tryResumeWithException(Throwable throwable0) {
        return this.j(new F(throwable0, false, 2, null), null, null);
    }
}

