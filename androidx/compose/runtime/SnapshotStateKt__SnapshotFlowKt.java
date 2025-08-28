package androidx.compose.runtime;

import U7.p;
import androidx.collection.ScatterSet;
import androidx.collection.o0;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.snapshots.N;
import androidx.compose.runtime.snapshots.f;
import androidx.compose.runtime.snapshots.l;
import java.util.Collection;
import java.util.Set;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.j;

public abstract class SnapshotStateKt__SnapshotFlowKt {
    public static final boolean access$intersects(o0 o00, Set set0) {
        Object[] arr_object = o00.elements;
        long[] arr_v = o00.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L && set0.contains(arr_object[(v1 << 3) + v4])) {
                            return true;
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_16;
                    }
                    break;
                }
            label_16:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
        return false;
    }

    public static final a2 collectAsState(e0 e00, m m0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return N1.collectAsState(e00, e00.getValue(), m0, o0, v & 14 | v << 3 & 0x380, 0);
    }

    public static final a2 collectAsState(h h0, Object object0, m m0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        boolean z = ((s)o0).changedInstance(m0);
        boolean z1 = ((s)o0).changedInstance(h0);
        Object object1 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new p(m0, h0, null) {
                final m $context;
                final h $this_collectAsState;
                private Object L$0;
                int label;

                {
                    this.$context = m0;
                    this.$this_collectAsState = h0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.collectAsState.1.1(this.$context, this.$this_collectAsState, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                public final Object invoke(Y0 y00, d d0) {
                    return ((androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.collectAsState.1.1)this.create(y00, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((Y0)object0), ((d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            Y0 y00 = (Y0)this.L$0;
                            if(A.areEqual(this.$context, EmptyCoroutineContext.INSTANCE)) {
                                P1 p10 = new P1(y00);
                                this.label = 1;
                                if(this.$this_collectAsState.collect(p10, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.collectAsState.1.1.2 snapshotStateKt__SnapshotFlowKt$collectAsState$1$1$20 = new p(y00, null) {
                                    final Y0 $$this$produceState;
                                    final h $this_collectAsState;
                                    int label;

                                    {
                                        this.$this_collectAsState = h0;
                                        this.$$this$produceState = y00;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.collectAsState.1.1.2(this.$this_collectAsState, this.$$this$produceState, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.collectAsState.1.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                Q1 q10 = new Q1(this.$$this$produceState);
                                                this.label = 1;
                                                return this.$this_collectAsState.collect(q10, this) == object1 ? object1 : L.INSTANCE;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                return L.INSTANCE;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                    }
                                };
                                this.label = 2;
                                if(j.withContext(this.$context, snapshotStateKt__SnapshotFlowKt$collectAsState$1$1$20, this) == object1) {
                                    return object1;
                                }
                            }
                            return L.INSTANCE;
                        }
                        case 1: 
                        case 2: {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        return N1.produceState(object0, h0, m0, ((p)object1), ((s)o0), v >> 3 & 14 | v << 3 & 0x70 | v & 0x380);
    }

    public static final h snapshotFlow(U7.a a0) {
        return kotlinx.coroutines.flow.j.flow(new p(a0, null) {
            final U7.a $block;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            {
                this.$block = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.snapshotFlow.1(this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.snapshotFlow.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                l l5;
                U7.a a1;
                l l4;
                i i1;
                o0 o01;
                U7.l l3;
                k k1;
                f f1;
                Object object3;
                int v;
                Object object2;
                l l2;
                U7.a a0;
                l l1;
                f f0;
                k k0;
                U7.l l0;
                o0 o00;
                i i0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
            alab1:
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        o00 = new o0(0, 1, null);
                        l0 = new U7.l() {
                            final o0 $readSet;

                            {
                                this.$readSet = o00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(object0);
                                return L.INSTANCE;
                            }

                            public final void invoke(Object object0) {
                                if(object0 instanceof N) {
                                    ((N)object0).recordReadIn-h_f27i8$runtime_release(4);
                                }
                                this.$readSet.add(object0);
                            }
                        };
                        k0 = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
                        androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.snapshotFlow.1.unregisterApplyObserver.1 snapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$10 = new p() {
                            final k $appliedChanges;

                            {
                                this.$appliedChanges = k0;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke(((Set)object0), ((l)object1));
                                return L.INSTANCE;
                            }

                            public final void invoke(Set set0, l l0) {
                                if(set0 instanceof ScatterSetWrapper) {
                                    ScatterSet scatterSet0 = ((ScatterSetWrapper)set0).getSet$runtime_release();
                                    Object[] arr_object = scatterSet0.elements;
                                    long[] arr_v = scatterSet0.metadata;
                                    int v = arr_v.length - 2;
                                    if(v >= 0) {
                                        int v1 = 0;
                                        while(true) {
                                            long v2 = arr_v[v1];
                                            if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                                                goto label_21;
                                            }
                                            int v3 = 8 - (~(v1 - v) >>> 0x1F);
                                            for(int v4 = 0; v4 < v3; ++v4) {
                                                if((0xFFL & v2) < 0x80L) {
                                                    Object object0 = arr_object[(v1 << 3) + v4];
                                                    if(!(object0 instanceof N) || ((N)object0).isReadIn-h_f27i8$runtime_release(4)) {
                                                        this.$appliedChanges.trySend-JP2dKIU(set0);
                                                        return;
                                                    }
                                                }
                                                v2 >>= 8;
                                            }
                                            if(v3 == 8) {
                                            label_21:
                                                if(v1 != v) {
                                                    ++v1;
                                                    continue;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                }
                                else if(!(set0 instanceof Collection) || !set0.isEmpty()) {
                                    for(Object object1: set0) {
                                        if(!(object1 instanceof N) || ((N)object1).isReadIn-h_f27i8$runtime_release(4)) {
                                            this.$appliedChanges.trySend-JP2dKIU(set0);
                                            break;
                                        }
                                    }
                                }
                            }
                        };
                        f0 = l.Companion.registerApplyObserver(snapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$10);
                        try {
                            l1 = l.Companion.takeSnapshot(l0);
                            a0 = this.$block;
                        }
                        catch(Throwable throwable0) {
                            f0.dispose();
                            throw throwable0;
                        }
                        try {
                            l2 = l1.makeCurrent();
                        }
                        catch(Throwable throwable1) {
                            goto label_21;
                        }
                        try {
                            object2 = a0.invoke();
                            goto label_18;
                        }
                        catch(Throwable throwable2) {
                            try {
                                l1.restoreCurrent(l2);
                                throw throwable2;
                            label_18:
                                l1.restoreCurrent(l2);
                                goto label_23;
                            }
                            catch(Throwable throwable1) {
                            }
                        }
                        try {
                        label_21:
                            l1.dispose();
                            throw throwable1;
                        label_23:
                            l1.dispose();
                            this.L$0 = i0;
                            this.L$1 = o00;
                            this.L$2 = l0;
                            this.L$3 = k0;
                            this.L$4 = f0;
                            this.L$5 = object2;
                            this.label = 1;
                            if(i0.emit(object2, this) == object1) {
                                return object1;
                            }
                            goto label_56;
                        }
                        catch(Throwable throwable0) {
                            f0.dispose();
                            throw throwable0;
                        }
                    }
                    case 1: {
                        object2 = this.L$5;
                        f0 = (f)this.L$4;
                        k0 = (k)this.L$3;
                        l0 = (U7.l)this.L$2;
                        o00 = (o0)this.L$1;
                        i0 = (i)this.L$0;
                        goto label_55;
                    }
                    case 2: {
                        v = this.I$0;
                        object3 = this.L$5;
                        f1 = (f)this.L$4;
                        k1 = (k)this.L$3;
                        l3 = (U7.l)this.L$2;
                        o01 = (o0)this.L$1;
                        i1 = (i)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_74;
                        }
                        catch(Throwable throwable0) {
                            f0 = f1;
                            f0.dispose();
                            throw throwable0;
                        }
                    }
                    case 3: {
                        object2 = this.L$5;
                        f0 = (f)this.L$4;
                        k0 = (k)this.L$3;
                        l0 = (U7.l)this.L$2;
                        o00 = (o0)this.L$1;
                        i0 = (i)this.L$0;
                        try {
                        label_55:
                            r.throwOnFailure(object0);
                            while(true) {
                            label_56:
                                this.L$0 = i0;
                                this.L$1 = o00;
                                this.L$2 = l0;
                                this.L$3 = k0;
                                this.L$4 = f0;
                                this.L$5 = object2;
                                this.I$0 = 0;
                                this.label = 2;
                                object0 = k0.receive(this);
                                if(object0 == object1) {
                                    break alab1;
                                }
                                goto label_67;
                            }
                        }
                        catch(Throwable throwable0) {
                            f0.dispose();
                            throw throwable0;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return object1;
            label_67:
                i1 = i0;
                o01 = o00;
                l3 = l0;
                k1 = k0;
                f1 = f0;
                object3 = object2;
                v = 0;
                try {
                label_74:
                    for(Set set0 = (Set)object0; true; set0 = set1) {
                        v = v != 0 || SnapshotStateKt__SnapshotFlowKt.access$intersects(o01, set0) ? 1 : 0;
                        Set set1 = (Set)kotlinx.coroutines.channels.r.getOrNull-impl(k1.tryReceive-PtdJZtk());
                        if(set1 == null) {
                            break;
                        }
                    }
                    if(v == 0) {
                        goto label_108;
                    }
                    else {
                        o01.clear();
                        l4 = l.Companion.takeSnapshot(l3);
                        a1 = this.$block;
                        goto label_84;
                    }
                    goto label_113;
                }
                catch(Throwable throwable0) {
                    f0 = f1;
                    f0.dispose();
                    throw throwable0;
                }
                try {
                label_84:
                    l5 = l4.makeCurrent();
                }
                catch(Throwable throwable3) {
                    goto label_93;
                }
                try {
                    object2 = a1.invoke();
                    goto label_90;
                }
                catch(Throwable throwable4) {
                    try {
                        l4.restoreCurrent(l5);
                        throw throwable4;
                    label_90:
                        l4.restoreCurrent(l5);
                        goto label_95;
                    }
                    catch(Throwable throwable3) {
                    }
                }
                try {
                label_93:
                    l4.dispose();
                    throw throwable3;
                label_95:
                    l4.dispose();
                    if(A.areEqual(object2, object3)) {
                        object2 = object3;
                        goto label_113;
                    label_108:
                        object2 = object3;
                    }
                    else {
                        this.L$0 = i1;
                        this.L$1 = o01;
                        this.L$2 = l3;
                        this.L$3 = k1;
                        this.L$4 = f1;
                        this.L$5 = object2;
                        this.label = 3;
                        if(i1.emit(object2, this) == object1) {
                            return object1;
                        }
                    }
                }
                catch(Throwable throwable0) {
                    f0 = f1;
                    f0.dispose();
                    throw throwable0;
                }
                try {
                label_113:
                    f0 = f1;
                    k0 = k1;
                    l0 = l3;
                    o00 = o01;
                    i0 = i1;
                    goto label_56;
                }
                catch(Throwable throwable0) {
                }
                f0.dispose();
                throw throwable0;
            }
        });
    }
}

