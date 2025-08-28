package androidx.compose.material.ripple;

import B.e;
import O.i;
import O.j;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import i0.b;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.A;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C;
import kotlinx.coroutines.W;

public final class RippleAnimation {
    public static final int $stable = 8;
    public i a;
    public final float b;
    public final boolean c;
    public Float d;
    public i e;
    public final Animatable f;
    public final Animatable g;
    public final Animatable h;
    public final A i;
    public final D0 j;
    public final D0 k;

    public RippleAnimation(i i0, float f, boolean z, s s0) {
        super();
        this.a = i0;
        this.b = f;
        this.c = z;
        this.f = a.Animatable$default(0.0f, 0.0f, 2, null);
        this.g = a.Animatable$default(0.0f, 0.0f, 2, null);
        this.h = a.Animatable$default(0.0f, 0.0f, 2, null);
        this.i = C.CompletableDeferred(null);
        this.j = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.k = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public static final Object access$fadeIn(RippleAnimation rippleAnimation0, d d0) {
        rippleAnimation0.getClass();
        Object object0 = W.coroutineScope(new RippleAnimation.fadeIn.2(rippleAnimation0, null), d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final Object access$fadeOut(RippleAnimation rippleAnimation0, d d0) {
        rippleAnimation0.getClass();
        Object object0 = W.coroutineScope(new RippleAnimation.fadeOut.2(rippleAnimation0, null), d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final Animatable access$getAnimatedAlpha$p(RippleAnimation rippleAnimation0) {
        return rippleAnimation0.f;
    }

    public static final Animatable access$getAnimatedCenterPercent$p(RippleAnimation rippleAnimation0) {
        return rippleAnimation0.h;
    }

    public static final Animatable access$getAnimatedRadiusPercent$p(RippleAnimation rippleAnimation0) {
        return rippleAnimation0.g;
    }

    public final Object animate(d d0) {
        RippleAnimation rippleAnimation0;
        androidx.compose.material.ripple.RippleAnimation.animate.1 rippleAnimation$animate$10;
        if(d0 instanceof androidx.compose.material.ripple.RippleAnimation.animate.1) {
            rippleAnimation$animate$10 = (androidx.compose.material.ripple.RippleAnimation.animate.1)d0;
            int v = rippleAnimation$animate$10.label;
            if((v & 0x80000000) == 0) {
                rippleAnimation$animate$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        RippleAnimation.this = rippleAnimation0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return RippleAnimation.this.animate(this);
                    }
                };
            }
            else {
                rippleAnimation$animate$10.label = v ^ 0x80000000;
            }
        }
        else {
            rippleAnimation$animate$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    RippleAnimation.this = rippleAnimation0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return RippleAnimation.this.animate(this);
                }
            };
        }
        Object object0 = rippleAnimation$animate$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(rippleAnimation$animate$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                rippleAnimation$animate$10.L$0 = this;
                rippleAnimation$animate$10.label = 1;
                Object object2 = W.coroutineScope(new RippleAnimation.fadeIn.2(this, null), rippleAnimation$animate$10);
                if(object2 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    object2 = L.INSTANCE;
                }
                if(object2 == object1) {
                    return object1;
                }
                rippleAnimation0 = this;
                goto label_27;
            }
            case 1: {
                rippleAnimation0 = (RippleAnimation)rippleAnimation$animate$10.L$0;
                r.throwOnFailure(object0);
            label_27:
                rippleAnimation0.j.setValue(Boolean.TRUE);
                rippleAnimation$animate$10.L$0 = rippleAnimation0;
                rippleAnimation$animate$10.label = 2;
                if(((B)rippleAnimation0.i).await(rippleAnimation$animate$10) == object1) {
                    return object1;
                }
                break;
            }
            case 2: {
                rippleAnimation0 = (RippleAnimation)rippleAnimation$animate$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 3: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        rippleAnimation$animate$10.L$0 = null;
        rippleAnimation$animate$10.label = 3;
        rippleAnimation0.getClass();
        Object object3 = W.coroutineScope(new RippleAnimation.fadeOut.2(rippleAnimation0, null), rippleAnimation$animate$10);
        if(object3 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            object3 = L.INSTANCE;
        }
        return object3 == object1 ? object1 : L.INSTANCE;
    }

    public final void draw-4WTKRHQ(DrawScope drawScope0, long v) {
        if(this.d == null) {
            this.d = f.getRippleStartRadius-uvyYCjk(drawScope0.getSize-NH-jbRc());
        }
        if(this.a == null) {
            this.a = i.box-impl(drawScope0.getCenter-F1C5BW0());
        }
        if(this.e == null) {
            this.e = i.box-impl(j.Offset(O.r.getWidth-impl(drawScope0.getSize-NH-jbRc()) / 2.0f, O.r.getHeight-impl(drawScope0.getSize-NH-jbRc()) / 2.0f));
        }
        float f = !((Boolean)this.k.getValue()).booleanValue() || ((Boolean)this.j.getValue()).booleanValue() ? ((Number)this.f.getValue()).floatValue() : 1.0f;
        Float float0 = this.d;
        kotlin.jvm.internal.A.checkNotNull(float0);
        float f1 = ((Number)this.g.getValue()).floatValue();
        float f2 = b.lerp(((float)float0), this.b, f1);
        i i0 = this.a;
        kotlin.jvm.internal.A.checkNotNull(i0);
        i i1 = this.e;
        kotlin.jvm.internal.A.checkNotNull(i1);
        float f3 = b.lerp(i.getX-impl(i0.unbox-impl()), i.getX-impl(i1.unbox-impl()), ((Number)this.h.getValue()).floatValue());
        i i2 = this.a;
        kotlin.jvm.internal.A.checkNotNull(i2);
        i i3 = this.e;
        kotlin.jvm.internal.A.checkNotNull(i3);
        long v1 = j.Offset(f3, b.lerp(i.getY-impl(i2.unbox-impl()), i.getY-impl(i3.unbox-impl()), ((Number)this.h.getValue()).floatValue()));
        long v2 = b0.copy-wmQWz5c$default(v, b0.getAlpha-impl(v) * f, 0.0f, 0.0f, 0.0f, 14, null);
        if(this.c) {
            float f4 = O.r.getWidth-impl(drawScope0.getSize-NH-jbRc());
            float f5 = O.r.getHeight-impl(drawScope0.getSize-NH-jbRc());
            int v3 = Z.Companion.getIntersect-rtfAjoo();
            androidx.compose.ui.graphics.drawscope.b b0 = (androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext();
            long v4 = b0.getSize-NH-jbRc();
            b0.getCanvas().save();
            try {
                ((androidx.compose.ui.graphics.drawscope.d)b0.getTransform()).clipRect-N_I0leg(0.0f, 0.0f, f4, f5, v3);
                DrawScope.drawCircle-VaOC9Bg$default(drawScope0, v2, f2, v1, 0.0f, null, null, 0, 120, null);
            }
            catch(Throwable throwable0) {
                e.A(b0, v4);
                throw throwable0;
            }
            e.A(b0, v4);
            return;
        }
        DrawScope.drawCircle-VaOC9Bg$default(drawScope0, v2, f2, v1, 0.0f, null, null, 0, 120, null);
    }

    public final void finish() {
        this.k.setValue(Boolean.TRUE);
        ((B)this.i).complete(L.INSTANCE);
    }
}

