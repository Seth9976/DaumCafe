package androidx.compose.animation;

import U7.q;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.N;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;
import androidx.compose.animation.core.u0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.colorspace.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class TransitionKt {
    public static final a2 animateColor(Transition transition0, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            q0 = androidx.compose.animation.TransitionKt.animateColor.1.INSTANCE;
        }
        if((v1 & 2) != 0) {
            s = "ColorAnimation";
        }
        i i0 = b0.getColorSpace-impl(((b0)q1.invoke(transition0.getTargetState(), o0, ((int)(v >> 6 & 0x70)))).unbox-impl());
        boolean z = ((s)o0).changed(i0);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = (F0)n.getVectorConverter(b0.Companion).invoke(i0);
            ((s)o0).updateRememberedValue(object0);
        }
        int v2 = v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000;
        int v3 = v2 >> 9 & 0x70;
        return androidx.compose.animation.core.TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), ((s)o0), v3), q1.invoke(transition0.getTargetState(), ((s)o0), v3), ((H)q0.invoke(transition0.getSegment(), ((s)o0), ((int)(v2 >> 3 & 0x70)))), ((F0)object0), s, ((s)o0), v2 & 14 | v2 << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.TransitionKt.animateColor.1 extends Lambda implements q {
            public static final androidx.compose.animation.TransitionKt.animateColor.1 INSTANCE;

            static {
                androidx.compose.animation.TransitionKt.animateColor.1.INSTANCE = new androidx.compose.animation.TransitionKt.animateColor.1();
            }

            public androidx.compose.animation.TransitionKt.animateColor.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(-1457805428);
                l0 l00 = f.spring$default(0.0f, 0.0f, null, 7, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a2 animateColor-DTcfvLk(InfiniteTransition infiniteTransition0, long v, long v1, N n0, String s, o o0, int v2, int v3) {
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            i i0 = b0.getColorSpace-impl(v1);
            object0 = (F0)n.getVectorConverter(b0.Companion).invoke(i0);
            ((s)o0).updateRememberedValue(object0);
        }
        return InfiniteTransitionKt.animateValue(infiniteTransition0, b0.box-impl(v), b0.box-impl(v1), ((F0)object0), n0, ((v3 & 8) == 0 ? s : "ColorAnimation"), ((s)o0), InfiniteTransition.$stable | v2 & 14 | v2 & 0x70 | v2 & 0x380 | N.$stable << 12 | 0xE000 & v2 << 3 | v2 << 3 & 0x70000, 0);
    }

    @kotlin.f
    public static final a2 animateColor-RIQooxk(InfiniteTransition infiniteTransition0, long v, long v1, N n0, o o0, int v2) {
        return TransitionKt.animateColor-DTcfvLk(infiniteTransition0, v, v1, n0, "ColorAnimation", o0, InfiniteTransition.$stable | 0x6000 | v2 & 14 | v2 & 0x70 | v2 & 0x380 | N.$stable << 9 | v2 & 0x1C00, 0);
    }
}

