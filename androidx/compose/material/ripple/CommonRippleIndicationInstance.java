package androidx.compose.material.ripple;

import O.i;
import U7.p;
import androidx.compose.foundation.interaction.r;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.p1;
import androidx.compose.runtime.snapshots.B;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;
import java.util.Map.Entry;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class CommonRippleIndicationInstance extends RippleIndicationInstance implements p1 {
    public final boolean d;
    public final float e;
    public final a2 f;
    public final a2 g;
    public final B h;
    public float i;

    public CommonRippleIndicationInstance(boolean z, float f, a2 a20, a2 a21, s s0) {
        super(z, a21);
        this.d = z;
        this.e = f;
        this.f = a20;
        this.g = a21;
        this.h = N1.mutableStateMapOf();
        this.i = NaNf;
    }

    @Override  // androidx.compose.material.ripple.RippleIndicationInstance
    public void addRipple(r r0, V v0) {
        B b0 = this.h;
        for(Object object0: b0.entrySet()) {
            ((RippleAnimation)((Map.Entry)object0).getValue()).finish();
        }
        RippleAnimation rippleAnimation0 = new RippleAnimation((this.d ? i.box-impl(r0.getPressPosition-F1C5BW0()) : null), this.i, this.d, null);
        b0.put(r0, rippleAnimation0);
        l.launch$default(v0, null, null, new p(this, r0, null) {
            final r $interaction;
            final RippleAnimation $rippleAnimation;
            int label;

            {
                this.$rippleAnimation = rippleAnimation0;
                CommonRippleIndicationInstance.this = commonRippleIndicationInstance0;
                this.$interaction = r0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material.ripple.CommonRippleIndicationInstance.addRipple.2(this.$rippleAnimation, CommonRippleIndicationInstance.this, this.$interaction, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material.ripple.CommonRippleIndicationInstance.addRipple.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        try {
                            this.label = 1;
                            if(this.$rippleAnimation.animate(this) == object1) {
                                return object1;
                            label_7:
                                kotlin.r.throwOnFailure(object0);
                            }
                            break;
                        }
                        catch(Throwable throwable0) {
                            CommonRippleIndicationInstance.this.h.remove(this.$interaction);
                            throw throwable0;
                        }
                    }
                    case 1: {
                        goto label_7;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                CommonRippleIndicationInstance.this.h.remove(this.$interaction);
                return L.INSTANCE;
            }
        }, 3, null);
    }

    @Override  // androidx.compose.material.ripple.RippleIndicationInstance
    public void drawIndication(f f0) {
        float f2;
        float f1 = this.e;
        if(Float.isNaN(f1)) {
            long v = ((Y)f0).getSize-NH-jbRc();
            f2 = androidx.compose.material.ripple.f.getRippleEndRadius-cSwnlzA(f0, this.d, v);
        }
        else {
            f2 = ((Y)f0).toPx-0680j_4(f1);
        }
        this.i = f2;
        long v1 = ((b0)this.f.getValue()).unbox-impl();
        ((Y)f0).drawContent();
        this.drawStateLayer-H2RKhps(((Y)f0), f1, v1);
        for(Object object0: this.h.entrySet()) {
            RippleAnimation rippleAnimation0 = (RippleAnimation)((Map.Entry)object0).getValue();
            float f3 = ((e)this.g.getValue()).getPressedAlpha();
            if(f3 != 0.0f) {
                rippleAnimation0.draw-4WTKRHQ(((Y)f0), b0.copy-wmQWz5c$default(v1, f3, 0.0f, 0.0f, 0.0f, 14, null));
            }
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        this.h.clear();
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        this.h.clear();
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
    }

    @Override  // androidx.compose.material.ripple.RippleIndicationInstance
    public void removeRipple(r r0) {
        RippleAnimation rippleAnimation0 = (RippleAnimation)this.h.get(r0);
        if(rippleAnimation0 != null) {
            rippleAnimation0.finish();
        }
    }
}

