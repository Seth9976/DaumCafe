package androidx.compose.foundation.gestures;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.z;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.z0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlin.t;

public final class AnchoredDraggableState {
    public static final int $stable;
    public static final AnchoredDraggableState.Companion Companion;
    public final l a;
    public final a b;
    public final e c;
    public final z d;
    public final l e;
    public final MutatorMutex f;
    public final D0 g;
    public final D0 h;
    public final a2 i;
    public final z0 j;
    public final a2 k;
    public final z0 l;
    public final D0 m;
    public final D0 n;
    public final b o;

    static {
        AnchoredDraggableState.Companion = new AnchoredDraggableState.Companion(null);
    }

    public AnchoredDraggableState(Object object0, l l0, a a0, e e0, z z0, l l1) {
        super();
        this.a = l0;
        this.b = a0;
        this.c = e0;
        this.d = z0;
        this.e = l1;
        this.f = new MutatorMutex();
        this.g = S1.mutableStateOf$default(object0, null, 2, null);
        this.h = S1.mutableStateOf$default(object0, null, 2, null);
        this.i = N1.derivedStateOf(new a() {
            {
                AnchoredDraggableState.this = anchoredDraggableState0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                Object object0 = AnchoredDraggableState.access$getDragTarget(AnchoredDraggableState.this);
                if(object0 == null) {
                    AnchoredDraggableState anchoredDraggableState0 = AnchoredDraggableState.this;
                    if(!Float.isNaN(anchoredDraggableState0.getOffset())) {
                        Object object1 = ((F)anchoredDraggableState0.getAnchors()).closestAnchor(anchoredDraggableState0.getOffset());
                        return object1 == null ? anchoredDraggableState0.getCurrentValue() : object1;
                    }
                    return anchoredDraggableState0.getCurrentValue();
                }
                return object0;
            }
        });
        this.j = U0.mutableFloatStateOf(NaNf);
        this.k = N1.derivedStateOf(N1.structuralEqualityPolicy(), new a() {
            {
                AnchoredDraggableState.this = anchoredDraggableState0;
                super(0);
            }

            public final Float invoke() {
                float f = ((F)AnchoredDraggableState.this.getAnchors()).positionOf(AnchoredDraggableState.this.getSettledValue());
                float f1 = ((F)AnchoredDraggableState.this.getAnchors()).positionOf(AnchoredDraggableState.this.getTargetValue()) - f;
                float f2 = Math.abs(f1);
                float f3 = 1.0f;
                if(!Float.isNaN(f2) && f2 > 0.000001f) {
                    float f4 = (AnchoredDraggableState.this.requireOffset() - f) / f1;
                    if(f4 < 0.000001f) {
                        return 0.0f;
                    }
                    if(f4 <= 0.999999f) {
                        f3 = f4;
                    }
                }
                return f3;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.l = U0.mutableFloatStateOf(0.0f);
        this.m = S1.mutableStateOf$default(null, null, 2, null);
        this.n = S1.mutableStateOf$default(AnchoredDraggableKt.access$emptyDraggableAnchors(), null, 2, null);
        this.o = new b(this);
    }

    public AnchoredDraggableState(Object object0, l l0, a a0, e e0, z z0, l l1, int v, s s0) {
        if((v & 0x20) != 0) {
            l1 = androidx.compose.foundation.gestures.AnchoredDraggableState.1.INSTANCE;
        }
        this(object0, l0, a0, e0, z0, l1);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.gestures.AnchoredDraggableState.1 extends Lambda implements l {
            public static final androidx.compose.foundation.gestures.AnchoredDraggableState.1 INSTANCE;

            static {
                androidx.compose.foundation.gestures.AnchoredDraggableState.1.INSTANCE = new androidx.compose.foundation.gestures.AnchoredDraggableState.1();
            }

            public androidx.compose.foundation.gestures.AnchoredDraggableState.1() {
                super(1);
            }

            public final Boolean invoke(Object object0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }

    }

    public AnchoredDraggableState(Object object0, A a0, l l0, a a1, e e0, z z0, l l1) {
        this(object0, l0, a1, e0, z0, l1);
        this.n.setValue(a0);
        this.a(object0);
    }

    public AnchoredDraggableState(Object object0, A a0, l l0, a a1, e e0, z z0, l l1, int v, s s0) {
        l l2 = (v & 0x40) == 0 ? l1 : androidx.compose.foundation.gestures.AnchoredDraggableState.2.INSTANCE;
        this(object0, a0, l0, a1, e0, z0, l2);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.gestures.AnchoredDraggableState.2 extends Lambda implements l {
            public static final androidx.compose.foundation.gestures.AnchoredDraggableState.2 INSTANCE;

            static {
                androidx.compose.foundation.gestures.AnchoredDraggableState.2.INSTANCE = new androidx.compose.foundation.gestures.AnchoredDraggableState.2();
            }

            public androidx.compose.foundation.gestures.AnchoredDraggableState.2() {
                super(1);
            }

            public final Boolean invoke(Object object0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }

    }

    public final boolean a(Object object0) {
        MutatorMutex mutatorMutex0 = this.f;
        if(mutatorMutex0.tryLock()) {
            try {
                b b0 = this.o;
                float f = ((F)this.getAnchors()).positionOf(object0);
                if(!Float.isNaN(f)) {
                    androidx.compose.foundation.gestures.a.dragTo$default(b0, f, 0.0f, 2, null);
                    this.m.setValue(null);
                }
                this.g.setValue(object0);
                this.h.setValue(object0);
            }
            catch(Throwable throwable0) {
                mutatorMutex0.unlock();
                throw throwable0;
            }
            mutatorMutex0.unlock();
            return true;
        }
        return false;
    }

    public static final Object access$getDragTarget(AnchoredDraggableState anchoredDraggableState0) {
        return anchoredDraggableState0.m.getValue();
    }

    public static final void access$setCurrentValue(AnchoredDraggableState anchoredDraggableState0, Object object0) {
        anchoredDraggableState0.g.setValue(object0);
    }

    public static final void access$setDragTarget(AnchoredDraggableState anchoredDraggableState0, Object object0) {
        anchoredDraggableState0.m.setValue(object0);
    }

    public static final void access$setLastVelocity(AnchoredDraggableState anchoredDraggableState0, float f) {
        anchoredDraggableState0.l.setFloatValue(f);
    }

    public static final void access$setOffset(AnchoredDraggableState anchoredDraggableState0, float f) {
        anchoredDraggableState0.j.setFloatValue(f);
    }

    public static final void access$setSettledValue(AnchoredDraggableState anchoredDraggableState0, Object object0) {
        anchoredDraggableState0.h.setValue(object0);
    }

    public final Object anchoredDrag(MutatePriority mutatePriority0, q q0, d d0) {
        androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.2 anchoredDraggableState$anchoredDrag$20 = new l(q0, null) {
            final q $block;
            int label;

            {
                AnchoredDraggableState.this = anchoredDraggableState0;
                this.$block = q0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.2(AnchoredDraggableState.this, this.$block, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.2.1 anchoredDraggableState$anchoredDrag$2$10 = new a() {
                            {
                                AnchoredDraggableState.this = anchoredDraggableState0;
                                super(0);
                            }

                            public final A invoke() {
                                return AnchoredDraggableState.this.getAnchors();
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        };
                        androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.2.2 anchoredDraggableState$anchoredDrag$2$20 = new p(AnchoredDraggableState.this, null) {
                            final q $block;
                            Object L$0;
                            int label;

                            {
                                this.$block = q0;
                                AnchoredDraggableState.this = anchoredDraggableState0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.2.2(this.$block, AnchoredDraggableState.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(A a0, d d0) {
                                return ((androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.2.2)this.create(a0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((A)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return this.$block.invoke(AnchoredDraggableState.this.o, ((A)this.L$0), this) == object1 ? object1 : L.INSTANCE;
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
                        this.label = 1;
                        if(AnchoredDraggableKt.access$restartable(anchoredDraggableState$anchoredDrag$2$10, anchoredDraggableState$anchoredDrag$2$20, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                Object object2 = ((F)AnchoredDraggableState.this.getAnchors()).closestAnchor(AnchoredDraggableState.this.getOffset());
                if(object2 != null) {
                    float f = ((F)AnchoredDraggableState.this.getAnchors()).positionOf(object2);
                    if(Math.abs(AnchoredDraggableState.this.getOffset() - f) < 0.5f && ((Boolean)AnchoredDraggableState.this.getConfirmValueChange$foundation_release().invoke(object2)).booleanValue()) {
                        AnchoredDraggableState.access$setSettledValue(AnchoredDraggableState.this, object2);
                        AnchoredDraggableState.access$setCurrentValue(AnchoredDraggableState.this, object2);
                    }
                }
                return L.INSTANCE;
            }
        };
        Object object0 = this.f.mutate(mutatePriority0, anchoredDraggableState$anchoredDrag$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object anchoredDrag(Object object0, MutatePriority mutatePriority0, U7.r r0, d d0) {
        AnchoredDraggableState anchoredDraggableState0;
        androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.3 anchoredDraggableState$anchoredDrag$30;
        if(d0 instanceof androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.3) {
            anchoredDraggableState$anchoredDrag$30 = (androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.3)d0;
            int v = anchoredDraggableState$anchoredDrag$30.label;
            if((v & 0x80000000) == 0) {
                anchoredDraggableState$anchoredDrag$30 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AnchoredDraggableState.this = anchoredDraggableState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AnchoredDraggableState.this.anchoredDrag(null, null, null, this);
                    }
                };
            }
            else {
                anchoredDraggableState$anchoredDrag$30.label = v ^ 0x80000000;
            }
        }
        else {
            anchoredDraggableState$anchoredDrag$30 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AnchoredDraggableState.this = anchoredDraggableState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AnchoredDraggableState.this.anchoredDrag(null, null, null, this);
                }
            };
        }
        Object object1 = anchoredDraggableState$anchoredDrag$30.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(anchoredDraggableState$anchoredDrag$30.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(((F)this.getAnchors()).hasAnchorFor(object0)) {
                    try {
                        androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.4 anchoredDraggableState$anchoredDrag$40 = new l(object0, r0, null) {
                            final U7.r $block;
                            final Object $targetValue;
                            int label;

                            {
                                AnchoredDraggableState.this = anchoredDraggableState0;
                                this.$targetValue = object0;
                                this.$block = r0;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(d d0) {
                                return new androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.4(AnchoredDraggableState.this, this.$targetValue, this.$block, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((d)object0));
                            }

                            public final Object invoke(d d0) {
                                return ((androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.4)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        AnchoredDraggableState.access$setDragTarget(AnchoredDraggableState.this, this.$targetValue);
                                        androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.4.1 anchoredDraggableState$anchoredDrag$4$10 = new a() {
                                            {
                                                AnchoredDraggableState.this = anchoredDraggableState0;
                                                super(0);
                                            }

                                            @Override  // U7.a
                                            public Object invoke() {
                                                return this.invoke();
                                            }

                                            public final Pair invoke() {
                                                return t.to(AnchoredDraggableState.this.getAnchors(), AnchoredDraggableState.this.getTargetValue());
                                            }
                                        };
                                        androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.4.2 anchoredDraggableState$anchoredDrag$4$20 = new p(AnchoredDraggableState.this, null) {
                                            final U7.r $block;
                                            Object L$0;
                                            int label;

                                            {
                                                this.$block = r0;
                                                AnchoredDraggableState.this = anchoredDraggableState0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                d d1 = new androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.4.2(this.$block, AnchoredDraggableState.this, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((Pair)object0), ((d)object1));
                                            }

                                            public final Object invoke(Pair pair0, d d0) {
                                                return ((androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag.4.2)this.create(pair0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        Pair pair0 = (Pair)this.L$0;
                                                        this.label = 1;
                                                        return this.$block.invoke(AnchoredDraggableState.this.o, ((A)pair0.component1()), pair0.component2(), this) == object1 ? object1 : L.INSTANCE;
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
                                        this.label = 1;
                                        if(AnchoredDraggableKt.access$restartable(anchoredDraggableState$anchoredDrag$4$10, anchoredDraggableState$anchoredDrag$4$20, this) == object1) {
                                            return object1;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                if(((Boolean)AnchoredDraggableState.this.getConfirmValueChange$foundation_release().invoke(this.$targetValue)).booleanValue()) {
                                    float f = ((F)AnchoredDraggableState.this.getAnchors()).positionOf(this.$targetValue);
                                    float f1 = AnchoredDraggableState.this.getLastVelocity();
                                    AnchoredDraggableState.this.o.dragTo(f, f1);
                                    AnchoredDraggableState.access$setSettledValue(AnchoredDraggableState.this, this.$targetValue);
                                    AnchoredDraggableState.access$setCurrentValue(AnchoredDraggableState.this, this.$targetValue);
                                }
                                return L.INSTANCE;
                            }
                        };
                        anchoredDraggableState$anchoredDrag$30.L$0 = this;
                        anchoredDraggableState$anchoredDrag$30.label = 1;
                        if(this.f.mutate(mutatePriority0, anchoredDraggableState$anchoredDrag$40, anchoredDraggableState$anchoredDrag$30) == object2) {
                            return object2;
                        }
                    }
                    catch(Throwable throwable0) {
                        anchoredDraggableState0 = this;
                        anchoredDraggableState0.m.setValue(null);
                        throw throwable0;
                    }
                    anchoredDraggableState0 = this;
                    break;
                }
                if(((Boolean)this.e.invoke(object0)).booleanValue()) {
                    this.h.setValue(object0);
                    this.g.setValue(object0);
                }
                return L.INSTANCE;
            }
            case 1: {
                anchoredDraggableState0 = (AnchoredDraggableState)anchoredDraggableState$anchoredDrag$30.L$0;
                try {
                    r.throwOnFailure(object1);
                    break;
                }
                catch(Throwable throwable0) {
                }
                anchoredDraggableState0.m.setValue(null);
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        anchoredDraggableState0.m.setValue(null);
        return L.INSTANCE;
    }

    public static Object anchoredDrag$default(AnchoredDraggableState anchoredDraggableState0, MutatePriority mutatePriority0, q q0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            mutatePriority0 = MutatePriority.Default;
        }
        return anchoredDraggableState0.anchoredDrag(mutatePriority0, q0, d0);
    }

    public static Object anchoredDrag$default(AnchoredDraggableState anchoredDraggableState0, Object object0, MutatePriority mutatePriority0, U7.r r0, d d0, int v, Object object1) {
        if((v & 2) != 0) {
            mutatePriority0 = MutatePriority.Default;
        }
        return anchoredDraggableState0.anchoredDrag(object0, mutatePriority0, r0, d0);
    }

    public final float dispatchRawDelta(float f) {
        float f1 = this.newOffsetForDelta$foundation_release(f);
        float f2 = Float.isNaN(this.getOffset()) ? 0.0f : this.getOffset();
        this.j.setFloatValue(f1);
        return f1 - f2;
    }

    public final A getAnchors() {
        return (A)this.n.getValue();
    }

    public final l getConfirmValueChange$foundation_release() {
        return this.e;
    }

    public final Object getCurrentValue() {
        return this.g.getValue();
    }

    public final z getDecayAnimationSpec() {
        return this.d;
    }

    public final float getLastVelocity() {
        return this.l.getFloatValue();
    }

    public final float getOffset() {
        return this.j.getFloatValue();
    }

    public final l getPositionalThreshold$foundation_release() {
        return this.a;
    }

    public final float getProgress() {
        return ((Number)this.k.getValue()).floatValue();
    }

    @f
    public static void getProgress$annotations() {
    }

    public final Object getSettledValue() {
        return this.h.getValue();
    }

    public final e getSnapAnimationSpec() {
        return this.c;
    }

    public final Object getTargetValue() {
        return this.i.getValue();
    }

    public final a getVelocityThreshold$foundation_release() {
        return this.b;
    }

    public final boolean isAnimationRunning() {
        return this.m.getValue() != null;
    }

    // 去混淆评级： 低(20)
    public final float newOffsetForDelta$foundation_release(float f) {
        return Float.isNaN(this.getOffset()) ? B.coerceIn(f + 0.0f, ((F)this.getAnchors()).minAnchor(), ((F)this.getAnchors()).maxAnchor()) : B.coerceIn(this.getOffset() + f, ((F)this.getAnchors()).minAnchor(), ((F)this.getAnchors()).maxAnchor());
    }

    public final float progress(Object object0, Object object1) {
        float f = ((F)this.getAnchors()).positionOf(object0);
        float f1 = ((F)this.getAnchors()).positionOf(object1);
        float f2 = (B.coerceIn(this.getOffset(), Math.min(f, f1), Math.max(f, f1)) - f) / (f1 - f);
        if(!Float.isNaN(f2)) {
            if(f2 < 0.000001f) {
                return 0.0f;
            }
            return f2 > 0.999999f ? 1.0f : Math.abs(f2);
        }
        return 1.0f;
    }

    public final float requireOffset() {
        if(Float.isNaN(this.getOffset())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return this.getOffset();
    }

    public final Object settle(float f, d d0) {
        boolean z = false;
        Object object0 = this.getCurrentValue();
        float f1 = this.requireOffset();
        F f2 = (F)this.getAnchors();
        float f3 = f2.positionOf(object0);
        float f4 = ((Number)this.b.invoke()).floatValue();
        if(f3 != f1 && !Float.isNaN(f3)) {
            if(Float.compare(Math.abs(f), Math.abs(f4)) >= 0) {
                if(Math.signum(f) > 0.0f) {
                    z = true;
                }
                Object object1 = f2.closestAnchor(f1, z);
                kotlin.jvm.internal.A.checkNotNull(object1);
                return ((Boolean)this.e.invoke(object1)).booleanValue() ? AnchoredDraggableKt.animateToWithDecay(this, object1, f, d0) : AnchoredDraggableKt.animateToWithDecay(this, object0, f, d0);
            }
            if(f1 - f3 > 0.0f) {
                z = true;
            }
            Object object2 = f2.closestAnchor(f1, z);
            kotlin.jvm.internal.A.checkNotNull(object2);
            Float float0 = Math.abs(f3 - f2.positionOf(object2));
            if(Math.abs(f3 - f1) > Math.abs(((Number)this.a.invoke(float0)).floatValue())) {
                return ((Boolean)this.e.invoke(object2)).booleanValue() ? AnchoredDraggableKt.animateToWithDecay(this, object2, f, d0) : AnchoredDraggableKt.animateToWithDecay(this, object0, f, d0);
            }
        }
        return ((Boolean)this.e.invoke(object0)).booleanValue() ? AnchoredDraggableKt.animateToWithDecay(this, object0, f, d0) : AnchoredDraggableKt.animateToWithDecay(this, object0, f, d0);
    }

    public final void updateAnchors(A a0, Object object0) {
        if(!kotlin.jvm.internal.A.areEqual(this.getAnchors(), a0)) {
            this.n.setValue(a0);
            if(!this.a(object0)) {
                this.m.setValue(object0);
            }
        }
    }

    public static void updateAnchors$default(AnchoredDraggableState anchoredDraggableState0, A a0, Object object0, int v, Object object1) {
        if((v & 2) != 0) {
            if(Float.isNaN(anchoredDraggableState0.getOffset())) {
                object0 = anchoredDraggableState0.getTargetValue();
            }
            else {
                object0 = ((F)a0).closestAnchor(anchoredDraggableState0.getOffset());
                if(object0 == null) {
                    object0 = anchoredDraggableState0.getTargetValue();
                }
            }
        }
        anchoredDraggableState0.updateAnchors(a0, object0);
    }
}

