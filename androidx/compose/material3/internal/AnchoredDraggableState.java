package androidx.compose.material3.internal;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.animation.core.e;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.D;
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
import kotlin.jvm.internal.A;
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
    public final l d;
    public final InternalMutatorMutex e;
    public final AnchoredDraggableState.draggableState.1 f;
    public final D0 g;
    public final a2 h;
    public final a2 i;
    public final z0 j;
    public final a2 k;
    public final z0 l;
    public final D0 m;
    public final D0 n;
    public final h o;

    static {
        AnchoredDraggableState.Companion = new AnchoredDraggableState.Companion(null);
    }

    public AnchoredDraggableState(Object object0, l l0, a a0, e e0, l l1) {
        super();
        this.a = l0;
        this.b = a0;
        this.c = e0;
        this.d = l1;
        this.e = new InternalMutatorMutex();
        this.f = new AnchoredDraggableState.draggableState.1(this);
        this.g = S1.mutableStateOf$default(object0, null, 2, null);
        this.h = N1.derivedStateOf(new a() {
            {
                AnchoredDraggableState.this = anchoredDraggableState0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                Object object0 = AnchoredDraggableState.access$getDragTarget(AnchoredDraggableState.this);
                if(object0 == null) {
                    float f = AnchoredDraggableState.this.getOffset();
                    return Float.isNaN(f) ? AnchoredDraggableState.this.getCurrentValue() : AnchoredDraggableState.access$computeTarget(AnchoredDraggableState.this, f, AnchoredDraggableState.this.getCurrentValue(), 0.0f);
                }
                return object0;
            }
        });
        this.i = N1.derivedStateOf(new a() {
            {
                AnchoredDraggableState.this = anchoredDraggableState0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                Object object0 = AnchoredDraggableState.access$getDragTarget(AnchoredDraggableState.this);
                if(object0 == null) {
                    float f = AnchoredDraggableState.this.getOffset();
                    return Float.isNaN(f) ? AnchoredDraggableState.this.getCurrentValue() : AnchoredDraggableState.access$computeTargetWithoutThresholds(AnchoredDraggableState.this, f, AnchoredDraggableState.this.getCurrentValue());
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
                float f = ((E)AnchoredDraggableState.this.getAnchors()).positionOf(AnchoredDraggableState.this.getCurrentValue());
                float f1 = ((E)AnchoredDraggableState.this.getAnchors()).positionOf(AnchoredDraggableState.this.getClosestValue$material3_release()) - f;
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
        this.o = new h(this);
    }

    public AnchoredDraggableState(Object object0, l l0, a a0, e e0, l l1, int v, s s0) {
        if((v & 16) != 0) {
            l1 = androidx.compose.material3.internal.AnchoredDraggableState.1.INSTANCE;
        }
        this(object0, l0, a0, e0, l1);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.internal.AnchoredDraggableState.1 extends Lambda implements l {
            public static final androidx.compose.material3.internal.AnchoredDraggableState.1 INSTANCE;

            static {
                androidx.compose.material3.internal.AnchoredDraggableState.1.INSTANCE = new androidx.compose.material3.internal.AnchoredDraggableState.1();
            }

            public androidx.compose.material3.internal.AnchoredDraggableState.1() {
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

    public AnchoredDraggableState(Object object0, v v0, l l0, a a0, e e0, l l1) {
        this(object0, l0, a0, e0, l1);
        this.n.setValue(v0);
        AnchoredDraggableState.trySnapTo.1 anchoredDraggableState$trySnapTo$10 = new AnchoredDraggableState.trySnapTo.1(this, object0);
        this.e.tryMutate(anchoredDraggableState$trySnapTo$10);
    }

    public AnchoredDraggableState(Object object0, v v0, l l0, a a0, e e0, l l1, int v1, s s0) {
        if((v1 & 0x20) != 0) {
            l1 = androidx.compose.material3.internal.AnchoredDraggableState.2.INSTANCE;
        }
        this(object0, v0, l0, a0, e0, l1);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.internal.AnchoredDraggableState.2 extends Lambda implements l {
            public static final androidx.compose.material3.internal.AnchoredDraggableState.2 INSTANCE;

            static {
                androidx.compose.material3.internal.AnchoredDraggableState.2.INSTANCE = new androidx.compose.material3.internal.AnchoredDraggableState.2();
            }

            public androidx.compose.material3.internal.AnchoredDraggableState.2() {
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

    public final Object a(float f, float f1, Object object0) {
        Object object1;
        E e0 = (E)this.getAnchors();
        float f2 = e0.positionOf(object0);
        float f3 = ((Number)this.b.invoke()).floatValue();
        int v = Float.compare(f2, f);
        if(v != 0 && !Float.isNaN(f2)) {
            l l0 = this.a;
            if(v < 0) {
                if(Float.compare(f1, f3) >= 0) {
                    object0 = e0.closestAnchor(f, true);
                    A.checkNotNull(object0);
                    return object0;
                }
                object1 = e0.closestAnchor(f, true);
                A.checkNotNull(object1);
                return f < Math.abs(Math.abs(((Number)l0.invoke(Math.abs(e0.positionOf(object1) - f2))).floatValue()) + f2) ? object0 : object1;
            }
            if(Float.compare(f1, -f3) <= 0) {
                object0 = e0.closestAnchor(f, false);
                A.checkNotNull(object0);
                return object0;
            }
            object1 = e0.closestAnchor(f, false);
            A.checkNotNull(object1);
            float f4 = Math.abs(f2 - Math.abs(((Number)l0.invoke(Math.abs(f2 - e0.positionOf(object1)))).floatValue()));
            if(f < 0.0f) {
                return Math.abs(f) < f4 ? object0 : object1;
            }
            return f > f4 ? object0 : object1;
        }
        return object0;
    }

    public static final Object access$computeTarget(AnchoredDraggableState anchoredDraggableState0, float f, Object object0, float f1) {
        return anchoredDraggableState0.a(f, f1, object0);
    }

    public static final Object access$computeTargetWithoutThresholds(AnchoredDraggableState anchoredDraggableState0, float f, Object object0) {
        Object object1;
        E e0 = (E)anchoredDraggableState0.getAnchors();
        float f1 = e0.positionOf(object0);
        int v = Float.compare(f1, f);
        if(v != 0 && !Float.isNaN(f1)) {
            if(v < 0) {
                object1 = e0.closestAnchor(f, true);
                return object1 == null ? object0 : object1;
            }
            object1 = e0.closestAnchor(f, false);
            return object1 == null ? object0 : object1;
        }
        return object0;
    }

    public static final Object access$getDragTarget(AnchoredDraggableState anchoredDraggableState0) {
        return anchoredDraggableState0.m.getValue();
    }

    public static final void access$setCurrentValue(AnchoredDraggableState anchoredDraggableState0, Object object0) {
        anchoredDraggableState0.b(object0);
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

    public final Object anchoredDrag(MutatePriority mutatePriority0, q q0, d d0) {
        AnchoredDraggableState anchoredDraggableState0;
        androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.1 anchoredDraggableState$anchoredDrag$10;
        if(d0 instanceof androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.1) {
            anchoredDraggableState$anchoredDrag$10 = (androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.1)d0;
            int v = anchoredDraggableState$anchoredDrag$10.label;
            if((v & 0x80000000) == 0) {
                anchoredDraggableState$anchoredDrag$10 = new ContinuationImpl(d0) {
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
                        return AnchoredDraggableState.this.anchoredDrag(null, null, this);
                    }
                };
            }
            else {
                anchoredDraggableState$anchoredDrag$10.label = v ^ 0x80000000;
            }
        }
        else {
            anchoredDraggableState$anchoredDrag$10 = new ContinuationImpl(d0) {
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
                    return AnchoredDraggableState.this.anchoredDrag(null, null, this);
                }
            };
        }
        Object object0 = anchoredDraggableState$anchoredDrag$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(anchoredDraggableState$anchoredDrag$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.2 anchoredDraggableState$anchoredDrag$20 = new l(q0, null) {
                        final q $block;
                        int label;

                        {
                            AnchoredDraggableState.this = anchoredDraggableState0;
                            this.$block = q0;
                            super(1, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(d d0) {
                            return new androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.2(AnchoredDraggableState.this, this.$block, d0);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((d)object0));
                        }

                        public final Object invoke(d d0) {
                            return ((androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.2)this.create(d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.2.1 anchoredDraggableState$anchoredDrag$2$10 = new a() {
                                        {
                                            AnchoredDraggableState.this = anchoredDraggableState0;
                                            super(0);
                                        }

                                        public final v invoke() {
                                            return AnchoredDraggableState.this.getAnchors();
                                        }

                                        @Override  // U7.a
                                        public Object invoke() {
                                            return this.invoke();
                                        }
                                    };
                                    androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.2.2 anchoredDraggableState$anchoredDrag$2$20 = new p(AnchoredDraggableState.this, null) {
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
                                            d d1 = new androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.2.2(this.$block, AnchoredDraggableState.this, d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        public final Object invoke(v v0, d d0) {
                                            return ((androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((v)object0), ((d)object1));
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    this.label = 1;
                                                    return this.$block.invoke(AnchoredDraggableState.this.o, ((v)this.L$0), this) == object1 ? object1 : L.INSTANCE;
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
                                    return AnchoredDraggableKt.access$restartable(anchoredDraggableState$anchoredDrag$2$10, anchoredDraggableState$anchoredDrag$2$20, this) == object1 ? object1 : L.INSTANCE;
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
                    anchoredDraggableState$anchoredDrag$10.L$0 = this;
                    anchoredDraggableState$anchoredDrag$10.label = 1;
                    if(this.e.mutate(mutatePriority0, anchoredDraggableState$anchoredDrag$20, anchoredDraggableState$anchoredDrag$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    anchoredDraggableState0 = this;
                    goto label_29;
                }
                anchoredDraggableState0 = this;
                break;
            }
            case 1: {
                anchoredDraggableState0 = (AnchoredDraggableState)anchoredDraggableState$anchoredDrag$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
            label_29:
                Object object2 = ((E)anchoredDraggableState0.getAnchors()).closestAnchor(anchoredDraggableState0.getOffset());
                if(object2 != null && Math.abs(anchoredDraggableState0.getOffset() - ((E)anchoredDraggableState0.getAnchors()).positionOf(object2)) <= 0.5f && ((Boolean)anchoredDraggableState0.d.invoke(object2)).booleanValue()) {
                    anchoredDraggableState0.b(object2);
                }
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object3 = ((E)anchoredDraggableState0.getAnchors()).closestAnchor(anchoredDraggableState0.getOffset());
        if(object3 != null && Math.abs(anchoredDraggableState0.getOffset() - ((E)anchoredDraggableState0.getAnchors()).positionOf(object3)) <= 0.5f && ((Boolean)anchoredDraggableState0.d.invoke(object3)).booleanValue()) {
            anchoredDraggableState0.b(object3);
        }
        return L.INSTANCE;
    }

    public final Object anchoredDrag(Object object0, MutatePriority mutatePriority0, U7.r r0, d d0) {
        AnchoredDraggableState anchoredDraggableState0;
        androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.3 anchoredDraggableState$anchoredDrag$30;
        if(d0 instanceof androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.3) {
            anchoredDraggableState$anchoredDrag$30 = (androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.3)d0;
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
                if(((E)this.getAnchors()).hasAnchorFor(object0)) {
                    try {
                        androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.4 anchoredDraggableState$anchoredDrag$40 = new l(object0, r0, null) {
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
                                return new androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.4(AnchoredDraggableState.this, this.$targetValue, this.$block, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((d)object0));
                            }

                            public final Object invoke(d d0) {
                                return ((androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.4)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        AnchoredDraggableState.access$setDragTarget(AnchoredDraggableState.this, this.$targetValue);
                                        androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.4.1 anchoredDraggableState$anchoredDrag$4$10 = new a() {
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
                                        androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.4.2 anchoredDraggableState$anchoredDrag$4$20 = new p(AnchoredDraggableState.this, null) {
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
                                                d d1 = new androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.4.2(this.$block, AnchoredDraggableState.this, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((Pair)object0), ((d)object1));
                                            }

                                            public final Object invoke(Pair pair0, d d0) {
                                                return ((androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag.4.2)this.create(pair0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        Pair pair0 = (Pair)this.L$0;
                                                        this.label = 1;
                                                        return this.$block.invoke(AnchoredDraggableState.this.o, ((v)pair0.component1()), pair0.component2(), this) == object1 ? object1 : L.INSTANCE;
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
                                        return AnchoredDraggableKt.access$restartable(anchoredDraggableState$anchoredDrag$4$10, anchoredDraggableState$anchoredDrag$4$20, this) == object1 ? object1 : L.INSTANCE;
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
                        anchoredDraggableState$anchoredDrag$30.L$0 = this;
                        anchoredDraggableState$anchoredDrag$30.label = 1;
                        if(this.e.mutate(mutatePriority0, anchoredDraggableState$anchoredDrag$40, anchoredDraggableState$anchoredDrag$30) == object2) {
                            return object2;
                        }
                    }
                    catch(Throwable throwable0) {
                        anchoredDraggableState0 = this;
                        goto label_32;
                    }
                    anchoredDraggableState0 = this;
                    break;
                }
                this.b(object0);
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
            label_32:
                anchoredDraggableState0.m.setValue(null);
                Object object3 = ((E)anchoredDraggableState0.getAnchors()).closestAnchor(anchoredDraggableState0.getOffset());
                if(object3 != null && Math.abs(anchoredDraggableState0.getOffset() - ((E)anchoredDraggableState0.getAnchors()).positionOf(object3)) <= 0.5f && ((Boolean)anchoredDraggableState0.d.invoke(object3)).booleanValue()) {
                    anchoredDraggableState0.b(object3);
                }
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        anchoredDraggableState0.m.setValue(null);
        Object object4 = ((E)anchoredDraggableState0.getAnchors()).closestAnchor(anchoredDraggableState0.getOffset());
        if(object4 != null && Math.abs(anchoredDraggableState0.getOffset() - ((E)anchoredDraggableState0.getAnchors()).positionOf(object4)) <= 0.5f && ((Boolean)anchoredDraggableState0.d.invoke(object4)).booleanValue()) {
            anchoredDraggableState0.b(object4);
            return L.INSTANCE;
        }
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

    public final void b(Object object0) {
        this.g.setValue(object0);
    }

    public final float dispatchRawDelta(float f) {
        float f1 = this.newOffsetForDelta$material3_release(f);
        float f2 = Float.isNaN(this.getOffset()) ? 0.0f : this.getOffset();
        this.j.setFloatValue(f1);
        return f1 - f2;
    }

    public final v getAnchors() {
        return (v)this.n.getValue();
    }

    public final e getAnimationSpec() {
        return this.c;
    }

    public final Object getClosestValue$material3_release() {
        return this.i.getValue();
    }

    public final l getConfirmValueChange$material3_release() {
        return this.d;
    }

    public final Object getCurrentValue() {
        return this.g.getValue();
    }

    public final D getDraggableState$material3_release() {
        return this.f;
    }

    public final float getLastVelocity() {
        return this.l.getFloatValue();
    }

    public final float getOffset() {
        return this.j.getFloatValue();
    }

    public final l getPositionalThreshold$material3_release() {
        return this.a;
    }

    public final float getProgress() {
        return ((Number)this.k.getValue()).floatValue();
    }

    public final Object getTargetValue() {
        return this.h.getValue();
    }

    public final a getVelocityThreshold$material3_release() {
        return this.b;
    }

    public final boolean isAnimationRunning() {
        return this.m.getValue() != null;
    }

    // 去混淆评级： 低(20)
    public final float newOffsetForDelta$material3_release(float f) {
        return Float.isNaN(this.getOffset()) ? B.coerceIn(f + 0.0f, ((E)this.getAnchors()).minAnchor(), ((E)this.getAnchors()).maxAnchor()) : B.coerceIn(this.getOffset() + f, ((E)this.getAnchors()).minAnchor(), ((E)this.getAnchors()).maxAnchor());
    }

    public final float requireOffset() {
        if(Float.isNaN(this.getOffset())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return this.getOffset();
    }

    public final Object settle(float f, d d0) {
        Object object0 = this.getCurrentValue();
        Object object1 = this.a(this.requireOffset(), f, object0);
        if(((Boolean)this.d.invoke(object1)).booleanValue()) {
            Object object2 = AnchoredDraggableKt.animateTo(this, object1, f, d0);
            return object2 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object2 : L.INSTANCE;
        }
        Object object3 = AnchoredDraggableKt.animateTo(this, object0, f, d0);
        return object3 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object3 : L.INSTANCE;
    }

    public final void updateAnchors(v v0, Object object0) {
        if(!A.areEqual(this.getAnchors(), v0)) {
            this.n.setValue(v0);
            AnchoredDraggableState.trySnapTo.1 anchoredDraggableState$trySnapTo$10 = new AnchoredDraggableState.trySnapTo.1(this, object0);
            if(!this.e.tryMutate(anchoredDraggableState$trySnapTo$10)) {
                this.m.setValue(object0);
            }
        }
    }

    public static void updateAnchors$default(AnchoredDraggableState anchoredDraggableState0, v v0, Object object0, int v1, Object object1) {
        if((v1 & 2) != 0) {
            if(Float.isNaN(anchoredDraggableState0.getOffset())) {
                object0 = anchoredDraggableState0.getTargetValue();
            }
            else {
                object0 = ((E)v0).closestAnchor(anchoredDraggableState0.getOffset());
                if(object0 == null) {
                    object0 = anchoredDraggableState0.getTargetValue();
                }
            }
        }
        anchoredDraggableState0.updateAnchors(v0, object0);
    }
}

