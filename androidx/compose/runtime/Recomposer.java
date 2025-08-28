package androidx.compose.runtime;

import H.a;
import O7.f;
import U7.l;
import U7.p;
import U7.q;
import androidx.collection.o0;
import androidx.compose.runtime.collection.e;
import androidx.compose.runtime.snapshots.c;
import androidx.compose.runtime.snapshots.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.m;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.t;
import kotlinx.coroutines.D;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.M0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.P0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;
import kotlinx.coroutines.y0;

public final class Recomposer extends v {
    public static final int $stable;
    public static final g1 Companion;
    public long a;
    public final BroadcastFrameClock b;
    public final Object c;
    public N0 d;
    public Throwable e;
    public final ArrayList f;
    public List g;
    public o0 h;
    public final e i;
    public final ArrayList j;
    public final ArrayList k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public ArrayList n;
    public Set o;
    public r p;
    public int q;
    public boolean r;
    public i1 s;
    public boolean t;
    public final P u;
    public final D v;
    public final m w;
    public final j1 x;
    public static final P y;
    public static final AtomicReference z;

    static {
        Recomposer.Companion = new g1(null);
        Recomposer.$stable = 8;
        Recomposer.y = f0.MutableStateFlow(a.persistentSetOf());
        Recomposer.z = new AtomicReference(Boolean.FALSE);
    }

    public Recomposer(m m0) {
        super();
        BroadcastFrameClock broadcastFrameClock0 = new BroadcastFrameClock(new U7.a() {
            {
                Recomposer.this = recomposer0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                r r0;
                Object object0 = Recomposer.access$getStateLock$p(Recomposer.this);
                Recomposer recomposer0 = Recomposer.this;
                __monitor_enter(object0);
                try {
                    r0 = Recomposer.access$deriveStateLocked(recomposer0);
                    if(((Recomposer.State)((StateFlowImpl)Recomposer.access$get_state$p(recomposer0)).getValue()).compareTo(Recomposer.State.ShuttingDown) <= 0) {
                        throw y0.CancellationException("Recomposer shutdown; frame clock awaiter will never resume", Recomposer.access$getCloseCause$p(recomposer0));
                    }
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
                __monitor_exit(object0);
                if(r0 != null) {
                    r0.resumeWith(L.INSTANCE);
                }
            }
        });
        this.b = broadcastFrameClock0;
        this.c = new Object();
        this.f = new ArrayList();
        this.h = new o0(0, 1, null);
        this.i = new e(new N[16], 0);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.u = f0.MutableStateFlow(Recomposer.State.Inactive);
        D d0 = Q0.Job(((N0)m0.get(N0.Key)));
        ((JobSupport)d0).invokeOnCompletion(new l() {
            {
                Recomposer.this = recomposer0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                r r0;
                d d0;
                CancellationException cancellationException0 = y0.CancellationException("Recomposer effect job completed", throwable0);
                Object object0 = Recomposer.access$getStateLock$p(Recomposer.this);
                Recomposer recomposer0 = Recomposer.this;
                __monitor_enter(object0);
                try {
                    N0 n00 = Recomposer.access$getRunnerJob$p(recomposer0);
                    d0 = null;
                    if(n00 == null) {
                        Recomposer.access$setCloseCause$p(recomposer0, cancellationException0);
                        ((StateFlowImpl)Recomposer.access$get_state$p(recomposer0)).setValue(Recomposer.State.ShutDown);
                    }
                    else {
                        ((StateFlowImpl)Recomposer.access$get_state$p(recomposer0)).setValue(Recomposer.State.ShuttingDown);
                        if(!Recomposer.access$isClosed$p(recomposer0)) {
                            n00.cancel(cancellationException0);
                            goto label_14;
                        }
                        else if(Recomposer.access$getWorkContinuation$p(recomposer0) == null) {
                        label_14:
                            r0 = null;
                        }
                        else {
                            r0 = Recomposer.access$getWorkContinuation$p(recomposer0);
                        }
                        Recomposer.access$setWorkContinuation$p(recomposer0, null);
                        n00.invokeOnCompletion(new l(throwable0) {
                            final Throwable $throwable;

                            {
                                Recomposer.this = recomposer0;
                                this.$throwable = throwable0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Throwable)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(Throwable throwable0) {
                                Object object0 = Recomposer.access$getStateLock$p(Recomposer.this);
                                Recomposer recomposer0 = Recomposer.this;
                                Throwable throwable1 = this.$throwable;
                                __monitor_enter(object0);
                                try {
                                    if(throwable1 == null) {
                                        throwable1 = null;
                                    }
                                    else if(throwable0 != null) {
                                        if(throwable0 instanceof CancellationException) {
                                            throwable0 = null;
                                        }
                                        if(throwable0 != null) {
                                            g.addSuppressed(throwable1, throwable0);
                                        }
                                    }
                                    Recomposer.access$setCloseCause$p(recomposer0, throwable1);
                                    ((StateFlowImpl)Recomposer.access$get_state$p(recomposer0)).setValue(Recomposer.State.ShutDown);
                                }
                                catch(Throwable throwable2) {
                                    __monitor_exit(object0);
                                    throw throwable2;
                                }
                                __monitor_exit(object0);
                            }
                        });
                        d0 = r0;
                    }
                }
                catch(Throwable throwable1) {
                    __monitor_exit(object0);
                    throw throwable1;
                }
                __monitor_exit(object0);
                if(d0 != null) {
                    d0.resumeWith(L.INSTANCE);
                }
            }
        });
        this.v = d0;
        this.w = m0.plus(broadcastFrameClock0).plus(d0);
        this.x = new j1(this);
    }

    public static void a(c c0) {
        try {
            if(c0.apply() instanceof androidx.compose.runtime.snapshots.m) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        }
        catch(Throwable throwable0) {
            c0.dispose();
            throw throwable0;
        }
        c0.dispose();
    }

    public static final Object access$awaitWorkAvailable(Recomposer recomposer0, d d0) {
        s s1;
        if(!recomposer0.d()) {
            s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
            s0.initCancellability();
            Object object0 = Recomposer.access$getStateLock$p(recomposer0);
            __monitor_enter(object0);
            try {
                if(Recomposer.access$getHasSchedulingWork(recomposer0)) {
                    s1 = s0;
                }
                else {
                    Recomposer.access$setWorkContinuation$p(recomposer0, s0);
                    s1 = null;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            if(s1 != null) {
                s1.resumeWith(L.INSTANCE);
            }
            Object object1 = s0.getResult();
            if(object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                f.probeCoroutineSuspended(d0);
            }
            return object1 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object1;
        }
        return L.INSTANCE;
    }

    public static final void access$discardUnusedValues(Recomposer recomposer0) {
        List list1;
        Object object0 = recomposer0.c;
        __monitor_enter(object0);
        try {
            if(recomposer0.l.isEmpty()) {
                list1 = h0.emptyList();
            }
            else {
                List list0 = i0.flatten(recomposer0.l.values());
                recomposer0.l.clear();
                list1 = new ArrayList(list0.size());
                int v1 = list0.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    x0 x00 = (x0)list0.get(v2);
                    ((ArrayList)list1).add(t.to(x00, recomposer0.m.get(x00)));
                }
                recomposer0.m.clear();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        int v3 = list1.size();
        for(int v = 0; v < v3; ++v) {
            Pair pair0 = (Pair)list1.get(v);
            x0 x01 = (x0)pair0.component1();
            w0 w00 = (w0)pair0.component2();
            if(w00 != null) {
                ((z)x01.getComposition$runtime_release()).disposeUnusedMovableContent(w00);
            }
        }
    }

    public static final Throwable access$getCloseCause$p(Recomposer recomposer0) {
        return recomposer0.e;
    }

    public static final boolean access$getHasBroadcastFrameClockAwaiters(Recomposer recomposer0) {
        boolean z;
        Object object0 = recomposer0.c;
        __monitor_enter(object0);
        try {
            z = recomposer0.c();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z;
    }

    // 去混淆评级： 低(20)
    public static final boolean access$getHasConcurrentFrameWorkLocked(Recomposer recomposer0) {
        return !recomposer0.j.isEmpty() || recomposer0.c();
    }

    public static final boolean access$getHasSchedulingWork(Recomposer recomposer0) {
        return recomposer0.d();
    }

    public static final j1 access$getRecomposerInfo$p(Recomposer recomposer0) {
        return recomposer0.x;
    }

    public static final N0 access$getRunnerJob$p(Recomposer recomposer0) {
        return recomposer0.d;
    }

    public static final boolean access$getShouldKeepRecomposing(Recomposer recomposer0) {
        __monitor_enter(recomposer0.c);
        __monitor_exit(recomposer0.c);
        if(recomposer0.r) {
            for(Object object0: ((JobSupport)recomposer0.v).getChildren()) {
                if(((N0)object0).isActive()) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
            return false;
        }
        return true;
    }

    public static final r access$getWorkContinuation$p(Recomposer recomposer0) {
        return recomposer0.p;
    }

    public static final P access$get_state$p(Recomposer recomposer0) {
        return recomposer0.u;
    }

    public static final boolean access$isClosed$p(Recomposer recomposer0) {
        return recomposer0.r;
    }

    public static final N access$performRecompose(Recomposer recomposer0, N n0, o0 o00) {
        boolean z1;
        androidx.compose.runtime.snapshots.l l0;
        recomposer0.getClass();
        z z0 = (z)n0;
        if(!z0.isComposing() && !z0.isDisposed() && (recomposer0.o == null || !recomposer0.o.contains(z0))) {
            Recomposer.readObserverOf.1 recomposer$readObserverOf$10 = new Recomposer.readObserverOf.1(z0);
            Recomposer.writeObserverOf.1 recomposer$writeObserverOf$10 = new Recomposer.writeObserverOf.1(z0, o00);
            c c0 = androidx.compose.runtime.snapshots.l.Companion.takeMutableSnapshot(recomposer$readObserverOf$10, recomposer$writeObserverOf$10);
            try {
                l0 = c0.makeCurrent();
                if(o00 != null) {
                    goto label_8;
                }
                z1 = z0.recompose();
                goto label_15;
            }
            catch(Throwable throwable0) {
                Recomposer.a(c0);
                throw throwable0;
            }
            try {
            label_8:
                if(o00.isNotEmpty()) {
                    z0.prepareCompose(new Recomposer.performRecompose.1.1(o00, z0));
                }
                z1 = z0.recompose();
                goto label_15;
            }
            catch(Throwable throwable1) {
            }
            try {
                c0.restoreCurrent(l0);
                throw throwable1;
            label_15:
                c0.restoreCurrent(l0);
            }
            catch(Throwable throwable0) {
                Recomposer.a(c0);
                throw throwable0;
            }
            Recomposer.a(c0);
            return z1 ? z0 : null;
        }
        return null;
    }

    public static final Object access$recompositionRunner(Recomposer recomposer0, q q0, d d0) {
        return recomposer0.k(q0, d0);
    }

    public static final boolean access$recordComposerModifications(Recomposer recomposer0) {
        Object object2;
        List list0;
        Set set0;
        boolean z = false;
        Object object0 = recomposer0.c;
        __monitor_enter(object0);
        try {
            if(recomposer0.h.isEmpty()) {
                if(recomposer0.i.isNotEmpty() || recomposer0.c()) {
                    goto label_5;
                }
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_5:
        z = true;
    label_6:
        __monitor_exit(object0);
        return z;
        try {
        label_8:
            set0 = androidx.compose.runtime.collection.g.wrapIntoSet(recomposer0.h);
            recomposer0.h = new o0(0, 1, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        Object object1 = recomposer0.c;
        __monitor_enter(object1);
        try {
            list0 = recomposer0.e();
        }
        catch(Throwable throwable1) {
            __monitor_exit(object1);
            throw throwable1;
        }
        __monitor_exit(object1);
        try {
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ((z)(((N)list0.get(v1)))).recordModificationsOf(set0);
                if(((Recomposer.State)((StateFlowImpl)recomposer0.u).getValue()).compareTo(Recomposer.State.ShuttingDown) <= 0) {
                    break;
                }
            }
            object2 = recomposer0.c;
            __monitor_enter(object2);
        }
        catch(Throwable throwable2) {
            goto label_40;
        }
        try {
            recomposer0.h = new o0(0, 1, null);
            goto label_37;
        }
        catch(Throwable throwable3) {
            try {
                __monitor_exit(object2);
                throw throwable3;
            label_37:
                __monitor_exit(object2);
                goto label_49;
            }
            catch(Throwable throwable2) {
            }
        }
    label_40:
        Object object3 = recomposer0.c;
        __monitor_enter(object3);
        try {
            recomposer0.h.addAll(set0);
        }
        catch(Throwable throwable4) {
            __monitor_exit(object3);
            throw throwable4;
        }
        __monitor_exit(object3);
        throw throwable2;
    label_49:
        Object object4 = recomposer0.c;
        __monitor_enter(object4);
        try {
            if(recomposer0.b() != null) {
                throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
            }
            if(recomposer0.i.isNotEmpty() || recomposer0.c()) {
                z = true;
            }
        }
        catch(Throwable throwable5) {
            __monitor_exit(object4);
            throw throwable5;
        }
        __monitor_exit(object4);
        return z;
    }

    public static final void access$registerRunnerJob(Recomposer recomposer0, N0 n00) {
        Object object0 = recomposer0.c;
        __monitor_enter(object0);
        try {
            Throwable throwable1 = recomposer0.e;
            if(throwable1 != null) {
                throw throwable1;
            }
            if(((Recomposer.State)((StateFlowImpl)recomposer0.u).getValue()).compareTo(Recomposer.State.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if(recomposer0.d != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            recomposer0.d = n00;
            recomposer0.b();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public static final i1 access$resetErrorState(Recomposer recomposer0) {
        i1 i10;
        Object object0 = recomposer0.c;
        __monitor_enter(object0);
        try {
            i10 = recomposer0.s;
            if(i10 != null) {
                recomposer0.s = null;
                recomposer0.b();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return i10;
    }

    public static final void access$retryFailedCompositions(Recomposer recomposer0) {
        int v;
        __monitor_enter(recomposer0.c);
        ArrayList arrayList0 = recomposer0.n;
        recomposer0.n = null;
        __monitor_exit(recomposer0.c);
        if(arrayList0 != null) {
        alab1:
            while(true) {
                try {
                    do {
                        v = 0;
                        if(arrayList0.isEmpty()) {
                            break;
                        }
                        N n0 = (N)n0.removeLast(arrayList0);
                        if(!(n0 instanceof z)) {
                            continue alab1;
                        }
                        n0.invalidateAll();
                        n0.setContent(((z)n0).getComposable());
                    }
                    while(recomposer0.s == null);
                    break;
                }
                catch(Throwable throwable0) {
                    if(!arrayList0.isEmpty()) {
                        Object object0 = recomposer0.c;
                        __monitor_enter(object0);
                        try {
                            int v1 = arrayList0.size();
                            while(v < v1) {
                                recomposer0.l(((N)arrayList0.get(v)));
                                ++v;
                            }
                        }
                        catch(Throwable throwable1) {
                            __monitor_exit(object0);
                            throw throwable1;
                        }
                        __monitor_exit(object0);
                    }
                    throw throwable0;
                }
            }
            if(!arrayList0.isEmpty()) {
                Object object1 = recomposer0.c;
                __monitor_enter(object1);
                try {
                    int v2 = arrayList0.size();
                    while(v < v2) {
                        recomposer0.l(((N)arrayList0.get(v)));
                        ++v;
                    }
                }
                catch(Throwable throwable2) {
                    __monitor_exit(object1);
                    throw throwable2;
                }
                __monitor_exit(object1);
            }
        }
    }

    public static final Object access$runFrameLoop(Recomposer recomposer0, u0 u00, X0 x00, d d0) {
        Recomposer recomposer1;
        u0 u01;
        List list3;
        List list2;
        List list1;
        List list0;
        Recomposer.runFrameLoop.1 recomposer$runFrameLoop$10;
        recomposer0.getClass();
        if(d0 instanceof Recomposer.runFrameLoop.1) {
            recomposer$runFrameLoop$10 = (Recomposer.runFrameLoop.1)d0;
            int v = recomposer$runFrameLoop$10.label;
            if((v & 0x80000000) == 0) {
                recomposer$runFrameLoop$10 = new Recomposer.runFrameLoop.1(recomposer0, d0);
            }
            else {
                recomposer$runFrameLoop$10.label = v ^ 0x80000000;
            }
        }
        else {
            recomposer$runFrameLoop$10 = new Recomposer.runFrameLoop.1(recomposer0, d0);
        }
        Object object0 = recomposer$runFrameLoop$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(recomposer$runFrameLoop$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                list0 = new ArrayList();
                list1 = new ArrayList();
                goto label_35;
            }
            case 1: {
                list2 = (List)recomposer$runFrameLoop$10.L$4;
                list3 = (List)recomposer$runFrameLoop$10.L$3;
                x00 = (X0)recomposer$runFrameLoop$10.L$2;
                u01 = (u0)recomposer$runFrameLoop$10.L$1;
                recomposer1 = (Recomposer)recomposer$runFrameLoop$10.L$0;
                kotlin.r.throwOnFailure(object0);
                goto label_46;
            }
            case 2: {
                list2 = (List)recomposer$runFrameLoop$10.L$4;
                list3 = (List)recomposer$runFrameLoop$10.L$3;
                x00 = (X0)recomposer$runFrameLoop$10.L$2;
                u01 = (u0)recomposer$runFrameLoop$10.L$1;
                recomposer1 = (Recomposer)recomposer$runFrameLoop$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            list0 = list3;
            u00 = u01;
            list1 = list2;
            recomposer0 = recomposer1;
        label_35:
            recomposer$runFrameLoop$10.L$0 = recomposer0;
            recomposer$runFrameLoop$10.L$1 = u00;
            recomposer$runFrameLoop$10.L$2 = x00;
            recomposer$runFrameLoop$10.L$3 = list0;
            recomposer$runFrameLoop$10.L$4 = list1;
            recomposer$runFrameLoop$10.label = 1;
            if(x00.awaitFrameRequest(recomposer0.c, recomposer$runFrameLoop$10) == object1) {
                break;
            }
            recomposer1 = recomposer0;
            list2 = list1;
            u01 = u00;
            list3 = list0;
        label_46:
            Recomposer.runFrameLoop.2 recomposer$runFrameLoop$20 = new Recomposer.runFrameLoop.2(recomposer1, list3, list2, x00);
            recomposer$runFrameLoop$10.L$0 = recomposer1;
            recomposer$runFrameLoop$10.L$1 = u01;
            recomposer$runFrameLoop$10.L$2 = x00;
            recomposer$runFrameLoop$10.L$3 = list3;
            recomposer$runFrameLoop$10.L$4 = list2;
            recomposer$runFrameLoop$10.label = 2;
        }
        while(u01.withFrameNanos(recomposer$runFrameLoop$20, recomposer$runFrameLoop$10) != object1);
        return object1;
    }

    public static final void access$setCloseCause$p(Recomposer recomposer0, Throwable throwable0) {
        recomposer0.e = throwable0;
    }

    public static final void access$setRunnerJob$p(Recomposer recomposer0, N0 n00) {
        recomposer0.d = n00;
    }

    public static final void access$setWorkContinuation$p(Recomposer recomposer0, r r0) {
        recomposer0.p = r0;
    }

    public final l1 asRecomposerInfo() {
        return this.x;
    }

    public final Object awaitIdle(d d0) {
        Object object0 = j.collect(j.takeWhile(this.getCurrentState(), new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.runtime.Recomposer.awaitIdle.2(d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(Recomposer.State recomposer$State0, d d0) {
                return ((androidx.compose.runtime.Recomposer.awaitIdle.2)this.create(recomposer$State0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Recomposer.State)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return ((Recomposer.State)this.L$0).compareTo(Recomposer.State.Idle) <= 0 ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
            }
        }), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final r b() {
        Recomposer.State recomposer$State0;
        StateFlowImpl stateFlowImpl0 = (StateFlowImpl)this.u;
        int v = ((Recomposer.State)stateFlowImpl0.getValue()).compareTo(Recomposer.State.ShuttingDown);
        ArrayList arrayList0 = this.k;
        ArrayList arrayList1 = this.j;
        e e0 = this.i;
        if(v <= 0) {
            this.f.clear();
            this.g = h0.emptyList();
            this.h = new o0(0, 1, null);
            e0.clear();
            arrayList1.clear();
            arrayList0.clear();
            this.n = null;
            r r0 = this.p;
            if(r0 != null) {
                kotlinx.coroutines.q.cancel$default(r0, null, 1, null);
            }
            this.p = null;
            this.s = null;
            return null;
        }
        if(this.s != null) {
            recomposer$State0 = Recomposer.State.Inactive;
        }
        else if(this.d == null) {
            this.h = new o0(0, 1, null);
            e0.clear();
            recomposer$State0 = this.c() ? Recomposer.State.InactivePendingWork : Recomposer.State.Inactive;
        }
        else {
            recomposer$State0 = e0.isNotEmpty() || this.h.isNotEmpty() || !arrayList1.isEmpty() || !arrayList0.isEmpty() || this.q > 0 || this.c() ? Recomposer.State.PendingWork : Recomposer.State.Idle;
        }
        stateFlowImpl0.setValue(recomposer$State0);
        if(recomposer$State0 == Recomposer.State.PendingWork) {
            r r1 = this.p;
            this.p = null;
            return r1;
        }
        return null;
    }

    // 去混淆评级： 低(20)
    public final boolean c() {
        return !this.t && this.b.getHasAwaiters();
    }

    public final void cancel() {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(((Recomposer.State)((StateFlowImpl)this.u).getValue()).compareTo(Recomposer.State.Idle) >= 0) {
                ((StateFlowImpl)this.u).setValue(Recomposer.State.ShuttingDown);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        L0.cancel$default(this.v, null, 1, null);
    }

    public final void close() {
        if(((P0)this.v).complete()) {
            __monitor_enter(this.c);
            this.r = true;
            __monitor_exit(this.c);
        }
    }

    @Override  // androidx.compose.runtime.v
    public void composeInitial$runtime_release(N n0, p p0) {
        k k0;
        z z0 = (z)n0;
        boolean z1 = z0.isComposing();
        try {
            k0 = androidx.compose.runtime.snapshots.l.Companion;
            c c0 = k0.takeMutableSnapshot(new Recomposer.readObserverOf.1(z0), new Recomposer.writeObserverOf.1(z0, null));
            try {
                androidx.compose.runtime.snapshots.l l0 = c0.makeCurrent();
                try {
                    z0.composeContent(p0);
                }
                catch(Throwable throwable1) {
                    c0.restoreCurrent(l0);
                    throw throwable1;
                }
                c0.restoreCurrent(l0);
            }
            catch(Throwable throwable0) {
                Recomposer.a(c0);
                throw throwable0;
            }
            Recomposer.a(c0);
        }
        catch(Exception exception0) {
            this.i(exception0, z0, true);
            return;
        }
        if(!z1) {
            k0.notifyObjectsInitialized();
        }
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(((Recomposer.State)((StateFlowImpl)this.u).getValue()).compareTo(Recomposer.State.ShuttingDown) > 0 && !this.e().contains(z0)) {
                this.f.add(z0);
                this.g = null;
            }
        }
        catch(Throwable throwable2) {
            __monitor_exit(object0);
            throw throwable2;
        }
        __monitor_exit(object0);
        try {
            this.f(z0);
        }
        catch(Exception exception1) {
            this.i(exception1, z0, true);
            return;
        }
        try {
            z0.applyChanges();
            z0.applyLateChanges();
        }
        catch(Exception exception2) {
            Recomposer.j(this, exception2, false, 6);
            return;
        }
        if(!z1) {
            k0.notifyObjectsInitialized();
        }
    }

    public final boolean d() {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(this.h.isNotEmpty() || this.i.isNotEmpty() || this.c()) {
                goto label_9;
            }
            else {
                goto label_7;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_7:
        boolean z = false;
        goto label_10;
    label_9:
        z = true;
    label_10:
        __monitor_exit(object0);
        return z;
    }

    @Override  // androidx.compose.runtime.v
    public void deletedMovableContent$runtime_release(x0 x00) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            RecomposerKt.addMultiValue(this.l, x00.getContent$runtime_release(), x00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final List e() {
        List list0 = this.g;
        if(list0 == null) {
            ArrayList arrayList0 = this.f;
            list0 = arrayList0.isEmpty() ? h0.emptyList() : new ArrayList(arrayList0);
            this.g = list0;
        }
        return list0;
    }

    public final void f(N n0) {
        int v1;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            ArrayList arrayList0 = this.k;
            int v = arrayList0.size();
            v1 = 0;
            while(true) {
                if(v1 >= v) {
                    goto label_21;
                }
                if(A.areEqual(((x0)arrayList0.get(v1)).getComposition$runtime_release(), n0)) {
                    break;
                }
                ++v1;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        ArrayList arrayList1 = new ArrayList();
        Recomposer.g(arrayList1, this, n0);
        while(!arrayList1.isEmpty()) {
            this.h(arrayList1, null);
            Recomposer.g(arrayList1, this, n0);
        }
        return;
    label_21:
        __monitor_exit(object0);
    }

    public static final void g(ArrayList arrayList0, Recomposer recomposer0, N n0) {
        arrayList0.clear();
        Object object0 = recomposer0.c;
        __monitor_enter(object0);
        try {
            Iterator iterator0 = recomposer0.k.iterator();
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                x0 x00 = (x0)object1;
                if(A.areEqual(x00.getComposition$runtime_release(), n0)) {
                    arrayList0.add(x00);
                    iterator0.remove();
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final long getChangeCount() {
        return this.a;
    }

    @Override  // androidx.compose.runtime.v
    public boolean getCollectingCallByInformation$runtime_release() {
        return ((Boolean)Recomposer.z.get()).booleanValue();
    }

    @Override  // androidx.compose.runtime.v
    public boolean getCollectingParameterInformation$runtime_release() {
        return false;
    }

    @Override  // androidx.compose.runtime.v
    public boolean getCollectingSourceInformation$runtime_release() {
        return false;
    }

    @Override  // androidx.compose.runtime.v
    public int getCompoundHashKey$runtime_release() {
        return 1000;
    }

    public final e0 getCurrentState() {
        return this.u;
    }

    @Override  // androidx.compose.runtime.v
    public m getEffectCoroutineContext() {
        return this.w;
    }

    public final boolean getHasPendingWork() {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(this.h.isNotEmpty() || this.i.isNotEmpty() || this.q > 0 || !this.j.isEmpty() || this.c()) {
                goto label_9;
            }
            else {
                goto label_7;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_7:
        boolean z = false;
        goto label_10;
    label_9:
        z = true;
    label_10:
        __monitor_exit(object0);
        return z;
    }

    @Override  // androidx.compose.runtime.v
    public m getRecomposeCoroutineContext$runtime_release() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final h getState() {
        return this.getCurrentState();
    }

    @kotlin.f
    public static void getState$annotations() {
    }

    public final List h(List list0, o0 o00) {
        Object object4;
        ArrayList arrayList1;
        ArrayList arrayList0;
        Object object3;
        androidx.compose.runtime.snapshots.l l0;
        HashMap hashMap0 = new HashMap(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = list0.get(v1);
            N n0 = ((x0)object0).getComposition$runtime_release();
            Object object1 = hashMap0.get(n0);
            if(object1 == null) {
                object1 = new ArrayList();
                hashMap0.put(n0, object1);
            }
            ((ArrayList)object1).add(object0);
        }
        for(Object object2: hashMap0.entrySet()) {
            N n1 = (N)((Map.Entry)object2).getKey();
            List list1 = (List)((Map.Entry)object2).getValue();
            z z0 = (z)n1;
            androidx.compose.runtime.t.runtimeCheck(!z0.isComposing());
            Recomposer.readObserverOf.1 recomposer$readObserverOf$10 = new Recomposer.readObserverOf.1(z0);
            Recomposer.writeObserverOf.1 recomposer$writeObserverOf$10 = new Recomposer.writeObserverOf.1(z0, o00);
            c c0 = androidx.compose.runtime.snapshots.l.Companion.takeMutableSnapshot(recomposer$readObserverOf$10, recomposer$writeObserverOf$10);
            try {
                l0 = c0.makeCurrent();
            }
            catch(Throwable throwable0) {
                Recomposer.a(c0);
                throw throwable0;
            }
            try {
                object3 = this.c;
                __monitor_enter(object3);
            }
            catch(Throwable throwable1) {
                goto label_82;
            }
            try {
                arrayList0 = new ArrayList(list1.size());
                int v2 = list1.size();
                int v3 = 0;
                while(true) {
                    if(v3 >= v2) {
                        goto label_37;
                    }
                    x0 x00 = (x0)list1.get(v3);
                    arrayList0.add(t.to(x00, RecomposerKt.removeLastMultiValue(this.l, x00.getContent$runtime_release())));
                    ++v3;
                }
            }
            catch(Throwable throwable2) {
                try {
                    __monitor_exit(object3);
                    throw throwable2;
                label_37:
                    __monitor_exit(object3);
                    int v4 = arrayList0.size();
                    int v5 = 0;
                alab1:
                    while(true) {
                        if(v5 >= v4) {
                            goto label_79;
                        }
                        if(((Pair)arrayList0.get(v5)).getSecond() == null) {
                            ++v5;
                        }
                        else {
                            int v6 = arrayList0.size();
                            int v7 = 0;
                            while(true) {
                                if(v7 >= v6) {
                                    goto label_79;
                                }
                                if(((Pair)arrayList0.get(v7)).getSecond() != null) {
                                    ++v7;
                                    continue;
                                }
                                arrayList1 = new ArrayList(arrayList0.size());
                                int v8 = arrayList0.size();
                                for(int v9 = 0; v9 < v8; ++v9) {
                                    Pair pair0 = (Pair)arrayList0.get(v9);
                                    x0 x01 = pair0.getSecond() == null ? ((x0)pair0.getFirst()) : null;
                                    if(x01 != null) {
                                        arrayList1.add(x01);
                                    }
                                }
                                object4 = this.c;
                                __monitor_enter(object4);
                                break alab1;
                            }
                        }
                    }
                }
                catch(Throwable throwable1) {
                    goto label_82;
                }
            }
            try {
                n0.addAll(this.k, arrayList1);
                goto label_67;
            }
            catch(Throwable throwable3) {
                try {
                    __monitor_exit(object4);
                    throw throwable3;
                label_67:
                    __monitor_exit(object4);
                    ArrayList arrayList2 = new ArrayList(arrayList0.size());
                    int v10 = arrayList0.size();
                    for(int v11 = 0; v11 < v10; ++v11) {
                        Object object5 = arrayList0.get(v11);
                        if(((Pair)object5).getSecond() != null) {
                            arrayList2.add(object5);
                        }
                    }
                    arrayList0 = arrayList2;
                label_79:
                    z0.insertMovableContent(arrayList0);
                    goto label_84;
                }
                catch(Throwable throwable1) {
                }
            }
            try {
            label_82:
                c0.restoreCurrent(l0);
                throw throwable1;
            label_84:
                c0.restoreCurrent(l0);
            }
            catch(Throwable throwable0) {
                Recomposer.a(c0);
                throw throwable0;
            }
            Recomposer.a(c0);
        }
        return s0.toList(hashMap0.keySet());
    }

    public final void i(Exception exception0, N n0, boolean z) {
        if(((Boolean)Recomposer.z.get()).booleanValue() && !(exception0 instanceof ComposeRuntimeError)) {
            Object object0 = this.c;
            __monitor_enter(object0);
            try {
                b.logError("Error was captured in composition while live edit was enabled.", exception0);
                this.j.clear();
                this.i.clear();
                this.h = new o0(0, 1, null);
                this.k.clear();
                this.l.clear();
                this.m.clear();
                this.s = new i1(z, exception0);
                if(n0 != null) {
                    this.l(n0);
                }
                this.b();
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            return;
        }
        Object object1 = this.c;
        __monitor_enter(object1);
        try {
            i1 i10 = this.s;
            if(i10 != null) {
                throw i10.getCause();
            }
            this.s = new i1(false, exception0);
        }
        catch(Throwable throwable1) {
            __monitor_exit(object1);
            throw throwable1;
        }
        __monitor_exit(object1);
        throw exception0;
    }

    @Override  // androidx.compose.runtime.v
    public void insertMovableContent$runtime_release(x0 x00) {
        r r0;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            this.k.add(x00);
            r0 = this.b();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(r0 != null) {
            r0.resumeWith(L.INSTANCE);
        }
    }

    @Override  // androidx.compose.runtime.v
    public void invalidate$runtime_release(N n0) {
        r r0;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(this.i.contains(n0)) {
                r0 = null;
            }
            else {
                this.i.add(n0);
                r0 = this.b();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(r0 != null) {
            r0.resumeWith(L.INSTANCE);
        }
    }

    @Override  // androidx.compose.runtime.v
    public void invalidateScope$runtime_release(RecomposeScopeImpl recomposeScopeImpl0) {
        r r0;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            this.h.add(recomposeScopeImpl0);
            r0 = this.b();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(r0 != null) {
            r0.resumeWith(L.INSTANCE);
        }
    }

    public static void j(Recomposer recomposer0, Exception exception0, boolean z, int v) {
        if((v & 4) != 0) {
            z = false;
        }
        recomposer0.i(exception0, null, z);
    }

    public final Object join(d d0) {
        Object object0 = j.first(this.getCurrentState(), new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.runtime.Recomposer.join.2(d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(Recomposer.State recomposer$State0, d d0) {
                return ((androidx.compose.runtime.Recomposer.join.2)this.create(recomposer$State0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Recomposer.State)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return ((Recomposer.State)this.L$0) == Recomposer.State.ShutDown ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object k(q q0, d d0) {
        Recomposer.recompositionRunner.2 recomposer$recompositionRunner$20 = new Recomposer.recompositionRunner.2(this, q0, MonotonicFrameClockKt.getMonotonicFrameClock(d0.getContext()), null);
        Object object0 = kotlinx.coroutines.j.withContext(this.b, recomposer$recompositionRunner$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void l(N n0) {
        ArrayList arrayList0 = this.n;
        if(arrayList0 == null) {
            arrayList0 = new ArrayList();
            this.n = arrayList0;
        }
        if(!arrayList0.contains(n0)) {
            arrayList0.add(n0);
        }
        this.f.remove(n0);
        this.g = null;
    }

    @Override  // androidx.compose.runtime.v
    public void movableContentStateReleased$runtime_release(x0 x00, w0 w00) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            this.m.put(x00, w00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // androidx.compose.runtime.v
    public w0 movableContentStateResolve$runtime_release(x0 x00) {
        w0 w00;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            w00 = (w0)this.m.remove(x00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return w00;
    }

    public final void pauseCompositionFrameClock() {
        __monitor_enter(this.c);
        this.t = true;
        __monitor_exit(this.c);
    }

    @Override  // androidx.compose.runtime.v
    public void recordInspectionTable$runtime_release(Set set0) {
    }

    @Override  // androidx.compose.runtime.v
    public void registerComposition$runtime_release(N n0) {
    }

    @Override  // androidx.compose.runtime.v
    public void reportRemovedComposition$runtime_release(N n0) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            Set set0 = this.o;
            if(set0 == null) {
                set0 = new LinkedHashSet();
                this.o = set0;
            }
            set0.add(n0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void resumeCompositionFrameClock() {
        r r0;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            if(this.t) {
                this.t = false;
                r0 = this.b();
            }
            else {
                r0 = null;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(r0 != null) {
            r0.resumeWith(L.INSTANCE);
        }
    }

    public final Object runRecomposeAndApplyChanges(d d0) {
        Object object0 = this.k(new q(null) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            int label;

            {
                Recomposer.this = recomposer0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((u0)object1), ((d)object2));
            }

            public final Object invoke(V v0, u0 u00, d d0) {
                androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2 recomposer$runRecomposeAndApplyChanges$20 = new androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2(Recomposer.this, d0);
                recomposer$runRecomposeAndApplyChanges$20.L$0 = u00;
                return recomposer$runRecomposeAndApplyChanges$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                o0 o016;
                o0 o015;
                o0 o010;
                o0 o09;
                o0 o08;
                Set set2;
                List list8;
                List list7;
                List list6;
                o0 o03;
                Set set0;
                o0 o02;
                o0 o01;
                o0 o00;
                List list2;
                List list1;
                List list0;
                u0 u00;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        u00 = (u0)this.L$0;
                        list0 = new ArrayList();
                        list1 = new ArrayList();
                        list2 = new ArrayList();
                        o00 = androidx.collection.y0.mutableScatterSetOf();
                        o01 = androidx.collection.y0.mutableScatterSetOf();
                        o02 = new o0(0, 1, null);
                        set0 = androidx.compose.runtime.collection.g.wrapIntoSet(o02);
                        o03 = androidx.collection.y0.mutableScatterSetOf();
                        goto label_56;
                    }
                    case 1: {
                        o0 o04 = (o0)this.L$8;
                        Set set1 = (Set)this.L$7;
                        o0 o05 = (o0)this.L$6;
                        o0 o06 = (o0)this.L$5;
                        o0 o07 = (o0)this.L$4;
                        List list3 = (List)this.L$3;
                        List list4 = (List)this.L$2;
                        List list5 = (List)this.L$1;
                        u0 u01 = (u0)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        list6 = list3;
                        list7 = list4;
                        list8 = list5;
                        set2 = set1;
                        o02 = o05;
                        o08 = o06;
                        o09 = o04;
                        u00 = u01;
                        o010 = o07;
                        goto label_76;
                    }
                    case 2: {
                        o0 o011 = (o0)this.L$8;
                        Set set3 = (Set)this.L$7;
                        o0 o012 = (o0)this.L$6;
                        o0 o013 = (o0)this.L$5;
                        o0 o014 = (o0)this.L$4;
                        List list9 = (List)this.L$3;
                        List list10 = (List)this.L$2;
                        List list11 = (List)this.L$1;
                        u0 u02 = (u0)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        o015 = o014;
                        o016 = o012;
                        list1 = list10;
                        o03 = o011;
                        u00 = u02;
                        set0 = set3;
                        list0 = list11;
                        o01 = o013;
                        list2 = list9;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            alab1:
                while(true) {
                    Recomposer.access$discardUnusedValues(Recomposer.this);
                    o00 = o015;
                    o02 = o016;
                    while(true) {
                    label_56:
                        if(!Recomposer.access$getShouldKeepRecomposing(Recomposer.this)) {
                            break alab1;
                        }
                        this.L$0 = u00;
                        this.L$1 = list0;
                        this.L$2 = list1;
                        this.L$3 = list2;
                        this.L$4 = o00;
                        this.L$5 = o01;
                        this.L$6 = o02;
                        this.L$7 = set0;
                        this.L$8 = o03;
                        this.label = 1;
                        if(Recomposer.access$awaitWorkAvailable(Recomposer.this, this) == object1) {
                            return object1;
                        }
                        list8 = list0;
                        list7 = list1;
                        list6 = list2;
                        o09 = o03;
                        o010 = o00;
                        o08 = o01;
                        set2 = set0;
                    label_76:
                        if(Recomposer.access$recordComposerModifications(Recomposer.this)) {
                            o015 = o010;
                            androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2.1 recomposer$runRecomposeAndApplyChanges$2$10 = new l(o02, o09, list8, list7, o010, list6, o08, set2) {
                                final o0 $alreadyComposed;
                                final o0 $modifiedValues;
                                final Set $modifiedValuesSet;
                                final List $toApply;
                                final o0 $toComplete;
                                final List $toInsert;
                                final o0 $toLateApply;
                                final List $toRecompose;

                                {
                                    Recomposer.this = recomposer0;
                                    this.$modifiedValues = o00;
                                    this.$alreadyComposed = o01;
                                    this.$toRecompose = list0;
                                    this.$toInsert = list1;
                                    this.$toLateApply = o02;
                                    this.$toApply = list2;
                                    this.$toComplete = o03;
                                    this.$modifiedValuesSet = set0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((Number)object0).longValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(long v) {
                                    long[] arr_v;
                                    Object object4;
                                    List list4;
                                    N n1;
                                    N n0;
                                    o0 o08;
                                    int v20;
                                    o0 o07;
                                    o0 o06;
                                    Object object3;
                                    long v9;
                                    int v8;
                                    int v7;
                                    Object[] arr_object1;
                                    o0 o05;
                                    o0 o04;
                                    List list3;
                                    Object object2;
                                    if(Recomposer.access$getHasBroadcastFrameClockAwaiters(Recomposer.this)) {
                                        e2 e20 = e2.INSTANCE;
                                        Object object0 = e20.beginSection("Recomposer:animation");
                                        try {
                                            Recomposer.this.b.sendFrame(v);
                                            androidx.compose.runtime.snapshots.l.Companion.sendApplyNotifications();
                                        }
                                        catch(Throwable throwable0) {
                                            e2.INSTANCE.endSection(object0);
                                            throw throwable0;
                                        }
                                        e20.endSection(object0);
                                    }
                                    Recomposer recomposer0 = Recomposer.this;
                                    o0 o00 = this.$modifiedValues;
                                    o0 o01 = this.$alreadyComposed;
                                    List list0 = this.$toRecompose;
                                    List list1 = this.$toInsert;
                                    o0 o02 = this.$toLateApply;
                                    List list2 = this.$toApply;
                                    o0 o03 = this.$toComplete;
                                    Set set0 = this.$modifiedValuesSet;
                                    Object object1 = e2.INSTANCE.beginSection("Recomposer:recompose");
                                    try {
                                        Recomposer.access$recordComposerModifications(recomposer0);
                                        object2 = recomposer0.c;
                                        __monitor_enter(object2);
                                    }
                                    catch(Throwable throwable1) {
                                        e2.INSTANCE.endSection(object1);
                                        throw throwable1;
                                    }
                                    try {
                                        e e0 = recomposer0.i;
                                        int v1 = e0.getSize();
                                        if(v1 > 0) {
                                            Object[] arr_object = e0.getContent();
                                            int v2 = 0;
                                            while(true) {
                                                list0.add(((N)arr_object[v2]));
                                                ++v2;
                                                if(v2 >= v1) {
                                                    break;
                                                }
                                            }
                                        }
                                        recomposer0.i.clear();
                                        goto label_36;
                                    }
                                    catch(Throwable throwable2) {
                                    }
                                    try {
                                        __monitor_exit(object2);
                                        throw throwable2;
                                    label_36:
                                        __monitor_exit(object2);
                                        o00.clear();
                                        o01.clear();
                                        while(true) {
                                        label_39:
                                            if(list0.isEmpty() && list1.isEmpty()) {
                                                if(!list2.isEmpty()) {
                                                    recomposer0.a = recomposer0.getChangeCount() + 1L;
                                                    break;
                                                }
                                                goto label_64;
                                            }
                                            goto label_157;
                                        }
                                    }
                                    catch(Throwable throwable1) {
                                        e2.INSTANCE.endSection(object1);
                                        throw throwable1;
                                    }
                                    try {
                                        try {
                                            int v3 = list2.size();
                                            for(int v4 = 0; v4 < v3; ++v4) {
                                                o03.add(((N)list2.get(v4)));
                                            }
                                            int v5 = list2.size();
                                            int v6 = 0;
                                            while(true) {
                                                if(v6 >= v5) {
                                                    goto label_63;
                                                }
                                                ((z)(((N)list2.get(v6)))).applyChanges();
                                                ++v6;
                                            }
                                        }
                                        catch(Exception exception0) {
                                        }
                                        Recomposer.j(recomposer0, exception0, false, 6);
                                        androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2.invokeSuspend$clearRecompositionState(recomposer0, list0, list1, list2, o02, o03, o00, o01);
                                    }
                                    catch(Throwable throwable3) {
                                        goto label_61;
                                    }
                                    try {
                                        list2.clear();
                                        goto label_240;
                                    label_61:
                                        list2.clear();
                                        throw throwable3;
                                    label_63:
                                        list2.clear();
                                    label_64:
                                        if(!o02.isNotEmpty()) {
                                            list3 = list1;
                                            o04 = o00;
                                            o05 = o01;
                                            goto label_113;
                                        }
                                    }
                                    catch(Throwable throwable1) {
                                        e2.INSTANCE.endSection(object1);
                                        throw throwable1;
                                    }
                                    try {
                                        list3 = list1;
                                        o03.plusAssign(o02);
                                        arr_object1 = o02.elements;
                                        arr_v = o02.metadata;
                                        v7 = arr_v.length - 2;
                                        list3 = list1;
                                        if(v7 >= 0) {
                                            v8 = 0;
                                            while(true) {
                                                v9 = arr_v[v8];
                                                o04 = o00;
                                                o05 = o01;
                                                goto label_85;
                                            }
                                        }
                                        else {
                                            goto label_110;
                                        }
                                        goto label_112;
                                    }
                                    catch(Exception exception1) {
                                    }
                                    catch(Throwable throwable4) {
                                        goto label_99;
                                    }
                                    o04 = o00;
                                    o05 = o01;
                                    goto label_94;
                                label_85:
                                    if((~v9 << 7 & v9 & 0x8080808080808080L) == 0x8080808080808080L) {
                                        goto label_105;
                                    }
                                    int v10 = 8 - (~(v8 - v7) >>> 0x1F);
                                    long v11 = v9;
                                    int v12 = 0;
                                    while(true) {
                                        if(v12 >= v10) {
                                            goto label_104;
                                        }
                                        if((v11 & 0xFFL) < 0x80L) {
                                            try {
                                                ((z)(((N)arr_object1[(v8 << 3) + v12]))).applyLateChanges();
                                                v11 >>= 8;
                                                ++v12;
                                                continue;
                                            }
                                            catch(Exception exception1) {
                                            }
                                            catch(Throwable throwable4) {
                                                goto label_99;
                                            }
                                            try {
                                            label_94:
                                                Recomposer.j(recomposer0, exception1, false, 6);
                                                androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2.invokeSuspend$clearRecompositionState(recomposer0, list0, list3, list2, o02, o03, o04, o05);
                                            }
                                            catch(Throwable throwable4) {
                                                goto label_99;
                                            }
                                            try {
                                                o02.clear();
                                                goto label_240;
                                            label_99:
                                                o02.clear();
                                                throw throwable4;
                                            label_104:
                                                if(v10 == 8) {
                                                label_105:
                                                    if(v8 != v7) {
                                                        ++v8;
                                                        o00 = o04;
                                                        o01 = o05;
                                                        v9 = arr_v[v8];
                                                        o04 = o00;
                                                        o05 = o01;
                                                        goto label_85;
                                                    label_110:
                                                        o04 = o00;
                                                        o05 = o01;
                                                    }
                                                }
                                            label_112:
                                                o02.clear();
                                            label_113:
                                                if(o03.isNotEmpty()) {
                                                    break;
                                                }
                                                goto label_143;
                                            }
                                            catch(Throwable throwable1) {
                                                e2.INSTANCE.endSection(object1);
                                                throw throwable1;
                                            }
                                        }
                                        v11 >>= 8;
                                        ++v12;
                                    }
                                    try {
                                        Object[] arr_object2 = o03.elements;
                                        long[] arr_v1 = o03.metadata;
                                        int v13 = arr_v1.length - 2;
                                        if(v13 >= 0) {
                                            int v14 = 0;
                                            while(true) {
                                                long v15 = arr_v1[v14];
                                                if((~v15 << 7 & v15 & 0x8080808080808080L) == 0x8080808080808080L) {
                                                    goto label_131;
                                                }
                                                int v16 = 8 - (~(v14 - v13) >>> 0x1F);
                                                long v17 = v15;
                                                for(int v18 = 0; v18 < v16; ++v18) {
                                                    if((v17 & 0xFFL) < 0x80L) {
                                                        ((z)(((N)arr_object2[(v14 << 3) + v18]))).changesApplied();
                                                    }
                                                    v17 >>= 8;
                                                }
                                                if(v16 == 8) {
                                                label_131:
                                                    if(v14 != v13) {
                                                        try {
                                                            try {
                                                                ++v14;
                                                                continue;
                                                            }
                                                            catch(Exception exception2) {
                                                            }
                                                        label_135:
                                                            Recomposer.j(recomposer0, exception2, false, 6);
                                                            androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2.invokeSuspend$clearRecompositionState(recomposer0, list0, list3, list2, o02, o03, o04, o05);
                                                            goto label_137;
                                                        }
                                                        catch(Throwable throwable5) {
                                                            goto label_140;
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                        goto label_142;
                                    }
                                    catch(Exception exception2) {
                                        goto label_135;
                                    }
                                    catch(Throwable throwable5) {
                                        goto label_140;
                                    }
                                    try {
                                    label_137:
                                        o03.clear();
                                        goto label_240;
                                    label_140:
                                        o03.clear();
                                        throw throwable5;
                                    label_142:
                                        o03.clear();
                                    label_143:
                                        object3 = recomposer0.c;
                                        __monitor_enter(object3);
                                    }
                                    catch(Throwable throwable1) {
                                        e2.INSTANCE.endSection(object1);
                                        throw throwable1;
                                    }
                                    try {
                                        recomposer0.b();
                                        goto label_150;
                                    }
                                    catch(Throwable throwable6) {
                                        try {
                                            __monitor_exit(object3);
                                            throw throwable6;
                                        label_150:
                                            __monitor_exit(object3);
                                            androidx.compose.runtime.snapshots.l.Companion.notifyObjectsInitialized();
                                            o05.clear();
                                            o04.clear();
                                            recomposer0.o = null;
                                        }
                                        catch(Throwable throwable1) {
                                            e2.INSTANCE.endSection(object1);
                                            throw throwable1;
                                        }
                                    }
                                    e2.INSTANCE.endSection(object1);
                                    return;
                                    try {
                                    label_157:
                                        o06 = o00;
                                        o07 = o01;
                                    }
                                    catch(Throwable throwable1) {
                                        e2.INSTANCE.endSection(object1);
                                        throw throwable1;
                                    }
                                    try {
                                        int v19 = list0.size();
                                        v20 = 0;
                                    }
                                    catch(Throwable throwable7) {
                                        goto label_190;
                                    }
                                    while(true) {
                                        if(v20 < v19) {
                                            try {
                                                o08 = o06;
                                                n0 = (N)list0.get(v20);
                                                o08 = o06;
                                                n1 = Recomposer.access$performRecompose(recomposer0, n0, o08);
                                                goto label_170;
                                            }
                                            catch(Exception exception3) {
                                            }
                                            catch(Throwable throwable7) {
                                                goto label_190;
                                            }
                                            o0 o09 = o07;
                                            goto label_184;
                                        label_170:
                                            if(n1 != null) {
                                                try {
                                                    list2.add(n1);
                                                    goto label_177;
                                                }
                                                catch(Exception exception3) {
                                                }
                                                catch(Throwable throwable7) {
                                                    goto label_190;
                                                }
                                                list4 = list1;
                                                o09 = o07;
                                                goto label_185;
                                            }
                                            try {
                                            label_177:
                                                o09 = o07;
                                                o09.add(n0);
                                                ++v20;
                                                o06 = o08;
                                                o07 = o09;
                                                continue;
                                            }
                                            catch(Exception exception3) {
                                            }
                                            catch(Throwable throwable7) {
                                                goto label_190;
                                            }
                                        label_184:
                                            list4 = list1;
                                            try {
                                            label_185:
                                                Recomposer.j(recomposer0, exception3, true, 2);
                                                androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2.invokeSuspend$clearRecompositionState(recomposer0, list0, list4, list2, o02, o03, o08, o09);
                                            }
                                            catch(Throwable throwable7) {
                                                goto label_190;
                                            }
                                            try {
                                                list0.clear();
                                                break;
                                            label_190:
                                                list0.clear();
                                                throw throwable7;
                                            label_193:
                                                o00 = o06;
                                                o01 = o07;
                                                list0.clear();
                                                if(o00.isNotEmpty() || recomposer0.i.isNotEmpty()) {
                                                    object4 = recomposer0.c;
                                                    __monitor_enter(object4);
                                                    goto label_199;
                                                }
                                                goto label_230;
                                            }
                                            catch(Throwable throwable1) {
                                                e2.INSTANCE.endSection(object1);
                                                throw throwable1;
                                            }
                                        }
                                        goto label_193;
                                        try {
                                        label_199:
                                            List list5 = recomposer0.e();
                                            int v21 = list5.size();
                                            for(int v22 = 0; v22 < v21; ++v22) {
                                                N n2 = (N)list5.get(v22);
                                                if(!o01.contains(n2) && ((z)n2).observesAnyOf(set0)) {
                                                    list0.add(((z)n2));
                                                }
                                            }
                                            e e1 = recomposer0.i;
                                            int v23 = e1.getSize();
                                            int v25 = 0;
                                            for(int v24 = 0; v24 < v23; ++v24) {
                                                N n3 = (N)e1.getContent()[v24];
                                                if(!o01.contains(n3) && !list0.contains(n3)) {
                                                    list0.add(n3);
                                                    ++v25;
                                                }
                                                else if(v25 > 0) {
                                                    e1.getContent()[v24 - v25] = e1.getContent()[v24];
                                                }
                                            }
                                            int v26 = v23 - v25;
                                            G.fill(e1.getContent(), null, v26, v23);
                                            e1.setSize(v26);
                                            goto label_229;
                                        }
                                        catch(Throwable throwable8) {
                                        }
                                        try {
                                            __monitor_exit(object4);
                                            throw throwable8;
                                        label_229:
                                            __monitor_exit(object4);
                                        label_230:
                                            if(!list0.isEmpty()) {
                                                goto label_39;
                                            }
                                            try {
                                                androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2.invokeSuspend$fillToInsert(list1, recomposer0);
                                                while(true) {
                                                    if(list1.isEmpty()) {
                                                        goto label_39;
                                                    }
                                                    o02.plusAssign(recomposer0.h(list1, o00));
                                                    androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2.invokeSuspend$fillToInsert(list1, recomposer0);
                                                }
                                            }
                                            catch(Exception exception4) {
                                                Recomposer.j(recomposer0, exception4, true, 2);
                                                androidx.compose.runtime.Recomposer.runRecomposeAndApplyChanges.2.invokeSuspend$clearRecompositionState(recomposer0, list0, list1, list2, o02, o03, o00, o01);
                                                break;
                                            }
                                        }
                                        catch(Throwable throwable1) {
                                            e2.INSTANCE.endSection(object1);
                                            throw throwable1;
                                        }
                                    }
                                label_240:
                                    e2.INSTANCE.endSection(object1);
                                }
                            };
                            this.L$0 = u00;
                            this.L$1 = list8;
                            this.L$2 = list7;
                            this.L$3 = list6;
                            this.L$4 = o015;
                            this.L$5 = o08;
                            this.L$6 = o02;
                            this.L$7 = set2;
                            o03 = o09;
                            this.L$8 = o03;
                            this.label = 2;
                            if(u00.withFrameNanos(recomposer$runRecomposeAndApplyChanges$2$10, this) == object1) {
                                return object1;
                            }
                            set0 = set2;
                            o01 = o08;
                            list0 = list8;
                            list2 = list6;
                            list1 = list7;
                            o016 = o02;
                            break;
                        }
                        o03 = o09;
                        set0 = set2;
                        o01 = o08;
                        list0 = list8;
                        list2 = list6;
                        o00 = o010;
                        list1 = list7;
                    }
                }
                return L.INSTANCE;
            }

            private static final void invokeSuspend$clearRecompositionState(Recomposer recomposer0, List list0, List list1, List list2, o0 o00, o0 o01, o0 o02, o0 o03) {
                Object object0 = recomposer0.c;
                __monitor_enter(object0);
                try {
                    list0.clear();
                    list1.clear();
                    int v = list2.size();
                    for(int v1 = 0; v1 < v; ++v1) {
                        z z0 = (z)(((N)list2.get(v1)));
                        z0.abandonChanges();
                        recomposer0.l(z0);
                    }
                    list2.clear();
                    Object[] arr_object = o00.elements;
                    long[] arr_v = o00.metadata;
                    int v2 = arr_v.length - 2;
                    if(v2 >= 0) {
                        int v3 = 0;
                        while(true) {
                            long v4 = arr_v[v3];
                            if((~v4 << 7 & v4 & 0x8080808080808080L) == 0x8080808080808080L) {
                                goto label_31;
                            }
                            int v5 = 8 - (~(v3 - v2) >>> 0x1F);
                            for(int v6 = 0; v6 < v5; ++v6) {
                                if((v4 & 0xFFL) < 0x80L) {
                                    z z1 = (z)(((N)arr_object[(v3 << 3) + v6]));
                                    z1.abandonChanges();
                                    recomposer0.l(z1);
                                }
                                v4 >>= 8;
                            }
                            if(v5 == 8) {
                            label_31:
                                if(v3 != v2) {
                                    ++v3;
                                    continue;
                                }
                            }
                            goto label_34;
                        }
                    }
                    else {
                    label_34:
                        o00.clear();
                        Object[] arr_object1 = o01.elements;
                        long[] arr_v1 = o01.metadata;
                        int v7 = arr_v1.length - 2;
                        if(v7 >= 0) {
                            int v8 = 0;
                            while(true) {
                                long v9 = arr_v1[v8];
                                if((~v9 << 7 & v9 & 0x8080808080808080L) == 0x8080808080808080L) {
                                    goto label_51;
                                }
                                int v10 = 8 - (~(v8 - v7) >>> 0x1F);
                                for(int v11 = 0; v11 < v10; ++v11) {
                                    if((v9 & 0xFFL) < 0x80L) {
                                        ((z)(((N)arr_object1[(v8 << 3) + v11]))).changesApplied();
                                    }
                                    v9 >>= 8;
                                }
                                if(v10 == 8) {
                                label_51:
                                    if(v8 != v7) {
                                        ++v8;
                                        continue;
                                    }
                                }
                                goto label_54;
                            }
                        }
                        else {
                        label_54:
                            o01.clear();
                            o02.clear();
                            Object[] arr_object2 = o03.elements;
                            long[] arr_v2 = o03.metadata;
                            int v12 = arr_v2.length - 2;
                            if(v12 >= 0) {
                                int v13 = 0;
                                while(true) {
                                    long v14 = arr_v2[v13];
                                    if((~v14 << 7 & v14 & 0x8080808080808080L) == 0x8080808080808080L) {
                                        goto label_76;
                                    }
                                    int v15 = 8 - (~(v13 - v12) >>> 0x1F);
                                    for(int v16 = 0; v16 < v15; ++v16) {
                                        if((v14 & 0xFFL) < 0x80L) {
                                            z z2 = (z)(((N)arr_object2[(v13 << 3) + v16]));
                                            z2.abandonChanges();
                                            recomposer0.l(z2);
                                        }
                                        v14 >>= 8;
                                    }
                                    if(v15 == 8) {
                                    label_76:
                                        if(v13 != v12) {
                                            ++v13;
                                            continue;
                                        }
                                        break;
                                    }
                                    else {
                                        o03.clear();
                                    }
                                    goto label_86;
                                }
                            }
                            o03.clear();
                        }
                    }
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
            label_86:
                __monitor_exit(object0);
            }

            private static final void invokeSuspend$fillToInsert(List list0, Recomposer recomposer0) {
                list0.clear();
                Object object0 = recomposer0.c;
                __monitor_enter(object0);
                try {
                    List list1 = recomposer0.k;
                    int v = list1.size();
                    for(int v1 = 0; v1 < v; ++v1) {
                        list0.add(((x0)list1.get(v1)));
                    }
                    recomposer0.k.clear();
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
                __monitor_exit(object0);
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object runRecomposeConcurrentlyAndApplyChanges(m m0, d d0) {
        Object object0 = this.k(new q(this, null) {
            final m $recomposeCoroutineContext;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$recomposeCoroutineContext = m0;
                Recomposer.this = recomposer0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((u0)object1), ((d)object2));
            }

            public final Object invoke(V v0, u0 u00, d d0) {
                androidx.compose.runtime.Recomposer.runRecomposeConcurrentlyAndApplyChanges.2 recomposer$runRecomposeConcurrentlyAndApplyChanges$20 = new androidx.compose.runtime.Recomposer.runRecomposeConcurrentlyAndApplyChanges.2(this.$recomposeCoroutineContext, Recomposer.this, d0);
                recomposer$runRecomposeConcurrentlyAndApplyChanges$20.L$0 = v0;
                recomposer$runRecomposeConcurrentlyAndApplyChanges$20.L$1 = u00;
                return recomposer$runRecomposeConcurrentlyAndApplyChanges$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                N0 n02;
                d d0;
                Recomposer recomposer1;
                o0 o00;
                X0 x01;
                V v2;
                N0 n00;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        u0 u00 = (u0)this.L$1;
                        M0 m00 = N0.Key;
                        boolean z = this.$recomposeCoroutineContext.get(m00) == null;
                        m m0 = this.$recomposeCoroutineContext;
                        if(!z) {
                            T0.throwIllegalArgumentException(("recomposeCoroutineContext may not contain a Job; found " + m0.get(m00)));
                        }
                        V v1 = W.CoroutineScope(v0.getCoroutineContext().plus(this.$recomposeCoroutineContext).plus(Q0.Job(Q0.getJob(v0.getCoroutineContext()))));
                        X0 x00 = new X0();
                        n00 = kotlinx.coroutines.l.launch$default(v0, null, null, new p(u00, x00, null) {
                            final X0 $frameSignal;
                            final u0 $parentFrameClock;
                            int label;

                            {
                                Recomposer.this = recomposer0;
                                this.$parentFrameClock = u00;
                                this.$frameSignal = x00;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.compose.runtime.Recomposer.runRecomposeConcurrentlyAndApplyChanges.2.frameLoop.1(Recomposer.this, this.$parentFrameClock, this.$frameSignal, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.compose.runtime.Recomposer.runRecomposeConcurrentlyAndApplyChanges.2.frameLoop.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        this.label = 1;
                                        return Recomposer.access$runFrameLoop(Recomposer.this, this.$parentFrameClock, this.$frameSignal, this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        }, 3, null);
                        v2 = v1;
                        x01 = x00;
                        goto label_86;
                    }
                    case 1: {
                        n00 = (N0)this.L$2;
                        x01 = (X0)this.L$1;
                        v2 = (V)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        while(true) {
                            Recomposer recomposer0 = Recomposer.this;
                            Object object2 = recomposer0.c;
                            __monitor_enter(object2);
                            try {
                                o00 = recomposer0.h;
                                if(o00.isNotEmpty()) {
                                    recomposer0.h = new o0(0, 1, null);
                                }
                            }
                            catch(Throwable throwable0) {
                                __monitor_exit(object2);
                                throw throwable0;
                            }
                            __monitor_exit(object2);
                            Set set0 = androidx.compose.runtime.collection.g.wrapIntoSet(o00);
                            if(!set0.isEmpty()) {
                                List list0 = recomposer0.e();
                                int v3 = list0.size();
                                for(int v4 = 0; v4 < v3; ++v4) {
                                    ((z)(((N)list0.get(v4)))).recordModificationsOf(set0);
                                }
                            }
                            e e0 = recomposer0.i;
                            int v5 = e0.getSize();
                            if(v5 > 0) {
                                Object[] arr_object = e0.getContent();
                                int v6 = 0;
                                while(true) {
                                    N n0 = (N)arr_object[v6];
                                    Object object3 = recomposer0.c;
                                    __monitor_enter(object3);
                                    try {
                                        ++recomposer0.q;
                                    }
                                    catch(Throwable throwable1) {
                                        __monitor_exit(object3);
                                        throw throwable1;
                                    }
                                    __monitor_exit(object3);
                                    recomposer1 = recomposer0;
                                    kotlinx.coroutines.l.launch$default(v2, androidx.compose.runtime.A.getRecomposeCoroutineContext(n0), null, new p(n0, null) {
                                        final N $composition;
                                        int label;

                                        {
                                            Recomposer.this = recomposer0;
                                            this.$composition = n0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new androidx.compose.runtime.Recomposer.runRecomposeConcurrentlyAndApplyChanges.2.2.2(Recomposer.this, this.$composition, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((androidx.compose.runtime.Recomposer.runRecomposeConcurrentlyAndApplyChanges.2.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            r r0;
                                            if(this.label != 0) {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                            kotlin.r.throwOnFailure(object0);
                                            N n0 = Recomposer.access$performRecompose(Recomposer.this, this.$composition, null);
                                            Object object1 = Recomposer.this.c;
                                            Recomposer recomposer0 = Recomposer.this;
                                            __monitor_enter(object1);
                                            try {
                                                if(n0 != null) {
                                                    recomposer0.j.add(n0);
                                                }
                                                --recomposer0.q;
                                                r0 = recomposer0.b();
                                            }
                                            catch(Throwable throwable0) {
                                                __monitor_exit(object1);
                                                throw throwable0;
                                            }
                                            __monitor_exit(object1);
                                            if(r0 != null) {
                                                r0.resumeWith(L.INSTANCE);
                                            }
                                            return L.INSTANCE;
                                        }
                                    }, 2, null);
                                    if(v6 + 1 >= v5) {
                                        break;
                                    }
                                    ++v6;
                                    recomposer0 = recomposer1;
                                }
                            }
                            else {
                                recomposer1 = recomposer0;
                            }
                            recomposer1.i.clear();
                            Object object4 = recomposer1.c;
                            __monitor_enter(object4);
                            try {
                                if(recomposer1.b() != null) {
                                    throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                                }
                            }
                            catch(Throwable throwable2) {
                                __monitor_exit(object4);
                                throw throwable2;
                            }
                            __monitor_exit(object4);
                            Object object5 = Recomposer.this.c;
                            __monitor_enter(object5);
                            try {
                                d0 = Recomposer.access$getHasConcurrentFrameWorkLocked(Recomposer.this) ? x01.requestFrameLocked() : null;
                            }
                            catch(Throwable throwable3) {
                                __monitor_exit(object5);
                                throw throwable3;
                            }
                            __monitor_exit(object5);
                            if(d0 != null) {
                                d0.resumeWith(L.INSTANCE);
                            }
                        label_86:
                            if(!Recomposer.access$getShouldKeepRecomposing(Recomposer.this)) {
                                break;
                            }
                            this.L$0 = v2;
                            this.L$1 = x01;
                            this.L$2 = n00;
                            this.label = 1;
                            if(Recomposer.access$awaitWorkAvailable(Recomposer.this, this) != object1) {
                                continue;
                            }
                            return object1;
                        }
                        N0 n01 = Q0.getJob(v2.getCoroutineContext());
                        this.L$0 = n00;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 2;
                        if(Q0.cancelAndJoin(n01, this) == object1) {
                            return object1;
                        }
                        n02 = n00;
                        break;
                    }
                    case 2: {
                        n02 = (N0)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 3: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.label = 3;
                return Q0.cancelAndJoin(n02, this) == object1 ? object1 : L.INSTANCE;
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.runtime.v
    public void unregisterComposition$runtime_release(N n0) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            this.f.remove(n0);
            this.g = null;
            this.i.remove(n0);
            this.j.remove(n0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

