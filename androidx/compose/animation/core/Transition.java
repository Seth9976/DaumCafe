package androidx.compose.animation.core;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.B0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F1;
import androidx.compose.runtime.I;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class Transition {
    public static final int $stable;
    public final D0 a;
    public final Transition b;
    public final String c;
    public final androidx.compose.runtime.D0 d;
    public final androidx.compose.runtime.D0 e;
    public final B0 f;
    public final B0 g;
    public final androidx.compose.runtime.D0 h;
    public final SnapshotStateList i;
    public final SnapshotStateList j;
    public final androidx.compose.runtime.D0 k;
    public long l;
    public final a2 m;

    public Transition(D0 d00, Transition transition0, String s) {
        super();
        this.a = d00;
        this.b = transition0;
        this.c = s;
        this.d = S1.mutableStateOf$default(this.getCurrentState(), null, 2, null);
        this.e = S1.mutableStateOf$default(new v0(this.getCurrentState(), this.getCurrentState()), null, 2, null);
        this.f = F1.mutableLongStateOf(0L);
        this.g = F1.mutableLongStateOf(0x8000000000000000L);
        this.h = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.i = N1.mutableStateListOf();
        this.j = N1.mutableStateListOf();
        this.k = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.m = N1.derivedStateOf(new a() {
            {
                Transition.this = transition0;
                super(0);
            }

            public final Long invoke() {
                return Transition.access$calculateTotalDurationNanos(Transition.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        d00.transitionConfigured$animation_core_release(this);
    }

    public Transition(D0 d00, Transition transition0, String s, int v, s s1) {
        if((v & 4) != 0) {
            s = null;
        }
        this(d00, transition0, s);
    }

    public Transition(D0 d00, String s) {
        this(d00, null, s);
    }

    public Transition(D0 d00, String s, int v, s s1) {
        if((v & 2) != 0) {
            s = null;
        }
        this(d00, s);
    }

    public Transition(b0 b00, String s) {
        A.checkNotNull(b00, "null cannot be cast to non-null type androidx.compose.animation.core.TransitionState<S of androidx.compose.animation.core.Transition>");
        this(b00, null, s);
    }

    public Transition(b0 b00, String s, int v, s s1) {
        if((v & 2) != 0) {
            s = null;
        }
        this(b00, s);
    }

    public Transition(Object object0, String s) {
        this(new b0(object0), null, s);
    }

    public final long a() {
        SnapshotStateList snapshotStateList0 = this.i;
        int v = snapshotStateList0.size();
        long v1 = 0L;
        for(int v3 = 0; v3 < v; ++v3) {
            v1 = Math.max(v1, ((w0)snapshotStateList0.get(v3)).getDurationNanos$animation_core_release());
        }
        SnapshotStateList snapshotStateList1 = this.j;
        int v4 = snapshotStateList1.size();
        for(int v2 = 0; v2 < v4; ++v2) {
            v1 = Math.max(v1, ((Transition)snapshotStateList1.get(v2)).a());
        }
        return v1;
    }

    public static final long access$calculateTotalDurationNanos(Transition transition0) {
        return transition0.a();
    }

    public static final void access$onChildAnimationUpdated(Transition transition0) {
        transition0.h.setValue(Boolean.TRUE);
        if(transition0.isSeeking()) {
            SnapshotStateList snapshotStateList0 = transition0.i;
            int v = snapshotStateList0.size();
            long v2 = 0L;
            for(int v1 = 0; v1 < v; ++v1) {
                w0 w00 = (w0)snapshotStateList0.get(v1);
                v2 = Math.max(v2, w00.getDurationNanos$animation_core_release());
                w00.seekTo$animation_core_release(transition0.l);
            }
            transition0.h.setValue(Boolean.FALSE);
        }
    }

    public final boolean addAnimation$animation_core_release(w0 w00) {
        return this.i.add(w00);
    }

    public final boolean addTransition$animation_core_release(Transition transition0) {
        return this.j.add(transition0);
    }

    public final void animateTo$animation_core_release(Object object0, o o0, int v) {
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xA6F9B301);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((androidx.compose.runtime.s)o1).changed(object0) : ((androidx.compose.runtime.s)o1).changedInstance(object0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changed(this) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            if(this.isSeeking()) {
                ((androidx.compose.runtime.s)o1).startReplaceGroup(0x6CB7EA1B);
            }
            else {
                ((androidx.compose.runtime.s)o1).startReplaceGroup(1822507602);
                this.updateTarget$animation_core_release(object0);
                if(!A.areEqual(object0, this.getCurrentState()) || this.isRunning() || ((Boolean)this.h.getValue()).booleanValue()) {
                    ((androidx.compose.runtime.s)o1).startReplaceGroup(0x6CA4C9CD);
                    Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
                    n n0 = o.Companion;
                    if(object1 == n0.getEmpty()) {
                        object1 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((androidx.compose.runtime.s)o1)), ((androidx.compose.runtime.s)o1));
                    }
                    V v2 = ((I)object1).getCoroutineScope();
                    boolean z = ((androidx.compose.runtime.s)o1).changedInstance(v2);
                    Object object2 = ((androidx.compose.runtime.s)o1).rememberedValue();
                    if(((v1 & 0x70) == 0x20 | z) != 0 || object2 == n0.getEmpty()) {
                        object2 = new l(this) {
                            final V $coroutineScope;

                            {
                                this.$coroutineScope = v0;
                                Transition.this = transition0;
                                super(1);
                            }

                            public final Y invoke(a0 a00) {
                                androidx.compose.animation.core.Transition.animateTo.1.1.1 transition$animateTo$1$1$10 = new p(null) {
                                    float F$0;
                                    private Object L$0;
                                    int label;

                                    {
                                        Transition.this = transition0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        d d1 = new androidx.compose.animation.core.Transition.animateTo.1.1.1(Transition.this, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.compose.animation.core.Transition.animateTo.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        V v1;
                                        float f;
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                V v0 = (V)this.L$0;
                                                f = SuspendAnimationKt.getDurationScale(v0.getCoroutineContext());
                                                v1 = v0;
                                                break;
                                            }
                                            case 1: {
                                                f = this.F$0;
                                                v1 = (V)this.L$0;
                                                r.throwOnFailure(object0);
                                                break;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        while(W.isActive(v1)) {
                                            androidx.compose.animation.core.Transition.animateTo.1.1.1.1 transition$animateTo$1$1$1$10 = new l(f) {
                                                final float $durationScale;

                                                {
                                                    Transition.this = transition0;
                                                    this.$durationScale = f;
                                                    super(1);
                                                }

                                                @Override  // U7.l
                                                public Object invoke(Object object0) {
                                                    this.invoke(((Number)object0).longValue());
                                                    return L.INSTANCE;
                                                }

                                                public final void invoke(long v) {
                                                    if(!Transition.this.isSeeking()) {
                                                        Transition.this.onFrame$animation_core_release(v, this.$durationScale);
                                                    }
                                                }
                                            };
                                            this.L$0 = v1;
                                            this.F$0 = f;
                                            this.label = 1;
                                            if(MonotonicFrameClockKt.withFrameNanos(transition$animateTo$1$1$1$10, this) == object1) {
                                                return object1;
                                            }
                                            if(false) {
                                                break;
                                            }
                                        }
                                        return L.INSTANCE;
                                    }
                                };
                                kotlinx.coroutines.l.launch$default(this.$coroutineScope, null, CoroutineStart.UNDISPATCHED, transition$animateTo$1$1$10, 1, null);
                                return new x0();
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((a0)object0));
                            }
                        };
                        ((androidx.compose.runtime.s)o1).updateRememberedValue(object2);
                    }
                    EffectsKt.DisposableEffect(v2, this, ((l)object2), ((androidx.compose.runtime.s)o1), v1 & 0x70);
                }
                else {
                    ((androidx.compose.runtime.s)o1).startReplaceGroup(0x6CB7C35B);
                }
                ((androidx.compose.runtime.s)o1).endReplaceGroup();
            }
            ((androidx.compose.runtime.s)o1).endReplaceGroup();
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, v) {
                final int $$changed;
                final Object $targetState;
                final Transition $tmp1_rcvr;

                {
                    this.$tmp1_rcvr = transition0;
                    this.$targetState = object0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp1_rcvr.animateTo$animation_core_release(this.$targetState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public final void b() {
        SnapshotStateList snapshotStateList0 = this.i;
        int v = snapshotStateList0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            ((w0)snapshotStateList0.get(v2)).resetAnimation$animation_core_release();
        }
        SnapshotStateList snapshotStateList1 = this.j;
        int v3 = snapshotStateList1.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            ((Transition)snapshotStateList1.get(v1)).b();
        }
    }

    public final void clearInitialAnimations$animation_core_release() {
        SnapshotStateList snapshotStateList0 = this.i;
        int v = snapshotStateList0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            ((w0)snapshotStateList0.get(v2)).clearInitialAnimation$animation_core_release();
        }
        SnapshotStateList snapshotStateList1 = this.j;
        int v3 = snapshotStateList1.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            ((Transition)snapshotStateList1.get(v1)).clearInitialAnimations$animation_core_release();
        }
    }

    public final List getAnimations() {
        return this.i;
    }

    public final Object getCurrentState() {
        return this.a.getCurrentState();
    }

    public final boolean getHasInitialValueAnimations() {
        SnapshotStateList snapshotStateList0 = this.i;
        int v = snapshotStateList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((w0)snapshotStateList0.get(v1)).getInitialValueState$animation_core_release() != null) {
                return true;
            }
        }
        SnapshotStateList snapshotStateList1 = this.j;
        int v2 = snapshotStateList1.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            if(((Transition)snapshotStateList1.get(v3)).getHasInitialValueAnimations()) {
                return true;
            }
        }
        return false;
    }

    public static void getHasInitialValueAnimations$annotations() {
    }

    public final String getLabel() {
        return this.c;
    }

    public final long getLastSeekedTimeNanos$animation_core_release() {
        return this.l;
    }

    public final Transition getParentTransition() {
        return this.b;
    }

    public final long getPlayTimeNanos() {
        return this.b == null ? this.f.getLongValue() : this.b.getPlayTimeNanos();
    }

    public final u0 getSegment() {
        return (u0)this.e.getValue();
    }

    public final long getStartTimeNanos$animation_core_release() {
        return this.g.getLongValue();
    }

    public final Object getTargetState() {
        return this.d.getValue();
    }

    public final long getTotalDurationNanos() {
        return ((Number)this.m.getValue()).longValue();
    }

    public final List getTransitions() {
        return this.j;
    }

    public final boolean isRunning() {
        return this.getStartTimeNanos$animation_core_release() != 0x8000000000000000L;
    }

    public final boolean isSeeking() {
        return ((Boolean)this.k.getValue()).booleanValue();
    }

    public final void onDisposed$animation_core_release() {
        this.onTransitionEnd$animation_core_release();
        this.a.transitionRemoved$animation_core_release();
    }

    public final void onFrame$animation_core_release(long v, float f) {
        if(this.getStartTimeNanos$animation_core_release() == 0x8000000000000000L) {
            this.onTransitionStart$animation_core_release(v);
        }
        long v1 = v - this.getStartTimeNanos$animation_core_release();
        int v2 = Float.compare(f, 0.0f);
        if(v2 != 0) {
            v1 = W7.d.roundToLong(((double)v1) / ((double)f));
        }
        this.setPlayTimeNanos(v1);
        this.onFrame$animation_core_release(v1, v2 == 0);
    }

    public final void onFrame$animation_core_release(long v, boolean z) {
        boolean z1 = true;
        if(Long.compare(this.getStartTimeNanos$animation_core_release(), 0x8000000000000000L) == 0) {
            this.onTransitionStart$animation_core_release(v);
        }
        else {
            D0 d00 = this.a;
            if(!d00.isRunning$animation_core_release()) {
                d00.setRunning$animation_core_release(true);
            }
        }
        this.h.setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList0 = this.i;
        int v1 = snapshotStateList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            w0 w00 = (w0)snapshotStateList0.get(v2);
            if(!w00.isFinished$animation_core_release()) {
                w00.onPlayTimeChanged$animation_core_release(v, z);
            }
            if(!w00.isFinished$animation_core_release()) {
                z1 = false;
            }
        }
        SnapshotStateList snapshotStateList1 = this.j;
        int v3 = snapshotStateList1.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            Transition transition0 = (Transition)snapshotStateList1.get(v4);
            if(!A.areEqual(transition0.getTargetState(), transition0.getCurrentState())) {
                transition0.onFrame$animation_core_release(v, z);
            }
            if(!A.areEqual(transition0.getTargetState(), transition0.getCurrentState())) {
                z1 = false;
            }
        }
        if(z1) {
            this.onTransitionEnd$animation_core_release();
        }
    }

    public final void onTransitionEnd$animation_core_release() {
        this.setStartTimeNanos$animation_core_release(0x8000000000000000L);
        D0 d00 = this.a;
        if(d00 instanceof b0) {
            d00.setCurrentState$animation_core_release(this.getTargetState());
        }
        this.setPlayTimeNanos(0L);
        d00.setRunning$animation_core_release(false);
        SnapshotStateList snapshotStateList0 = this.j;
        int v1 = snapshotStateList0.size();
        for(int v = 0; v < v1; ++v) {
            ((Transition)snapshotStateList0.get(v)).onTransitionEnd$animation_core_release();
        }
    }

    public final void onTransitionStart$animation_core_release(long v) {
        this.setStartTimeNanos$animation_core_release(v);
        this.a.setRunning$animation_core_release(true);
    }

    public final void removeAnimation$animation_core_release(t0 t00) {
        s0 s00 = t00.getData$animation_core_release();
        if(s00 != null) {
            w0 w00 = s00.getAnimation();
            if(w00 != null) {
                this.removeAnimation$animation_core_release(w00);
            }
        }
    }

    public final void removeAnimation$animation_core_release(w0 w00) {
        this.i.remove(w00);
    }

    public final boolean removeTransition$animation_core_release(Transition transition0) {
        return this.j.remove(transition0);
    }

    public final void resetAnimationFraction$animation_core_release(float f) {
        SnapshotStateList snapshotStateList0 = this.i;
        int v = snapshotStateList0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            ((w0)snapshotStateList0.get(v2)).resetAnimationValue$animation_core_release(f);
        }
        SnapshotStateList snapshotStateList1 = this.j;
        int v3 = snapshotStateList1.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            ((Transition)snapshotStateList1.get(v1)).resetAnimationFraction$animation_core_release(f);
        }
    }

    public final void seek(Object object0, Object object1, long v) {
        this.setStartTimeNanos$animation_core_release(0x8000000000000000L);
        D0 d00 = this.a;
        d00.setRunning$animation_core_release(false);
        if(!this.isSeeking() || !A.areEqual(this.getCurrentState(), object0) || !A.areEqual(this.getTargetState(), object1)) {
            if(!A.areEqual(this.getCurrentState(), object0) && d00 instanceof b0) {
                d00.setCurrentState$animation_core_release(object0);
            }
            this.setTargetState$animation_core_release(object1);
            this.setSeeking$animation_core_release(true);
            v0 v00 = new v0(object0, object1);
            this.e.setValue(v00);
        }
        SnapshotStateList snapshotStateList0 = this.j;
        int v2 = snapshotStateList0.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            Transition transition0 = (Transition)snapshotStateList0.get(v3);
            A.checkNotNull(transition0, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if(transition0.isSeeking()) {
                transition0.seek(transition0.getCurrentState(), transition0.getTargetState(), v);
            }
        }
        SnapshotStateList snapshotStateList1 = this.i;
        int v4 = snapshotStateList1.size();
        for(int v1 = 0; v1 < v4; ++v1) {
            ((w0)snapshotStateList1.get(v1)).seekTo$animation_core_release(v);
        }
        this.l = v;
    }

    public final void seekAnimations$animation_core_release(long v) {
        if(this.getStartTimeNanos$animation_core_release() == 0x8000000000000000L) {
            this.setStartTimeNanos$animation_core_release(v);
        }
        this.setPlayTimeNanos(v);
        this.h.setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList0 = this.i;
        int v1 = snapshotStateList0.size();
        for(int v3 = 0; v3 < v1; ++v3) {
            ((w0)snapshotStateList0.get(v3)).seekTo$animation_core_release(v);
        }
        SnapshotStateList snapshotStateList1 = this.j;
        int v4 = snapshotStateList1.size();
        for(int v2 = 0; v2 < v4; ++v2) {
            Transition transition0 = (Transition)snapshotStateList1.get(v2);
            if(!A.areEqual(transition0.getTargetState(), transition0.getCurrentState())) {
                transition0.seekAnimations$animation_core_release(v);
            }
        }
    }

    public final void setInitialAnimations$animation_core_release(g0 g00) {
        SnapshotStateList snapshotStateList0 = this.i;
        int v = snapshotStateList0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            ((w0)snapshotStateList0.get(v2)).setInitialValueAnimation$animation_core_release(g00);
        }
        SnapshotStateList snapshotStateList1 = this.j;
        int v3 = snapshotStateList1.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            ((Transition)snapshotStateList1.get(v1)).setInitialAnimations$animation_core_release(g00);
        }
    }

    public final void setLastSeekedTimeNanos$animation_core_release(long v) {
        this.l = v;
    }

    public final void setPlayTimeNanos(long v) {
        if(this.b == null) {
            this.f.setLongValue(v);
        }
    }

    public final void setSeeking$animation_core_release(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    public final void setStartTimeNanos$animation_core_release(long v) {
        this.g.setLongValue(v);
    }

    public final void setTargetState$animation_core_release(Object object0) {
        this.d.setValue(object0);
    }

    @Override
    public String toString() {
        List list0 = this.getAnimations();
        int v = list0.size();
        String s = "Transition animation values: ";
        for(int v1 = 0; v1 < v; ++v1) {
            s = s + ((w0)list0.get(v1)) + ", ";
        }
        return s;
    }

    public final void updateInitialValues$animation_core_release() {
        SnapshotStateList snapshotStateList0 = this.i;
        int v = snapshotStateList0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            ((w0)snapshotStateList0.get(v2)).updateInitialValue$animation_core_release();
        }
        SnapshotStateList snapshotStateList1 = this.j;
        int v3 = snapshotStateList1.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            ((Transition)snapshotStateList1.get(v1)).updateInitialValues$animation_core_release();
        }
    }

    public final void updateTarget$animation_core_release(Object object0) {
        if(!A.areEqual(this.getTargetState(), object0)) {
            v0 v00 = new v0(this.getTargetState(), object0);
            this.e.setValue(v00);
            if(!A.areEqual(this.getCurrentState(), this.getTargetState())) {
                Object object1 = this.getTargetState();
                this.a.setCurrentState$animation_core_release(object1);
            }
            this.setTargetState$animation_core_release(object0);
            if(!this.isRunning()) {
                this.h.setValue(Boolean.TRUE);
            }
            this.b();
        }
    }
}

