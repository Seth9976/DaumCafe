package net.daum.android.cafe.v5.presentation.screen.composable.common;

import B.k;
import U7.a;
import U7.l;
import U7.p;
import Vc.r0;
import androidx.compose.animation.A;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.F;
import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.f;
import androidx.compose.animation.x;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.t;
import androidx.compose.ui.window.u;
import com.google.common.base.z;
import g0.e;
import g0.m;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.V;
import ud.c;

public abstract class CafeTooltipPopupKt {
    public static final void CafeAnimatedTooltipPopup-4kj-_NE(boolean z, x x0, A a0, long v, TooltipAlignment tooltipAlignment0, a a1, p p0, o o0, int v1, int v2) {
        long v7;
        A a3;
        x x2;
        long v8;
        A a4;
        x x3;
        int v6;
        long v5;
        A a2;
        int v4;
        x x1;
        kotlin.jvm.internal.A.checkNotNullParameter(tooltipAlignment0, "alignment");
        kotlin.jvm.internal.A.checkNotNullParameter(a1, "onDismissRequest");
        kotlin.jvm.internal.A.checkNotNullParameter(p0, "content");
        o o1 = ((s)o0).startRestartGroup(0xA8B73A0);
        int v3 = (v1 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            if((v2 & 2) == 0) {
                x1 = x0;
                v4 = ((s)o1).changed(x1) ? 0x20 : 16;
            }
            else {
                x1 = x0;
                v4 = 16;
            }
            v3 |= v4;
        }
        else {
            x1 = x0;
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            a2 = a0;
        }
        else if((v1 & 0x180) == 0) {
            a2 = a0;
            v3 |= (((s)o1).changed(a2) ? 0x100 : 0x80);
        }
        else {
            a2 = a0;
        }
        if((v1 & 0xC00) == 0) {
            if((v2 & 8) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x800 : 0x400;
            }
            else {
                v5 = v;
                v6 = 0x400;
            }
            v3 |= v6;
        }
        else {
            v5 = v;
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(tooltipAlignment0.ordinal()) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(a1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 2) != 0) {
                    v3 &= 0xFFFFFF8F;
                    x1 = EnterExitTransitionKt.scaleIn-L8ZKh-E$default(f.tween(1000, 500, F.getEaseOutBounce()), 0.0f, 0L, 6, null);
                }
                if((v2 & 4) != 0) {
                    a2 = EnterExitTransitionKt.scaleOut-L8ZKh-E$default(f.tween$default(200, 0, null, 6, null), 0.0f, 0L, 6, null);
                }
                if((v2 & 8) != 0) {
                    v5 = m.Companion.getZero-RKDOV3M();
                    v3 &= 0xFFFFE3FF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 2) != 0) {
                    v3 &= 0xFFFFFF8F;
                }
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
            }
            x3 = x1;
            a4 = a2;
            v8 = v5;
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new b0(Boolean.FALSE);
                ((s)o1).updateRememberedValue(object0);
            }
            Boolean boolean0 = Boolean.valueOf(z);
            boolean z1 = ((s)o1).changedInstance(((b0)object0));
            Object object1 = ((s)o1).rememberedValue();
            if(((v3 & 14) == 4 | z1) != 0 || object1 == n0.getEmpty()) {
                object1 = new p(((b0)object0), z, null) {
                    final boolean $visible;
                    final b0 $visibleState;
                    int label;

                    {
                        this.$visibleState = b00;
                        this.$visible = z;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTooltipPopupKt.CafeAnimatedTooltipPopup.1.1(this.$visibleState, this.$visible, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTooltipPopupKt.CafeAnimatedTooltipPopup.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        this.$visibleState.setTargetState(O7.a.boxBoolean(this.$visible));
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(boolean0, ((p)object1), ((s)o1), v3 & 14);
            CafeTooltipPopupKt.CafeTooltipPopup-1k6DkX8(z || ((Boolean)((b0)object0).getCurrentState()).booleanValue(), v8, tooltipAlignment0, a1, b.rememberComposableLambda(0x4FC511C9, true, new v(2, ((b0)object0), x3, a4, p0), ((s)o1), 54), ((s)o1), v3 >> 6 & 0x1C00 | (v3 >> 6 & 0x70 | 0x6000 | v3 >> 6 & 0x380), 0);
            x2 = x3;
            a3 = a4;
            v7 = v8;
        }
        else {
            ((s)o1).skipToGroupEnd();
            x2 = x1;
            a3 = a2;
            v7 = v5;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.cafe.f(z, x2, a3, v7, tooltipAlignment0, a1, p0, v1, v2));
        }
    }

    public static final void CafeTooltipBubbleBox-FkIzlsw(w w0, ArrowAlignment arrowAlignment0, float f, long v, w1 w10, O0 o00, p p0, o o0, int v1, int v2) {
        long v6;
        w1 w11;
        float f1;
        w w1;
        O0 o01;
        ArrowAlignment arrowAlignment1;
        w1 w13;
        ArrowAlignment arrowAlignment2;
        w1 w12;
        float f2;
        w w2;
        O0 o02;
        int v5;
        long v4;
        int v3;
        kotlin.jvm.internal.A.checkNotNullParameter(p0, "content");
        o o1 = ((s)o0).startRestartGroup(0xE24E2097);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed((arrowAlignment0 == null ? -1 : arrowAlignment0.ordinal())) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            if((v2 & 8) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x800 : 0x400;
            }
            else {
                v4 = v;
                v5 = 0x400;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v1 & 0x6000) == 0) {
            v3 |= ((v2 & 16) != 0 || !((s)o1).changed(w10) ? 0x2000 : 0x4000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v3 |= (((s)o1).changed(o00) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v1 & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                arrowAlignment2 = (v2 & 2) == 0 ? arrowAlignment0 : ArrowAlignment.TopCenter;
                f2 = (v2 & 4) == 0 ? f : 6.0f;
                if((v2 & 8) != 0) {
                    v4 = c.INSTANCE.getColors(s0, 6).getTooltipBgBlue(s0, 0);
                    v3 &= 0xFFFFE3FF;
                }
                if((v2 & 16) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = k.RoundedCornerShape-0680j_4(8.0f);
                    v3 &= 0xFFFF1FFF;
                }
                o02 = (v2 & 0x20) == 0 ? o00 : PaddingKt.PaddingValues-YgX7TsA(10.0f, 5.0f);
            }
            else {
                s0.skipToGroupEnd();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                o02 = o00;
                w2 = w0;
                f2 = f;
                w12 = w10;
                arrowAlignment2 = arrowAlignment0;
            }
            s0.endDefaults();
            float f3 = ((e)s0.consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(f2);
            w w3 = BackgroundKt.background-bw27NRU(w2, v4, w12);
            boolean z = s0.changed(f3);
            int v7 = ((v3 & 0x1C00 ^ 0xC00) <= 0x800 || !s0.changed(v4)) && (v3 & 0xC00) != 0x800 ? 0 : 1;
            Object object0 = s0.rememberedValue();
            if(((v3 & 0x70) == 0x20 | z | v7) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new J0(v4, arrowAlignment2, f3);
                s0.updateRememberedValue(object0);
            }
            w w4 = PaddingKt.padding(i.drawBehind(w3, ((l)object0)), o02);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v8 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f4 = s0.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s0, w4);
            androidx.compose.ui.node.f f5 = androidx.compose.ui.node.g.Companion;
            a a0 = f5.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f5, s0, n00, s0, f4);
            if(s0.getInserting()) {
                w13 = w12;
                z.w(v8, s0, v8, p1);
            }
            else {
                w13 = w12;
                if(!kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v8)) {
                    z.w(v8, s0, v8, p1);
                }
            }
            Updater.set-impl(s0, w5, f5.getSetModifier());
            TextKt.ProvideTextStyle(ud.k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getBody4(), false, s0, 0, 1), p0, s0, v3 >> 15 & 0x70);
            s0.endNode();
            f1 = f2;
            o01 = o02;
            v6 = v4;
            w1 = w2;
            arrowAlignment1 = arrowAlignment2;
            w11 = w13;
        }
        else {
            ((s)o1).skipToGroupEnd();
            arrowAlignment1 = arrowAlignment0;
            o01 = o00;
            w1 = w0;
            f1 = f;
            w11 = w10;
            v6 = v4;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new K0(w1, arrowAlignment1, f1, v6, w11, o01, p0, v1, v2));
        }
    }

    public static final void CafeTooltipInfoBox(w w0, a a0, p p0, p p1, p p2, o o0, int v, int v1) {
        p p4;
        p p3;
        a a1;
        w w1;
        int v2;
        kotlin.jvm.internal.A.checkNotNullParameter(p2, "content");
        o o1 = ((s)o0).startRestartGroup(0x2F77D2B0);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            w1 = w0;
        }
        else if((v & 6) == 0) {
            w1 = w0;
            v2 = (((s)o1).changed(w1) ? 4 : 2) | v;
        }
        else {
            w1 = w0;
            v2 = v;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w1 : w.Companion;
            a a2 = (v1 & 2) == 0 ? a0 : null;
            p3 = (v1 & 4) == 0 ? p0 : null;
            p p5 = (v1 & 8) == 0 ? p1 : null;
            SurfaceKt.Surface-T9BRK9s(SizeKt.sizeIn-qDBjuR0$default(w2, 0.0f, 0.0f, 324.0f, 0.0f, 11, null), k.RoundedCornerShape-0680j_4(8.0f), c.INSTANCE.getColors(o1, 6).getBg1White(o1, 0), 0L, 0.0f, 10.0f, androidx.compose.foundation.s.BorderStroke-cXLIe8U(1.0f, c.INSTANCE.getColors(o1, 6).getLine2(o1, 0)), b.rememberComposableLambda(0xB6B5F175, true, new v(3, p2, p5, a2, p3), o1, 54), o1, 0xC30000, 24);
            w1 = w2;
            a1 = a2;
            p4 = p5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            a1 = a0;
            p3 = p0;
            p4 = p1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(w1, a1, p3, p4, p2, v, v1));
        }
    }

    public static final void CafeTooltipPopup-1k6DkX8(boolean z, long v, TooltipAlignment tooltipAlignment0, a a0, p p0, o o0, int v1, int v2) {
        long v4;
        long v5;
        kotlin.jvm.internal.A.checkNotNullParameter(tooltipAlignment0, "alignment");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "onDismissRequest");
        kotlin.jvm.internal.A.checkNotNullParameter(p0, "content");
        o o1 = ((s)o0).startRestartGroup(0x33FB6373);
        int v3 = (v1 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v3 |= ((v2 & 2) != 0 || !((s)o1).changed(v) ? 16 : 0x20);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(tooltipAlignment0.ordinal()) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v2 & 2) != 0) {
                    v3 &= 0xFFFFFF8F;
                }
                v5 = v;
            }
            else if((v2 & 2) == 0) {
                v5 = v;
            }
            else {
                v3 &= 0xFFFFFF8F;
                v5 = m.Companion.getZero-RKDOV3M();
            }
            ((s)o1).endDefaults();
            e e0 = (e)((s)o1).consume(CompositionLocalsKt.getLocalDensity());
            long v6 = g0.v.IntOffset(e0.roundToPx-0680j_4(m.getX-D9Ej5fM(v5)), e0.roundToPx-0680j_4(m.getY-D9Ej5fM(v5)));
            if(z) {
                ((s)o1).startReplaceGroup(0x335F89B2);
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new N0(tooltipAlignment0, v6, null);
                    ((s)o1).updateRememberedValue(object0);
                }
                AndroidPopup_androidKt.Popup(((t)object0), a0, new u(false, false, false, false, 13, null), p0, ((s)o1), v3 >> 6 & 0x70 | 390 | v3 >> 3 & 0x1C00, 0);
            }
            else {
                ((s)o1).startReplaceGroup(859202031);
            }
            ((s)o1).endReplaceGroup();
            v4 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.n0(z, v4, tooltipAlignment0, a0, p0, v1, v2));
        }
    }
}

