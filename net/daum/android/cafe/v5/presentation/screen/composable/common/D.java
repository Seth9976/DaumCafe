package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.l;
import U7.q;
import Wc.j;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.a1;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;
import androidx.compose.animation.x;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import g0.e;
import g0.u;
import kotlin.jvm.internal.A;

public abstract class d {
    public static final float a;
    public static final l0 b;
    public static final l0 c;

    static {
        d.a = 20.0f;
        d.b = f.spring(0.5f, 1500.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)));
        d.c = f.spring(0.75f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)));
    }

    public static final void CafeAnimationSlideInOutVertically(w w0, boolean z, q q0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0x66073F55);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = D1.mutableIntStateOf(0);
                ((s)o1).updateRememberedValue(object0);
            }
            e e0 = (e)((s)o1).consume(CompositionLocalsKt.getLocalDensity());
            w w3 = PaddingKt.padding-qDBjuR0$default(w2, 18.0f, 0.0f, 18.0f, d.a, 2, null);
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new b(((A0)object0), 0);
                ((s)o1).updateRememberedValue(object1);
            }
            w w4 = B0.onGloballyPositioned(w3, ((l)object1));
            Object object2 = ((s)o1).rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new net.daum.android.cafe.activity.write.article.o(29);
                ((s)o1).updateRememberedValue(object2);
            }
            x x0 = EnterExitTransitionKt.slideInVertically(d.b, ((l)object2));
            boolean z1 = ((s)o1).changed(e0);
            Object object3 = ((s)o1).rememberedValue();
            if(z1 || object3 == n0.getEmpty()) {
                object3 = new c(0, e0, ((A0)object0));
                ((s)o1).updateRememberedValue(object3);
            }
            AnimatedVisibilityKt.AnimatedVisibility(z, w4, x0, EnterExitTransitionKt.slideOutVertically(d.c, ((l)object3)), null, q0, ((s)o1), v2 >> 3 & 14 | 0x180 | v2 << 9 & 0x70000, 16);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(w1, z, q0, v, v1, 1));
        }
    }
}

