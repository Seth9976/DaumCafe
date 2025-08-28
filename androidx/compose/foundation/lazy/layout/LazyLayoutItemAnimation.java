package androidx.compose.foundation.lazy.layout;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.l0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.u0;
import g0.u;
import g0.v;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;

public final class LazyLayoutItemAnimation {
    public static final int $stable;
    public static final w Companion;
    public final V a;
    public final u0 b;
    public final a c;
    public H d;
    public H e;
    public H f;
    public boolean g;
    public final D0 h;
    public final D0 i;
    public final D0 j;
    public final D0 k;
    public long l;
    public long m;
    public GraphicsLayer n;
    public final Animatable o;
    public final Animatable p;
    public final D0 q;
    public long r;
    public static final long s;

    static {
        LazyLayoutItemAnimation.Companion = new w(null);
        LazyLayoutItemAnimation.$stable = 8;
        LazyLayoutItemAnimation.s = v.IntOffset(0x7FFFFFFF, 0x7FFFFFFF);
    }

    public LazyLayoutItemAnimation(V v0, u0 u00, a a0) {
        super();
        this.a = v0;
        this.b = u00;
        this.c = a0;
        this.h = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.i = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.j = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.k = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.l = LazyLayoutItemAnimation.s;
        this.m = u.Companion.getZero-nOcc-ac();
        this.n = u00 == null ? null : u00.createGraphicsLayer();
        this.o = new Animatable(u.box-impl(u.Companion.getZero-nOcc-ac()), H0.getVectorConverter(u.Companion), null, null, 12, null);
        this.p = new Animatable(1.0f, H0.getVectorConverter(kotlin.jvm.internal.u.INSTANCE), null, null, 12, null);
        this.q = S1.mutableStateOf$default(u.box-impl(u.Companion.getZero-nOcc-ac()), null, 2, null);
        this.r = LazyLayoutItemAnimation.s;
    }

    public LazyLayoutItemAnimation(V v0, u0 u00, a a0, int v1, s s0) {
        if((v1 & 2) != 0) {
            u00 = null;
        }
        if((v1 & 4) != 0) {
            a0 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.1.INSTANCE;
        }
        this(v0, u00, a0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.1 extends Lambda implements a {
            public static final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.1.INSTANCE = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.1();
            }

            public androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public static final void access$setAppearanceAnimationInProgress(LazyLayoutItemAnimation lazyLayoutItemAnimation0, boolean z) {
        lazyLayoutItemAnimation0.i.setValue(Boolean.valueOf(z));
    }

    public static final void access$setDisappearanceAnimationFinished(LazyLayoutItemAnimation lazyLayoutItemAnimation0, boolean z) {
        lazyLayoutItemAnimation0.k.setValue(Boolean.valueOf(z));
    }

    public static final void access$setDisappearanceAnimationInProgress(LazyLayoutItemAnimation lazyLayoutItemAnimation0, boolean z) {
        lazyLayoutItemAnimation0.j.setValue(Boolean.valueOf(z));
    }

    public static final void access$setPlacementAnimationInProgress(LazyLayoutItemAnimation lazyLayoutItemAnimation0, boolean z) {
        lazyLayoutItemAnimation0.h.setValue(Boolean.valueOf(z));
    }

    public static final void access$setPlacementDelta--gyyYBs(LazyLayoutItemAnimation lazyLayoutItemAnimation0, long v) {
        u u0 = u.box-impl(v);
        lazyLayoutItemAnimation0.q.setValue(u0);
    }

    public final void animateAppearance() {
        GraphicsLayer graphicsLayer0 = this.n;
        H h0 = this.d;
        if(!this.isAppearanceAnimationInProgress() && h0 != null && graphicsLayer0 != null) {
            this.i.setValue(Boolean.TRUE);
            boolean z = this.isDisappearanceAnimationInProgress();
            if(!z) {
                graphicsLayer0.setAlpha(0.0f);
            }
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateAppearance.2 lazyLayoutItemAnimation$animateAppearance$20 = new p(this, h0, graphicsLayer0, null) {
                final GraphicsLayer $layer;
                final boolean $shouldResetValue;
                final H $spec;
                int label;

                {
                    this.$shouldResetValue = z;
                    LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                    this.$spec = h0;
                    this.$layer = graphicsLayer0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateAppearance.2(this.$shouldResetValue, LazyLayoutItemAnimation.this, this.$spec, this.$layer, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateAppearance.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1;
                    try {
                        object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                goto label_3;
                            }
                            case 1: {
                                goto label_8;
                            }
                            case 2: {
                                goto label_13;
                            }
                        }
                    }
                    catch(Throwable throwable0) {
                        LazyLayoutItemAnimation.access$setAppearanceAnimationInProgress(LazyLayoutItemAnimation.this, false);
                        throw throwable0;
                    }
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                label_3:
                    r.throwOnFailure(object0);
                    try {
                        if(this.$shouldResetValue) {
                            this.label = 1;
                            if(LazyLayoutItemAnimation.this.p.snapTo(O7.a.boxFloat(0.0f), this) == object1) {
                                return object1;
                            label_8:
                                r.throwOnFailure(object0);
                            }
                        }
                        androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateAppearance.2.1 lazyLayoutItemAnimation$animateAppearance$2$10 = new l(LazyLayoutItemAnimation.this) {
                            final GraphicsLayer $layer;

                            {
                                this.$layer = graphicsLayer0;
                                LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Animatable)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(Animatable animatable0) {
                                float f = ((Number)animatable0.getValue()).floatValue();
                                this.$layer.setAlpha(f);
                                LazyLayoutItemAnimation.this.c.invoke();
                            }
                        };
                        this.label = 2;
                        if(Animatable.animateTo$default(LazyLayoutItemAnimation.this.p, O7.a.boxFloat(1.0f), this.$spec, null, lazyLayoutItemAnimation$animateAppearance$2$10, this, 4, null) == object1) {
                            return object1;
                        label_13:
                            r.throwOnFailure(object0);
                        }
                    }
                    catch(Throwable throwable0) {
                        LazyLayoutItemAnimation.access$setAppearanceAnimationInProgress(LazyLayoutItemAnimation.this, false);
                        throw throwable0;
                    }
                    LazyLayoutItemAnimation.access$setAppearanceAnimationInProgress(LazyLayoutItemAnimation.this, false);
                    return L.INSTANCE;
                }
            };
            kotlinx.coroutines.l.launch$default(this.a, null, null, lazyLayoutItemAnimation$animateAppearance$20, 3, null);
            return;
        }
        if(this.isDisappearanceAnimationInProgress()) {
            if(graphicsLayer0 != null) {
                graphicsLayer0.setAlpha(1.0f);
            }
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateAppearance.1 lazyLayoutItemAnimation$animateAppearance$10 = new p(null) {
                int label;

                {
                    LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateAppearance.1(LazyLayoutItemAnimation.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateAppearance.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return LazyLayoutItemAnimation.this.p.snapTo(O7.a.boxFloat(1.0f), this) == object1 ? object1 : L.INSTANCE;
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
            kotlinx.coroutines.l.launch$default(this.a, null, null, lazyLayoutItemAnimation$animateAppearance$10, 3, null);
        }
    }

    public final void animateDisappearance() {
        GraphicsLayer graphicsLayer0 = this.n;
        H h0 = this.f;
        if(graphicsLayer0 != null && !this.isDisappearanceAnimationInProgress() && h0 != null) {
            this.j.setValue(Boolean.TRUE);
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateDisappearance.1 lazyLayoutItemAnimation$animateDisappearance$10 = new p(h0, graphicsLayer0, null) {
                final GraphicsLayer $layer;
                final H $spec;
                int label;

                {
                    LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                    this.$spec = h0;
                    this.$layer = graphicsLayer0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateDisappearance.1(LazyLayoutItemAnimation.this, this.$spec, this.$layer, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateDisappearance.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            try {
                                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animateDisappearance.1.1 lazyLayoutItemAnimation$animateDisappearance$1$10 = new l(LazyLayoutItemAnimation.this) {
                                    final GraphicsLayer $layer;

                                    {
                                        this.$layer = graphicsLayer0;
                                        LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((Animatable)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(Animatable animatable0) {
                                        float f = ((Number)animatable0.getValue()).floatValue();
                                        this.$layer.setAlpha(f);
                                        LazyLayoutItemAnimation.this.c.invoke();
                                    }
                                };
                                this.label = 1;
                                if(Animatable.animateTo$default(LazyLayoutItemAnimation.this.p, O7.a.boxFloat(0.0f), this.$spec, null, lazyLayoutItemAnimation$animateDisappearance$1$10, this, 4, null) == object1) {
                                    return object1;
                                label_8:
                                    r.throwOnFailure(object0);
                                }
                                LazyLayoutItemAnimation.access$setDisappearanceAnimationFinished(LazyLayoutItemAnimation.this, true);
                                goto label_14;
                            }
                            catch(Throwable throwable0) {
                            }
                            break;
                        }
                        case 1: {
                            goto label_8;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    LazyLayoutItemAnimation.access$setDisappearanceAnimationInProgress(LazyLayoutItemAnimation.this, false);
                    throw throwable0;
                label_14:
                    LazyLayoutItemAnimation.access$setDisappearanceAnimationInProgress(LazyLayoutItemAnimation.this, false);
                    return L.INSTANCE;
                }
            };
            kotlinx.coroutines.l.launch$default(this.a, null, null, lazyLayoutItemAnimation$animateDisappearance$10, 3, null);
        }
    }

    public final void animatePlacementDelta-ar5cAso(long v, boolean z) {
        H h0 = this.e;
        if(h0 == null) {
            return;
        }
        long v1 = u.minus-qkQi6aY(this.getPlacementDelta-nOcc-ac(), v);
        u u0 = u.box-impl(v1);
        this.q.setValue(u0);
        this.h.setValue(Boolean.TRUE);
        this.g = z;
        androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animatePlacementDelta.1 lazyLayoutItemAnimation$animatePlacementDelta$10 = new p(h0, v1, null) {
            final H $spec;
            final long $totalDelta;
            Object L$0;
            int label;

            {
                LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                this.$spec = h0;
                this.$totalDelta = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animatePlacementDelta.1(LazyLayoutItemAnimation.this, this.$spec, this.$totalDelta, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animatePlacementDelta.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                H h1;
                H h0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            if(LazyLayoutItemAnimation.this.o.isRunning()) {
                                h0 = this.$spec instanceof l0 ? ((l0)this.$spec) : x.access$getInterruptionSpec$p();
                            }
                            else {
                                h0 = this.$spec;
                            }
                            h1 = h0;
                            if(!LazyLayoutItemAnimation.this.o.isRunning()) {
                                u u0 = u.box-impl(this.$totalDelta);
                                this.L$0 = h1;
                                this.label = 1;
                                if(LazyLayoutItemAnimation.this.o.snapTo(u0, this) == object1) {
                                    return object1;
                                }
                                goto label_17;
                            }
                            goto label_18;
                        }
                        catch(CancellationException unused_ex) {
                            break;
                        }
                    }
                    case 1: {
                        h1 = (H)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                        label_17:
                            LazyLayoutItemAnimation.this.c.invoke();
                        label_18:
                            long v = u.minus-qkQi6aY(((u)LazyLayoutItemAnimation.this.o.getValue()).unbox-impl(), this.$totalDelta);
                            u u1 = u.box-impl(v);
                            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.animatePlacementDelta.1.1 lazyLayoutItemAnimation$animatePlacementDelta$1$10 = new l(v) {
                                final long $animationTarget;

                                {
                                    LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                                    this.$animationTarget = v;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((Animatable)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(Animatable animatable0) {
                                    long v = u.minus-qkQi6aY(((u)animatable0.getValue()).unbox-impl(), this.$animationTarget);
                                    LazyLayoutItemAnimation.access$setPlacementDelta--gyyYBs(LazyLayoutItemAnimation.this, v);
                                    LazyLayoutItemAnimation.this.c.invoke();
                                }
                            };
                            this.L$0 = null;
                            this.label = 2;
                            if(Animatable.animateTo$default(LazyLayoutItemAnimation.this.o, u1, h1, null, lazyLayoutItemAnimation$animatePlacementDelta$1$10, this, 4, null) == object1) {
                                return object1;
                            label_25:
                                r.throwOnFailure(object0);
                            }
                            LazyLayoutItemAnimation.access$setPlacementAnimationInProgress(LazyLayoutItemAnimation.this, false);
                            LazyLayoutItemAnimation.this.g = false;
                        }
                        catch(CancellationException unused_ex) {
                        }
                        break;
                    }
                    case 2: {
                        goto label_25;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        };
        kotlinx.coroutines.l.launch$default(this.a, null, null, lazyLayoutItemAnimation$animatePlacementDelta$10, 3, null);
    }

    public final void cancelPlacementAnimation() {
        if(this.isPlacementAnimationInProgress()) {
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.cancelPlacementAnimation.1 lazyLayoutItemAnimation$cancelPlacementAnimation$10 = new p(null) {
                int label;

                {
                    LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.cancelPlacementAnimation.1(LazyLayoutItemAnimation.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.cancelPlacementAnimation.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            u u0 = u.box-impl(u.Companion.getZero-nOcc-ac());
                            this.label = 1;
                            if(LazyLayoutItemAnimation.this.o.snapTo(u0, this) == object1) {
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
                    long v = u.Companion.getZero-nOcc-ac();
                    LazyLayoutItemAnimation.access$setPlacementDelta--gyyYBs(LazyLayoutItemAnimation.this, v);
                    LazyLayoutItemAnimation.access$setPlacementAnimationInProgress(LazyLayoutItemAnimation.this, false);
                    return L.INSTANCE;
                }
            };
            kotlinx.coroutines.l.launch$default(this.a, null, null, lazyLayoutItemAnimation$cancelPlacementAnimation$10, 3, null);
        }
    }

    public final H getFadeInSpec() {
        return this.d;
    }

    public final H getFadeOutSpec() {
        return this.f;
    }

    public final long getFinalOffset-nOcc-ac() {
        return this.m;
    }

    public final GraphicsLayer getLayer() {
        return this.n;
    }

    public final long getLookaheadOffset-nOcc-ac() {
        return this.r;
    }

    public final long getPlacementDelta-nOcc-ac() {
        return ((u)this.q.getValue()).unbox-impl();
    }

    public final H getPlacementSpec() {
        return this.e;
    }

    public final long getRawOffset-nOcc-ac() {
        return this.l;
    }

    public final boolean isAppearanceAnimationInProgress() {
        return ((Boolean)this.i.getValue()).booleanValue();
    }

    public final boolean isDisappearanceAnimationFinished() {
        return ((Boolean)this.k.getValue()).booleanValue();
    }

    public final boolean isDisappearanceAnimationInProgress() {
        return ((Boolean)this.j.getValue()).booleanValue();
    }

    public final boolean isPlacementAnimationInProgress() {
        return ((Boolean)this.h.getValue()).booleanValue();
    }

    public final boolean isRunningMovingAwayAnimation() {
        return this.g;
    }

    public final void release() {
        if(this.isPlacementAnimationInProgress()) {
            this.h.setValue(Boolean.FALSE);
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.release.1 lazyLayoutItemAnimation$release$10 = new p(null) {
                int label;

                {
                    LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.release.1(LazyLayoutItemAnimation.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.release.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return LazyLayoutItemAnimation.this.o.stop(this) == object1 ? object1 : L.INSTANCE;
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
            kotlinx.coroutines.l.launch$default(this.a, null, null, lazyLayoutItemAnimation$release$10, 3, null);
        }
        if(this.isAppearanceAnimationInProgress()) {
            this.i.setValue(Boolean.FALSE);
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.release.2 lazyLayoutItemAnimation$release$20 = new p(null) {
                int label;

                {
                    LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.release.2(LazyLayoutItemAnimation.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.release.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return LazyLayoutItemAnimation.this.p.stop(this) == object1 ? object1 : L.INSTANCE;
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
            kotlinx.coroutines.l.launch$default(this.a, null, null, lazyLayoutItemAnimation$release$20, 3, null);
        }
        if(this.isDisappearanceAnimationInProgress()) {
            this.j.setValue(Boolean.FALSE);
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.release.3 lazyLayoutItemAnimation$release$30 = new p(null) {
                int label;

                {
                    LazyLayoutItemAnimation.this = lazyLayoutItemAnimation0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.release.3(LazyLayoutItemAnimation.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.release.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return LazyLayoutItemAnimation.this.p.stop(this) == object1 ? object1 : L.INSTANCE;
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
            kotlinx.coroutines.l.launch$default(this.a, null, null, lazyLayoutItemAnimation$release$30, 3, null);
        }
        this.g = false;
        u u0 = u.box-impl(u.Companion.getZero-nOcc-ac());
        this.q.setValue(u0);
        this.l = LazyLayoutItemAnimation.s;
        GraphicsLayer graphicsLayer0 = this.n;
        if(graphicsLayer0 != null) {
            u0 u00 = this.b;
            if(u00 != null) {
                u00.releaseGraphicsLayer(graphicsLayer0);
            }
        }
        this.n = null;
        this.d = null;
        this.f = null;
        this.e = null;
    }

    public final void setFadeInSpec(H h0) {
        this.d = h0;
    }

    public final void setFadeOutSpec(H h0) {
        this.f = h0;
    }

    public final void setFinalOffset--gyyYBs(long v) {
        this.m = v;
    }

    public final void setLookaheadOffset--gyyYBs(long v) {
        this.r = v;
    }

    public final void setPlacementSpec(H h0) {
        this.e = h0;
    }

    public final void setRawOffset--gyyYBs(long v) {
        this.l = v;
    }
}

