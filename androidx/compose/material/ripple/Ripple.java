package androidx.compose.material.ripple;

import androidx.compose.animation.j0;
import androidx.compose.foundation.U;
import androidx.compose.foundation.V;
import androidx.compose.foundation.interaction.m;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import g0.j;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.flow.h;

public abstract class Ripple implements U {
    public static final int $stable;
    public final boolean a;
    public final float b;
    public final a2 c;

    public Ripple(boolean z, float f, a2 a20, s s0) {
        super();
        this.a = z;
        this.b = f;
        this.c = a20;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Ripple)) {
            return false;
        }
        if(this.a != ((Ripple)object0).a) {
            return false;
        }
        return j.equals-impl0(this.b, ((Ripple)object0).b) ? A.areEqual(this.c, ((Ripple)object0).c) : false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.b(this.b, Boolean.hashCode(this.a) * 0x1F, 0x1F);
    }

    @Override  // androidx.compose.foundation.U
    @f
    public final V rememberUpdatedInstance(m m0, o o0, int v) {
        long v1;
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x3AEF0613);
        androidx.compose.material.ripple.o o1 = (androidx.compose.material.ripple.o)((androidx.compose.runtime.s)o0).consume(p.getLocalRippleTheme());
        a2 a20 = this.c;
        boolean z = false;
        if(Long.compare(((b0)a20.getValue()).unbox-impl(), 16L) == 0) {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(-303521246);
            v1 = o1.defaultColor-WaAFU9c(((androidx.compose.runtime.s)o0), 0);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
        }
        else {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(-303571590);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            v1 = ((b0)a20.getValue()).unbox-impl();
        }
        a2 a21 = N1.rememberUpdatedState(b0.box-impl(v1), ((androidx.compose.runtime.s)o0), 0);
        a2 a22 = N1.rememberUpdatedState(o1.rippleAlpha(((androidx.compose.runtime.s)o0), 0), ((androidx.compose.runtime.s)o0), 0);
        V v2 = this.rememberUpdatedRippleInstance-942rkJo(m0, this.a, this.b, a21, a22, ((androidx.compose.runtime.s)o0), v & 14 | v << 12 & 0x70000);
        if((v & 14 ^ 6) > 4 && ((androidx.compose.runtime.s)o0).changed(m0) || (v & 6) == 4) {
            z = true;
        }
        boolean z1 = ((androidx.compose.runtime.s)o0).changedInstance(v2);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((z1 | z) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new U7.p(((RippleIndicationInstance)v2), null) {
                final RippleIndicationInstance $instance;
                final m $interactionSource;
                private Object L$0;
                int label;

                {
                    this.$interactionSource = m0;
                    this.$instance = rippleIndicationInstance0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.material.ripple.Ripple.rememberUpdatedInstance.1.1(this.$interactionSource, this.$instance, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
                }

                public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                    return ((androidx.compose.material.ripple.Ripple.rememberUpdatedInstance.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            kotlinx.coroutines.V v0 = (kotlinx.coroutines.V)this.L$0;
                            h h0 = this.$interactionSource.getInteractions();
                            androidx.compose.material.ripple.d d0 = new androidx.compose.material.ripple.d(this.$instance, v0);
                            this.label = 1;
                            return h0.collect(d0, this) == object1 ? object1 : L.INSTANCE;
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
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        EffectsKt.LaunchedEffect(v2, m0, ((U7.p)object0), ((androidx.compose.runtime.s)o0), v << 3 & 0x70);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return v2;
    }

    public abstract RippleIndicationInstance rememberUpdatedRippleInstance-942rkJo(m arg1, boolean arg2, float arg3, a2 arg4, a2 arg5, o arg6, int arg7);
}

