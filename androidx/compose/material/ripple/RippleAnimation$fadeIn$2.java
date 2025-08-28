package androidx.compose.material.ripple;

import O7.d;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.f;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

@d(c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2", f = "RippleAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlinx/coroutines/N0;", "<anonymous>", "(Lkotlinx/coroutines/V;)Lkotlinx/coroutines/N0;"}, k = 3, mv = {1, 8, 0})
final class RippleAnimation.fadeIn.2 extends SuspendLambda implements p {
    private Object L$0;
    int label;

    public RippleAnimation.fadeIn.2(RippleAnimation rippleAnimation0, kotlin.coroutines.d d0) {
        RippleAnimation.this = rippleAnimation0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new RippleAnimation.fadeIn.2(RippleAnimation.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((RippleAnimation.fadeIn.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        V v0 = (V)this.L$0;
        l.launch$default(v0, null, null, new p(null) {
            int label;

            {
                RippleAnimation.this = rippleAnimation0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.material.ripple.RippleAnimation.fadeIn.2.1(RippleAnimation.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.compose.material.ripple.RippleAnimation.fadeIn.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        E0 e00 = f.tween$default(75, 0, G.getLinearEasing(), 2, null);
                        this.label = 1;
                        return Animatable.animateTo$default(RippleAnimation.access$getAnimatedAlpha$p(RippleAnimation.this), O7.a.boxFloat(1.0f), e00, null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
        l.launch$default(v0, null, null, new p(null) {
            int label;

            {
                RippleAnimation.this = rippleAnimation0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.material.ripple.RippleAnimation.fadeIn.2.2(RippleAnimation.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.compose.material.ripple.RippleAnimation.fadeIn.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        E0 e00 = f.tween$default(0xE1, 0, G.getFastOutSlowInEasing(), 2, null);
                        this.label = 1;
                        return Animatable.animateTo$default(RippleAnimation.access$getAnimatedRadiusPercent$p(RippleAnimation.this), O7.a.boxFloat(1.0f), e00, null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
        return l.launch$default(v0, null, null, new p(null) {
            int label;

            {
                RippleAnimation.this = rippleAnimation0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.material.ripple.RippleAnimation.fadeIn.2.3(RippleAnimation.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.compose.material.ripple.RippleAnimation.fadeIn.2.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        E0 e00 = f.tween$default(0xE1, 0, G.getLinearEasing(), 2, null);
                        this.label = 1;
                        return Animatable.animateTo$default(RippleAnimation.access$getAnimatedCenterPercent$p(RippleAnimation.this), O7.a.boxFloat(1.0f), e00, null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
    }
}

