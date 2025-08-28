package kotlinx.coroutines;

import U7.p;
import U7.q;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.sequences.t;
import kotlin.sequences.v;
import kotlinx.coroutines.internal.G;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.selects.e;
import kotlinx.coroutines.selects.h;
import kotlinx.coroutines.selects.n;

public class JobSupport implements N0, h1, z {
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public static final AtomicReferenceFieldUpdater b;
    public static final AtomicReferenceFieldUpdater c;

    static {
        JobSupport.b = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state$volatile");
        JobSupport.c = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_parentHandle$volatile");
    }

    public JobSupport(boolean z) {
        super();
        this._state$volatile = z ? Z0.access$getEMPTY_ACTIVE$p() : Z0.access$getEMPTY_NEW$p();
    }

    public void a(Object object0) {
    }

    public static final Object access$awaitSuspend(JobSupport jobSupport0, d d0) {
        return jobSupport0.d(d0);
    }

    public static final void access$continueCompleting(JobSupport jobSupport0, V0 v00, y y0, Object object0) {
        jobSupport0.getClass();
        y y1 = JobSupport.s(y0);
        if(y1 != null) {
            while(true) {
                U0 u00 = new U0(jobSupport0, v00, y1, object0);
                if(Q0.invokeOnCompletion$default(y1.childJob, false, false, u00, 1, null) != f1.INSTANCE) {
                    return;
                }
                y1 = JobSupport.s(y1);
                if(y1 == null) {
                    break;
                }
            }
        }
        jobSupport0.a(jobSupport0.i(v00, object0));
    }

    public static final Object access$joinSuspend(JobSupport jobSupport0, d d0) {
        return jobSupport0.r(d0);
    }

    public static final Object access$onAwaitInternalProcessResFunc(JobSupport jobSupport0, Object object0, Object object1) {
        jobSupport0.getClass();
        if(object1 instanceof F) {
            throw ((F)object1).cause;
        }
        return object1;
    }

    public static final void access$onAwaitInternalRegFunc(JobSupport jobSupport0, n n0, Object object0) {
        do {
            Object object1 = jobSupport0.getState$kotlinx_coroutines_core();
            if(!(object1 instanceof F0)) {
                if(!(object1 instanceof F)) {
                    object1 = Z0.unboxState(object1);
                }
                n0.selectInRegistrationPhase(object1);
                return;
            }
        }
        while(jobSupport0.x(object1) < 0);
        n0.disposeOnCompletion(Q0.invokeOnCompletion$default(jobSupport0, false, false, new W0(jobSupport0, n0), 3, null));
    }

    public static final void access$registerSelectForOnJoin(JobSupport jobSupport0, n n0, Object object0) {
        do {
            Object object1 = jobSupport0.getState$kotlinx_coroutines_core();
            if(!(object1 instanceof F0)) {
                n0.selectInRegistrationPhase(L.INSTANCE);
                return;
            }
        }
        while(jobSupport0.x(object1) < 0);
        n0.disposeOnCompletion(Q0.invokeOnCompletion$default(jobSupport0, false, false, new X0(jobSupport0, n0), 3, null));
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final x attachChild(z z0) {
        l0 l00 = Q0.invokeOnCompletion$default(this, true, false, new y(z0), 2, null);
        A.checkNotNull(l00, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (x)l00;
    }

    public void b(Object object0) {
        this.a(object0);
    }

    public final Object c(d d0) {
        do {
            Object object0 = this.getState$kotlinx_coroutines_core();
            if(!(object0 instanceof F0)) {
                if(object0 instanceof F) {
                    throw ((F)object0).cause;
                }
                return Z0.unboxState(object0);
            }
        }
        while(this.x(object0) < 0);
        return this.d(d0);
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    @f
    public void cancel() {
        L0.cancel(this);
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public void cancel(CancellationException cancellationException0) {
        if(cancellationException0 == null) {
            cancellationException0 = new JobCancellationException(this.f(), null, this);
        }
        this.cancelInternal(cancellationException0);
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    @f
    public boolean cancel(Throwable throwable0) {
        CancellationException cancellationException0;
        if(throwable0 == null) {
            cancellationException0 = new JobCancellationException(this.f(), null, this);
        }
        else {
            cancellationException0 = JobSupport.toCancellationException$default(this, throwable0, null, 1, null);
            if(cancellationException0 == null) {
                cancellationException0 = new JobCancellationException(this.f(), null, this);
            }
        }
        this.cancelInternal(cancellationException0);
        return true;
    }

    public final boolean cancelCoroutine(Throwable throwable0) {
        return this.cancelImpl$kotlinx_coroutines_core(throwable0);
    }

    public final boolean cancelImpl$kotlinx_coroutines_core(Object object0) {
        Object object5;
        d1 d10;
        N n0;
        Throwable throwable3;
        Object object4;
        Object object3;
        Object object1 = Z0.access$getCOMPLETING_ALREADY$p();
        Throwable throwable0 = null;
        if(this.getOnCancelComplete$kotlinx_coroutines_core()) {
            do {
                Object object2 = this.getState$kotlinx_coroutines_core();
                if(!(object2 instanceof F0) || object2 instanceof V0 && ((V0)object2).isCompleting()) {
                    goto label_9;
                }
                object3 = this.z(object2, new F(this.h(object0), false, 2, null));
            }
            while(object3 == Z0.access$getCOMPLETING_RETRY$p());
            object1 = object3;
            goto label_10;
        label_9:
            object1 = Z0.access$getCOMPLETING_ALREADY$p();
        label_10:
            if(object1 == Z0.COMPLETING_WAITING_CHILDREN) {
                return true;
            }
        }
        if(object1 == Z0.access$getCOMPLETING_ALREADY$p()) {
            Throwable throwable1 = null;
            while(true) {
                do {
                label_14:
                    object4 = this.getState$kotlinx_coroutines_core();
                    if(object4 instanceof V0) {
                        __monitor_enter(object4);
                        try {
                            if(!((V0)object4).isSealed()) {
                                boolean z = ((V0)object4).isCancelling();
                                if(object0 != null || !z) {
                                    if(throwable1 == null) {
                                        throwable1 = this.h(object0);
                                    }
                                    ((V0)object4).addExceptionLocked(throwable1);
                                }
                                throwable3 = ((V0)object4).getRootCause();
                                if(!z) {
                                    goto label_25;
                                }
                                goto label_26;
                            }
                            goto label_31;
                        }
                        catch(Throwable throwable2) {
                            __monitor_exit(object4);
                            throw throwable2;
                        }
                    label_25:
                        throwable0 = throwable3;
                    label_26:
                        __monitor_exit(object4);
                        if(throwable0 != null) {
                            this.t(((V0)object4).getList(), throwable0);
                        }
                        n0 = Z0.access$getCOMPLETING_ALREADY$p();
                        goto label_60;
                        try {
                        label_31:
                            n0 = Z0.access$getTOO_LATE_TO_CANCEL$p();
                        }
                        catch(Throwable throwable2) {
                            __monitor_exit(object4);
                            throw throwable2;
                        }
                        __monitor_exit(object4);
                        goto label_60;
                    }
                    if(!(object4 instanceof F0)) {
                        goto label_59;
                    }
                    if(throwable1 == null) {
                        throwable1 = this.h(object0);
                    }
                    F0 f00 = (F0)object4;
                    if(!f00.isActive()) {
                        goto label_53;
                    }
                    d10 = this.n(f00);
                }
                while(d10 == null);
                V0 v00 = new V0(d10, false, throwable1);
                do {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = JobSupport.b;
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, f00, v00)) {
                        this.t(d10, throwable1);
                        n0 = Z0.access$getCOMPLETING_ALREADY$p();
                        goto label_60;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == f00);
                goto label_14;
            label_53:
                object5 = this.z(object4, new F(throwable1, false, 2, null));
                if(object5 == Z0.access$getCOMPLETING_ALREADY$p()) {
                    throw new IllegalStateException(("Cannot happen in " + object4).toString());
                }
                if(object5 == Z0.access$getCOMPLETING_RETRY$p()) {
                    goto label_14;
                }
                break;
            }
            object1 = object5;
            goto label_61;
        label_59:
            n0 = Z0.access$getTOO_LATE_TO_CANCEL$p();
        label_60:
            object1 = n0;
        }
    label_61:
        if(object1 != Z0.access$getCOMPLETING_ALREADY$p() && object1 != Z0.COMPLETING_WAITING_CHILDREN) {
            if(object1 != Z0.access$getTOO_LATE_TO_CANCEL$p()) {
                this.a(object1);
                return true;
            }
            return false;
        }
        return true;
    }

    public void cancelInternal(Throwable throwable0) {
        this.cancelImpl$kotlinx_coroutines_core(throwable0);
    }

    // 去混淆评级： 低(40)
    public boolean childCancelled(Throwable throwable0) {
        return throwable0 instanceof CancellationException ? true : this.cancelImpl$kotlinx_coroutines_core(throwable0) && this.getHandlesException$kotlinx_coroutines_core();
    }

    public final Object d(d d0) {
        T0 t00 = new T0(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), this);
        t00.initCancellability();
        u.disposeOnCancellation(t00, Q0.invokeOnCompletion$default(this, false, false, new i1(t00), 3, null));
        Object object0 = t00.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public final JobCancellationException defaultCancellationException$kotlinx_coroutines_core(String s, Throwable throwable0) {
        if(s == null) {
            s = this.f();
        }
        return new JobCancellationException(s, throwable0, this);
    }

    public static JobCancellationException defaultCancellationException$kotlinx_coroutines_core$default(JobSupport jobSupport0, String s, Throwable throwable0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
        }
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            throwable0 = null;
        }
        if(s == null) {
            s = jobSupport0.f();
        }
        return new JobCancellationException(s, throwable0, jobSupport0);
    }

    public final boolean e(Throwable throwable0) {
        if(this.q()) {
            return true;
        }
        x x0 = this.getParentHandle$kotlinx_coroutines_core();
        return x0 == null || x0 == f1.INSTANCE ? throwable0 instanceof CancellationException : x0.childCancelled(throwable0) || throwable0 instanceof CancellationException;
    }

    public String f() {
        return "Job was cancelled";
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public Object fold(Object object0, p p0) {
        return L0.fold(this, object0, p0);
    }

    public final void g(F0 f00, Object object0) {
        x x0 = this.getParentHandle$kotlinx_coroutines_core();
        if(x0 != null) {
            x0.dispose();
            this.setParentHandle$kotlinx_coroutines_core(f1.INSTANCE);
        }
        Throwable throwable0 = null;
        F f0 = object0 instanceof F ? ((F)object0) : null;
        Throwable throwable1 = f0 == null ? null : f0.cause;
        if(f00 instanceof S0) {
            try {
                ((S0)f00).invoke(throwable1);
            }
            catch(Throwable throwable2) {
                this.handleOnCompletionException$kotlinx_coroutines_core(new CompletionHandlerException("Exception in completion handler " + f00 + " for " + this, throwable2));
            }
            return;
        }
        d1 d10 = f00.getList();
        if(d10 != null) {
            Object object1 = d10.getNext();
            A.checkNotNull(object1, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for(LockFreeLinkedListNode lockFreeLinkedListNode0 = (LockFreeLinkedListNode)object1; !A.areEqual(lockFreeLinkedListNode0, d10); lockFreeLinkedListNode0 = lockFreeLinkedListNode0.getNextNode()) {
                if(lockFreeLinkedListNode0 instanceof S0) {
                    S0 s00 = (S0)lockFreeLinkedListNode0;
                    try {
                        s00.invoke(throwable1);
                    }
                    catch(Throwable throwable3) {
                        if(throwable0 == null) {
                            throwable0 = new CompletionHandlerException("Exception in completion handler " + s00 + " for " + this, throwable3);
                        }
                        else {
                            g.addSuppressed(throwable0, throwable3);
                        }
                    }
                }
            }
            if(throwable0 != null) {
                this.handleOnCompletionException$kotlinx_coroutines_core(throwable0);
            }
        }
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public k get(l l0) {
        return L0.get(this, l0);
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final CancellationException getCancellationException() {
        Object object0 = this.getState$kotlinx_coroutines_core();
        CancellationException cancellationException0 = null;
        if(object0 instanceof V0) {
            Throwable throwable0 = ((V0)object0).getRootCause();
            if(throwable0 == null) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            String s = Y.getClassSimpleName(this) + " is cancelling";
            if(throwable0 instanceof CancellationException) {
                cancellationException0 = (CancellationException)throwable0;
            }
            if(cancellationException0 == null) {
                if(s == null) {
                    s = this.f();
                }
                return new JobCancellationException(s, throwable0, this);
            }
            return cancellationException0;
        }
        if(object0 instanceof F0) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        return object0 instanceof F ? JobSupport.toCancellationException$default(this, ((F)object0).cause, null, 1, null) : new JobCancellationException(Y.getClassSimpleName(this) + " has completed normally", null, this);
    }

    @Override  // kotlinx.coroutines.h1
    public CancellationException getChildJobCancellationCause() {
        Throwable throwable0;
        Object object0 = this.getState$kotlinx_coroutines_core();
        CancellationException cancellationException0 = null;
        if(object0 instanceof V0) {
            throwable0 = ((V0)object0).getRootCause();
        }
        else if(object0 instanceof F) {
            throwable0 = ((F)object0).cause;
        }
        else if(!(object0 instanceof F0)) {
            throwable0 = null;
        }
        else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + object0).toString());
        }
        if(throwable0 instanceof CancellationException) {
            cancellationException0 = (CancellationException)throwable0;
        }
        return cancellationException0 == null ? new JobCancellationException("Parent job is " + JobSupport.y(object0), throwable0, this) : cancellationException0;
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final t getChildren() {
        return kotlin.sequences.x.sequence(new p(null) {
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                JobSupport.this = jobSupport0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.JobSupport.children.1(JobSupport.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlinx.coroutines.JobSupport.children.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                LockFreeLinkedListNode lockFreeLinkedListNode0;
                kotlinx.coroutines.internal.u u0;
                v v1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
            alab1:
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v v0 = (v)this.L$0;
                        Object object2 = JobSupport.this.getState$kotlinx_coroutines_core();
                        if(object2 instanceof y) {
                            this.label = 1;
                            if(v0.yield(((y)object2).childJob, this) == object1) {
                                return object1;
                            }
                        }
                        else if(object2 instanceof F0) {
                            d1 d10 = ((F0)object2).getList();
                            if(d10 != null) {
                                Object object3 = d10.getNext();
                                A.checkNotNull(object3, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                                v1 = v0;
                                u0 = d10;
                                lockFreeLinkedListNode0 = (LockFreeLinkedListNode)object3;
                                goto label_26;
                            }
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    case 2: {
                        lockFreeLinkedListNode0 = (LockFreeLinkedListNode)this.L$2;
                        u0 = (kotlinx.coroutines.internal.u)this.L$1;
                        v1 = (v)this.L$0;
                        r.throwOnFailure(object0);
                        while(true) {
                            while(true) {
                                lockFreeLinkedListNode0 = lockFreeLinkedListNode0.getNextNode();
                            label_26:
                                if(A.areEqual(lockFreeLinkedListNode0, u0)) {
                                    break alab1;
                                }
                                if(!(lockFreeLinkedListNode0 instanceof y)) {
                                    break;
                                }
                                this.L$0 = v1;
                                this.L$1 = u0;
                                this.L$2 = lockFreeLinkedListNode0;
                                this.label = 2;
                                if(v1.yield(((y)lockFreeLinkedListNode0).childJob, this) != object1) {
                                    break;
                                }
                                return object1;
                            }
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public final Object getCompletedInternal$kotlinx_coroutines_core() {
        Object object0 = this.getState$kotlinx_coroutines_core();
        if(object0 instanceof F0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if(object0 instanceof F) {
            throw ((F)object0).cause;
        }
        return Z0.unboxState(object0);
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object object0 = this.getState$kotlinx_coroutines_core();
        if(object0 instanceof F0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        F f0 = object0 instanceof F ? ((F)object0) : null;
        return f0 == null ? null : f0.cause;
    }

    public boolean getHandlesException$kotlinx_coroutines_core() {
        return true;
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final l getKey() {
        return N0.Key;
    }

    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return false;
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final e getOnJoin() {
        A.checkNotNull(kotlinx.coroutines.JobSupport.onJoin.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        return new kotlinx.coroutines.selects.f(this, ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.JobSupport.onJoin.1.INSTANCE, 3)), null, 4, null);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.JobSupport.onJoin.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.JobSupport.onJoin.1 INSTANCE;

            static {
                kotlinx.coroutines.JobSupport.onJoin.1.INSTANCE = new kotlinx.coroutines.JobSupport.onJoin.1();
            }

            public kotlinx.coroutines.JobSupport.onJoin.1() {
                super(3, JobSupport.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((JobSupport)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(JobSupport jobSupport0, n n0, Object object0) {
                JobSupport.access$registerSelectForOnJoin(jobSupport0, n0, object0);
            }
        }

    }

    public static void getOnJoin$annotations() {
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public N0 getParent() {
        x x0 = this.getParentHandle$kotlinx_coroutines_core();
        return x0 == null ? null : x0.getParent();
    }

    public final x getParentHandle$kotlinx_coroutines_core() {
        return (x)JobSupport.c.get(this);
    }

    public final Object getState$kotlinx_coroutines_core() {
        Object object0;
        while(true) {
            object0 = JobSupport.b.get(this);
            if(!(object0 instanceof G)) {
                break;
            }
            ((G)object0).perform(this);
        }
        return object0;
    }

    public final Throwable h(Object object0) {
        if((object0 == null ? true : object0 instanceof Throwable)) {
            return ((Throwable)object0) == null ? new JobCancellationException(this.f(), null, this) : ((Throwable)object0);
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((JobSupport)(((h1)object0))).getChildJobCancellationCause();
    }

    public void handleOnCompletionException$kotlinx_coroutines_core(Throwable throwable0) {
        throw throwable0;
    }

    public final Object i(V0 v00, Object object0) {
        Throwable throwable2;
        F f0 = object0 instanceof F ? ((F)object0) : null;
        Throwable throwable0 = f0 == null ? null : f0.cause;
        __monitor_enter(v00);
        try {
            boolean z = v00.isCancelling();
            List list0 = v00.sealLocked(throwable0);
            throwable2 = this.l(v00, list0);
            if(throwable2 != null && list0.size() > 1) {
                Set set0 = Collections.newSetFromMap(new IdentityHashMap(list0.size()));
                for(Object object1: list0) {
                    Throwable throwable3 = (Throwable)object1;
                    if(throwable3 != throwable2 && !(throwable3 instanceof CancellationException) && set0.add(throwable3)) {
                        g.addSuppressed(throwable2, throwable3);
                    }
                }
            }
        }
        catch(Throwable throwable1) {
            __monitor_exit(v00);
            throw throwable1;
        }
        __monitor_exit(v00);
        if(throwable2 != null && throwable2 != throwable0) {
            object0 = new F(throwable2, false, 2, null);
        }
        if(throwable2 != null && (this.e(throwable2) || this.o(throwable2))) {
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((F)object0).makeHandled();
        }
        if(!z) {
            this.u(throwable2);
        }
        this.v(object0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = JobSupport.b;
        Object object2 = Z0.boxIncomplete(object0);
        while(!atomicReferenceFieldUpdater0.compareAndSet(this, v00, object2) && atomicReferenceFieldUpdater0.get(this) == v00) {
        }
        this.g(v00, object0);
        return object0;
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final l0 invokeOnCompletion(U7.l l0) {
        return this.invokeOnCompletionInternal$kotlinx_coroutines_core(false, true, new H0(l0));
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final l0 invokeOnCompletion(boolean z, boolean z1, U7.l l0) {
        return this.invokeOnCompletionInternal$kotlinx_coroutines_core(z, z1, new H0(l0));
    }

    public final l0 invokeOnCompletionInternal$kotlinx_coroutines_core(boolean z, boolean z1, I0 i00) {
        Throwable throwable2;
        Object object0;
        l0 l00;
        Throwable throwable0 = null;
        if(z) {
            l00 = i00 instanceof O0 ? ((O0)i00) : null;
            if(l00 == null) {
                l00 = new J0(i00);
            }
        }
        else {
            l00 = i00 instanceof S0 ? ((S0)i00) : null;
            if(l00 == null) {
                l00 = new K0(i00);
            }
        }
        ((S0)l00).setJob(this);
        while(true) {
            while(true) {
            label_16:
                object0 = this.getState$kotlinx_coroutines_core();
                if(!(object0 instanceof o0)) {
                    break;
                }
                o0 o00 = (o0)object0;
                if(o00.isActive()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = JobSupport.b;
                    do {
                        if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, l00)) {
                            return l00;
                        }
                    }
                    while(atomicReferenceFieldUpdater0.get(this) == object0);
                }
                else {
                    d1 d10 = new d1();
                    d1 d11 = o00.isActive() ? d10 : new E0(d10);
                    while(!JobSupport.b.compareAndSet(this, o00, d11) && JobSupport.b.get(this) == o00) {
                    }
                }
            }
            if(object0 instanceof F0) {
                d1 d12 = ((F0)object0).getList();
                if(d12 == null) {
                    A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    S0 s00 = (S0)object0;
                    s00.addOneIfEmpty(new d1());
                    LockFreeLinkedListNode lockFreeLinkedListNode0 = s00.getNextNode();
                label_40:
                    if(JobSupport.b.compareAndSet(this, s00, lockFreeLinkedListNode0) || JobSupport.b.get(this) != s00) {
                        goto label_16;
                    }
                    break;
                }
                else {
                    goto label_42;
                }
            }
            goto label_74;
        }
        goto label_40;
    label_42:
        l0 l01 = f1.INSTANCE;
        if(!z || !(object0 instanceof V0)) {
            throwable2 = null;
        }
        else {
            __monitor_enter(object0);
            try {
                throwable2 = ((V0)object0).getRootCause();
                if(throwable2 == null || i00 instanceof y && !((V0)object0).isCompleting()) {
                    Y0 y00 = new Y0(((LockFreeLinkedListNode)l00), this, ((F0)object0));
                    while(true) {
                        switch(d12.getPrevNode().tryCondAddNext(((LockFreeLinkedListNode)l00), d12, y00)) {
                            case 1: {
                                goto label_53;
                            }
                            case 2: {
                                goto label_55;
                            }
                        }
                    }
                    goto label_51;
                }
                goto label_63;
            }
            catch(Throwable throwable1) {
            }
        label_51:
            __monitor_exit(object0);
            throw throwable1;
        label_53:
            boolean z2 = true;
            goto label_56;
        label_55:
            z2 = false;
        label_56:
            if(z2) {
                if(throwable2 == null) {
                    __monitor_exit(object0);
                    return l00;
                }
                l01 = l00;
            }
            else {
                __monitor_exit(object0);
                goto label_16;
            }
        label_63:
            __monitor_exit(object0);
        }
        if(throwable2 != null) {
            if(z1) {
                i00.invoke(throwable2);
            }
            return l01;
        }
        Y0 y01 = new Y0(((LockFreeLinkedListNode)l00), this, ((F0)object0));
    alab1:
        while(true) {
            switch(d12.getPrevNode().tryCondAddNext(((LockFreeLinkedListNode)l00), d12, y01)) {
                case 1: {
                    break alab1;
                }
                case 2: {
                    goto label_16;
                }
            }
        }
        return l00;
    label_74:
        if(z1) {
            F f0 = object0 instanceof F ? ((F)object0) : null;
            if(f0 != null) {
                throwable0 = f0.cause;
            }
            i00.invoke(throwable0);
        }
        return f1.INSTANCE;
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public boolean isActive() {
        Object object0 = this.getState$kotlinx_coroutines_core();
        return object0 instanceof F0 && ((F0)object0).isActive();
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final boolean isCancelled() {
        Object object0 = this.getState$kotlinx_coroutines_core();
        return object0 instanceof F || object0 instanceof V0 && ((V0)object0).isCancelling();
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final boolean isCompleted() {
        return !(this.getState$kotlinx_coroutines_core() instanceof F0);
    }

    public final boolean isCompletedExceptionally() {
        return this.getState$kotlinx_coroutines_core() instanceof F;
    }

    public final Throwable j() {
        Object object0 = this.getState$kotlinx_coroutines_core();
        if(object0 instanceof V0) {
            Throwable throwable0 = ((V0)object0).getRootCause();
            if(throwable0 == null) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            return throwable0;
        }
        if(object0 instanceof F0) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        return object0 instanceof F ? ((F)object0).cause : null;
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final Object join(d d0) {
        do {
            Object object0 = this.getState$kotlinx_coroutines_core();
            if(!(object0 instanceof F0)) {
                Q0.ensureActive(d0.getContext());
                return L.INSTANCE;
            }
        }
        while(this.x(object0) < 0);
        Object object1 = this.r(d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public final boolean k() {
        Object object0 = this.getState$kotlinx_coroutines_core();
        return object0 instanceof F && ((F)object0).getHandled();
    }

    public final Throwable l(V0 v00, List list0) {
        if(list0.isEmpty()) {
            return v00.isCancelling() ? new JobCancellationException(this.f(), null, this) : null;
        }
        Object object0 = null;
        for(Object object1: list0) {
            if(!(((Throwable)object1) instanceof CancellationException)) {
                object0 = object1;
                break;
            }
        }
        if(((Throwable)object0) != null) {
            return (Throwable)object0;
        }
        Throwable throwable0 = (Throwable)list0.get(0);
        if(throwable0 instanceof TimeoutCancellationException) {
            for(Object object2: list0) {
                if(((Throwable)object2) != throwable0 && ((Throwable)object2) instanceof TimeoutCancellationException) {
                    return ((Throwable)object2) == null ? throwable0 : ((Throwable)object2);
                }
                if(false) {
                    break;
                }
            }
            return throwable0;
        }
        return throwable0;
    }

    public final h m() {
        A.checkNotNull(JobSupport.onAwaitInternal.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        Object object0 = M.beforeCheckcastToFunctionOfArity(JobSupport.onAwaitInternal.1.INSTANCE, 3);
        A.checkNotNull(JobSupport.onAwaitInternal.2.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'param\')] kotlin.Any?, @[ParameterName(name = \'clauseResult\')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new h(this, ((q)object0), ((q)M.beforeCheckcastToFunctionOfArity(JobSupport.onAwaitInternal.2.INSTANCE, 3)), null, 8, null);
    }

    public final boolean makeCompleting$kotlinx_coroutines_core(Object object0) {
        Object object1;
        do {
            object1 = this.z(this.getState$kotlinx_coroutines_core(), object0);
            if(object1 == Z0.access$getCOMPLETING_ALREADY$p()) {
                return false;
            }
            if(object1 == Z0.COMPLETING_WAITING_CHILDREN) {
                return true;
            }
        }
        while(object1 == Z0.access$getCOMPLETING_RETRY$p());
        this.a(object1);
        return true;
    }

    public final Object makeCompletingOnce$kotlinx_coroutines_core(Object object0) {
        Throwable throwable0;
        while(true) {
            throwable0 = null;
            Object object1 = this.z(this.getState$kotlinx_coroutines_core(), object0);
            if(object1 == Z0.access$getCOMPLETING_ALREADY$p()) {
                break;
            }
            if(object1 != Z0.access$getCOMPLETING_RETRY$p()) {
                return object1;
            }
        }
        F f0 = object0 instanceof F ? ((F)object0) : null;
        if(f0 != null) {
            throwable0 = f0.cause;
        }
        throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + object0, throwable0);
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public m minusKey(l l0) {
        return L0.minusKey(this, l0);
    }

    public final d1 n(F0 f00) {
        d1 d10 = f00.getList();
        if(d10 == null) {
            if(f00 instanceof o0) {
                return new d1();
            }
            if(!(f00 instanceof S0)) {
                throw new IllegalStateException(("State should have list: " + f00).toString());
            }
            ((S0)f00).addOneIfEmpty(new d1());
            LockFreeLinkedListNode lockFreeLinkedListNode0 = ((S0)f00).getNextNode();
            while(!JobSupport.b.compareAndSet(this, ((S0)f00), lockFreeLinkedListNode0) && JobSupport.b.get(this) == ((S0)f00)) {
            }
            return null;
        }
        return d10;
    }

    public String nameString$kotlinx_coroutines_core() {
        return Y.getClassSimpleName(this);
    }

    public boolean o(Throwable throwable0) {
        return false;
    }

    public final void p(N0 n00) {
        if(n00 == null) {
            this.setParentHandle$kotlinx_coroutines_core(f1.INSTANCE);
            return;
        }
        n00.start();
        x x0 = n00.attachChild(this);
        this.setParentHandle$kotlinx_coroutines_core(x0);
        if(this.isCompleted()) {
            x0.dispose();
            this.setParentHandle$kotlinx_coroutines_core(f1.INSTANCE);
        }
    }

    @Override  // kotlinx.coroutines.z
    public final void parentCancelled(h1 h10) {
        this.cancelImpl$kotlinx_coroutines_core(h10);
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public m plus(m m0) {
        return L0.plus(this, m0);
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    @f
    public N0 plus(N0 n00) {
        return n00;
    }

    public boolean q() {
        return this instanceof kotlinx.coroutines.h;
    }

    public final Object r(d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        u.disposeOnCancellation(s0, Q0.invokeOnCompletion$default(this, false, false, new j1(s0), 3, null));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void removeNode$kotlinx_coroutines_core(S0 s00) {
        while(true) {
            Object object0 = this.getState$kotlinx_coroutines_core();
            if(!(object0 instanceof S0)) {
                break;
            }
            if(object0 != s00) {
                return;
            }
            o0 o00 = Z0.access$getEMPTY_ACTIVE$p();
            do {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = JobSupport.b;
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, o00)) {
                    return;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object0);
        }
        if(object0 instanceof F0 && ((F0)object0).getList() != null) {
            s00.remove();
        }
    }

    public static y s(LockFreeLinkedListNode lockFreeLinkedListNode0) {
        while(lockFreeLinkedListNode0.isRemoved()) {
            lockFreeLinkedListNode0 = lockFreeLinkedListNode0.getPrevNode();
        }
        do {
            do {
                lockFreeLinkedListNode0 = lockFreeLinkedListNode0.getNextNode();
            }
            while(lockFreeLinkedListNode0.isRemoved());
            if(lockFreeLinkedListNode0 instanceof y) {
                return (y)lockFreeLinkedListNode0;
            }
        }
        while(!(lockFreeLinkedListNode0 instanceof d1));
        return null;
    }

    public final void setParentHandle$kotlinx_coroutines_core(x x0) {
        JobSupport.c.set(this, x0);
    }

    @Override  // kotlinx.coroutines.N0, kotlinx.coroutines.z, kotlinx.coroutines.h1
    public final boolean start() {
    alab1:
        while(true) {
            switch(this.x(this.getState$kotlinx_coroutines_core())) {
                case 0: {
                    return false;
                }
                case 1: {
                    break alab1;
                }
            }
        }
        return true;
    }

    public final void t(d1 d10, Throwable throwable0) {
        this.u(throwable0);
        Object object0 = d10.getNext();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        LockFreeLinkedListNode lockFreeLinkedListNode0 = (LockFreeLinkedListNode)object0;
        Throwable throwable1 = null;
        while(!A.areEqual(lockFreeLinkedListNode0, d10)) {
            if(lockFreeLinkedListNode0 instanceof O0) {
                S0 s00 = (S0)lockFreeLinkedListNode0;
                try {
                    s00.invoke(throwable0);
                }
                catch(Throwable throwable2) {
                    if(throwable1 == null) {
                        throwable1 = new CompletionHandlerException("Exception in completion handler " + s00 + " for " + this, throwable2);
                    }
                    else {
                        g.addSuppressed(throwable1, throwable2);
                    }
                }
            }
            lockFreeLinkedListNode0 = lockFreeLinkedListNode0.getNextNode();
        }
        if(throwable1 != null) {
            this.handleOnCompletionException$kotlinx_coroutines_core(throwable1);
        }
        this.e(throwable0);
    }

    public static CancellationException toCancellationException$default(JobSupport jobSupport0, Throwable throwable0, String s, int v, Object object0) {
        CancellationException cancellationException0 = null;
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if((v & 1) != 0) {
            s = null;
        }
        jobSupport0.getClass();
        if(throwable0 instanceof CancellationException) {
            cancellationException0 = (CancellationException)throwable0;
        }
        if(cancellationException0 == null) {
            if(s == null) {
                s = jobSupport0.f();
            }
            return new JobCancellationException(s, throwable0, jobSupport0);
        }
        return cancellationException0;
    }

    public final String toDebugString() {
        return this.nameString$kotlinx_coroutines_core() + '{' + JobSupport.y(this.getState$kotlinx_coroutines_core()) + '}';
    }

    @Override
    public String toString() {
        return this.toDebugString() + '@' + Y.getHexAddress(this);
    }

    public void u(Throwable throwable0) {
    }

    public void v(Object object0) {
    }

    public void w() {
    }

    public final int x(Object object0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = JobSupport.b;
        if(object0 instanceof o0) {
            if(((o0)object0).isActive()) {
                return 0;
            }
            o0 o00 = Z0.access$getEMPTY_ACTIVE$p();
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, o00)) {
                    this.w();
                    return 1;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object0);
            return -1;
        }
        if(object0 instanceof E0) {
            d1 d10 = ((E0)object0).getList();
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, d10)) {
                    this.w();
                    return 1;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object0);
            return -1;
        }
        return 0;
    }

    public static String y(Object object0) {
        if(object0 instanceof V0) {
            if(((V0)object0).isCancelling()) {
                return "Cancelling";
            }
            return ((V0)object0).isCompleting() ? "Completing" : "Active";
        }
        if(object0 instanceof F0) {
            return ((F0)object0).isActive() ? "Active" : "New";
        }
        return object0 instanceof F ? "Cancelled" : "Completed";
    }

    public final Object z(Object object0, Object object1) {
        Throwable throwable1;
        y y0 = null;
        if(!(object0 instanceof F0)) {
            return Z0.access$getCOMPLETING_ALREADY$p();
        }
        if((object0 instanceof o0 || object0 instanceof S0) && !(object0 instanceof y) && !(object1 instanceof F)) {
            Object object2 = Z0.boxIncomplete(object1);
            do {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = JobSupport.b;
                if(atomicReferenceFieldUpdater0.compareAndSet(this, ((F0)object0), object2)) {
                    this.u(null);
                    this.v(object1);
                    this.g(((F0)object0), object1);
                    return object1;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == ((F0)object0));
            return Z0.access$getCOMPLETING_RETRY$p();
        }
        F0 f00 = (F0)object0;
        d1 d10 = this.n(f00);
        if(d10 == null) {
            return Z0.access$getCOMPLETING_RETRY$p();
        }
        V0 v00 = f00 instanceof V0 ? ((V0)f00) : null;
        if(v00 == null) {
            v00 = new V0(d10, false, null);
        }
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        __monitor_enter(v00);
        try {
            if(!v00.isCompleting()) {
                v00.setCompleting(true);
                if(v00 != f00) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = JobSupport.b;
                    while(true) {
                        if(atomicReferenceFieldUpdater1.compareAndSet(this, f00, v00)) {
                            break;
                        }
                        if(atomicReferenceFieldUpdater1.get(this) != f00) {
                            goto label_28;
                        }
                    }
                }
                goto label_31;
            }
            goto label_60;
        }
        catch(Throwable throwable0) {
            __monitor_exit(v00);
            throw throwable0;
        }
    label_28:
        __monitor_exit(v00);
        return Z0.access$getCOMPLETING_RETRY$p();
        try {
        label_31:
            boolean z = v00.isCancelling();
            F f0 = object1 instanceof F ? ((F)object1) : null;
            if(f0 != null) {
                v00.addExceptionLocked(f0.cause);
            }
            throwable1 = v00.getRootCause();
            if(z) {
                throwable1 = null;
            }
            ref$ObjectRef0.element = throwable1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(v00);
            throw throwable0;
        }
        __monitor_exit(v00);
        if(throwable1 != null) {
            this.t(d10, throwable1);
        }
        y y1 = f00 instanceof y ? ((y)f00) : null;
        if(y1 == null) {
            d1 d11 = f00.getList();
            if(d11 != null) {
                y0 = JobSupport.s(d11);
            }
        }
        else {
            y0 = y1;
        }
        if(y0 != null) {
            while(true) {
                U0 u00 = new U0(this, v00, y0, object1);
                if(Q0.invokeOnCompletion$default(y0.childJob, false, false, u00, 1, null) != f1.INSTANCE) {
                    return Z0.COMPLETING_WAITING_CHILDREN;
                }
                y0 = JobSupport.s(y0);
                if(y0 == null) {
                    break;
                }
            }
        }
        return this.i(v00, object1);
    label_60:
        __monitor_exit(v00);
        return Z0.access$getCOMPLETING_ALREADY$p();
    }
}

