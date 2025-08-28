package androidx.compose.runtime;

import O7.d;
import U7.p;
import U7.q;
import androidx.collection.ScatterSet;
import androidx.collection.o0;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.snapshots.N;
import androidx.compose.runtime.snapshots.f;
import androidx.compose.runtime.snapshots.l;
import java.util.List;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.StateFlowImpl;

@d(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", i = {0, 0}, l = {1054}, m = "invokeSuspend", n = {"callingJob", "unregisterApplyObserver"}, s = {"L$0", "L$1"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class Recomposer.recompositionRunner.2 extends SuspendLambda implements p {
    final q $block;
    final u0 $parentFrameClock;
    private Object L$0;
    Object L$1;
    int label;

    public Recomposer.recompositionRunner.2(Recomposer recomposer0, q q0, u0 u00, kotlin.coroutines.d d0) {
        Recomposer.this = recomposer0;
        this.$block = q0;
        this.$parentFrameClock = u00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new Recomposer.recompositionRunner.2(Recomposer.this, this.$block, this.$parentFrameClock, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((Recomposer.recompositionRunner.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Throwable throwable2;
        f f1;
        List list0;
        Object object2;
        N0 n00;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                n00 = Q0.getJob(((V)this.L$0).getCoroutineContext());
                Recomposer.access$registerRunnerJob(Recomposer.this, n00);
                androidx.compose.runtime.Recomposer.recompositionRunner.2.unregisterApplyObserver.1 recomposer$recompositionRunner$2$unregisterApplyObserver$10 = new p() {
                    {
                        Recomposer.this = recomposer0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Set)object0), ((l)object1));
                        return L.INSTANCE;
                    }

                    public final void invoke(Set set0, l l0) {
                        kotlinx.coroutines.r r0;
                        Object object0 = Recomposer.access$getStateLock$p(Recomposer.this);
                        Recomposer recomposer0 = Recomposer.this;
                        __monitor_enter(object0);
                        try {
                            if(((Recomposer.State)((StateFlowImpl)Recomposer.access$get_state$p(recomposer0)).getValue()).compareTo(Recomposer.State.Idle) >= 0) {
                                o0 o00 = Recomposer.access$getSnapshotInvalidations$p(recomposer0);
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
                                                goto label_34;
                                            }
                                            int v3 = 8 - (~(v1 - v) >>> 0x1F);
                                            for(int v4 = 0; v4 < v3; ++v4) {
                                                if((0xFFL & v2) < 0x80L) {
                                                    Object object2 = arr_object[(v1 << 3) + v4];
                                                    if(!(object2 instanceof N) || ((N)object2).isReadIn-h_f27i8$runtime_release(1)) {
                                                        o00.add(object2);
                                                    }
                                                }
                                                v2 >>= 8;
                                            }
                                            if(v3 == 8) {
                                            label_34:
                                                if(v1 != v) {
                                                    ++v1;
                                                    continue;
                                                }
                                                break;
                                            }
                                            else {
                                                r0 = Recomposer.access$deriveStateLocked(recomposer0);
                                            }
                                            goto label_46;
                                        }
                                    }
                                }
                                else {
                                    for(Object object1: set0) {
                                        if(!(object1 instanceof N) || ((N)object1).isReadIn-h_f27i8$runtime_release(1)) {
                                            o00.add(object1);
                                        }
                                    }
                                }
                                r0 = Recomposer.access$deriveStateLocked(recomposer0);
                            }
                            else {
                                r0 = null;
                            }
                        }
                        catch(Throwable throwable0) {
                            __monitor_exit(object0);
                            throw throwable0;
                        }
                    label_46:
                        __monitor_exit(object0);
                        if(r0 != null) {
                            r0.resumeWith(L.INSTANCE);
                        }
                    }
                };
                f f0 = l.Companion.registerApplyObserver(recomposer$recompositionRunner$2$unregisterApplyObserver$10);
                g1.access$addRunning(Recomposer.Companion, Recomposer.access$getRecomposerInfo$p(Recomposer.this));
                try {
                    object2 = Recomposer.access$getStateLock$p(Recomposer.this);
                    __monitor_enter(object2);
                }
                catch(Throwable throwable0) {
                    f1 = f0;
                    throwable2 = throwable0;
                    goto label_41;
                }
                try {
                    list0 = Recomposer.access$getKnownCompositions(Recomposer.this);
                    goto label_16;
                }
                catch(Throwable throwable1) {
                    try {
                        __monitor_exit(object2);
                        throw throwable1;
                    label_16:
                        __monitor_exit(object2);
                        int v = list0.size();
                        for(int v1 = 0; v1 < v; ++v1) {
                            ((z)(((androidx.compose.runtime.N)list0.get(v1)))).invalidateAll();
                        }
                        androidx.compose.runtime.Recomposer.recompositionRunner.2.3 recomposer$recompositionRunner$2$30 = new p(this.$parentFrameClock, null) {
                            final q $block;
                            final u0 $parentFrameClock;
                            private Object L$0;
                            int label;

                            {
                                this.$block = q0;
                                this.$parentFrameClock = u00;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new androidx.compose.runtime.Recomposer.recompositionRunner.2.3(this.$block, this.$parentFrameClock, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((androidx.compose.runtime.Recomposer.recompositionRunner.2.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return this.$block.invoke(((V)this.L$0), this.$parentFrameClock, this) == object1 ? object1 : L.INSTANCE;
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
                        this.L$0 = n00;
                        this.L$1 = f0;
                        this.label = 1;
                        if(W.coroutineScope(recomposer$recompositionRunner$2$30, this) == object1) {
                            return object1;
                        }
                        f1 = f0;
                        break;
                    }
                    catch(Throwable throwable0) {
                    }
                }
                f1 = f0;
                throwable2 = throwable0;
                goto label_41;
            }
            case 1: {
                f1 = (f)this.L$1;
                n00 = (N0)this.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable2) {
                }
            label_41:
                f1.dispose();
                Object object3 = Recomposer.access$getStateLock$p(Recomposer.this);
                Recomposer recomposer0 = Recomposer.this;
                __monitor_enter(object3);
                try {
                    if(Recomposer.access$getRunnerJob$p(recomposer0) == n00) {
                        Recomposer.access$setRunnerJob$p(recomposer0, null);
                    }
                    Recomposer.access$deriveStateLocked(recomposer0);
                }
                catch(Throwable throwable3) {
                    __monitor_exit(object3);
                    throw throwable3;
                }
                __monitor_exit(object3);
                g1.access$removeRunning(Recomposer.Companion, Recomposer.access$getRecomposerInfo$p(Recomposer.this));
                throw throwable2;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        f1.dispose();
        Object object4 = Recomposer.access$getStateLock$p(Recomposer.this);
        Recomposer recomposer1 = Recomposer.this;
        __monitor_enter(object4);
        try {
            if(Recomposer.access$getRunnerJob$p(recomposer1) == n00) {
                Recomposer.access$setRunnerJob$p(recomposer1, null);
            }
            Recomposer.access$deriveStateLocked(recomposer1);
        }
        catch(Throwable throwable4) {
            __monitor_exit(object4);
            throw throwable4;
        }
        __monitor_exit(object4);
        g1.access$removeRunning(Recomposer.Companion, Recomposer.access$getRecomposerInfo$p(Recomposer.this));
        return L.INSTANCE;
    }
}

