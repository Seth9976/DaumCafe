package net.daum.android.cafe.v5.presentation.screen.composable.common;

import B.k;
import Fa.J;
import Fa.u;
import U7.a;
import U7.p;
import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Z;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.extension.I;
import ud.c;

public abstract class CafeTabLayoutKt {
    public static final void CafeTab2DepthButton(w w0, String s, int v, int v1, boolean z, boolean z1, a a0, o o0, int v2, int v3) {
        w w1;
        long v7;
        long v5;
        int v4;
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0xE0E75C08);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v4 |= (((s)o1).changed(z1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v3 & 1) == 0 ? w0 : w.Companion;
            s s1 = (s)o1;
            Object object0 = s1.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            if(z) {
                s1.startReplaceGroup(-110476502);
                v5 = c.INSTANCE.getColors(s1, 6).getTab40BgActive(s1, 0);
            }
            else {
                s1.startReplaceGroup(-110475352);
                v5 = c.INSTANCE.getColors(s1, 6).getTransparent(s1, 0);
            }
            s1.endReplaceGroup();
            w w3 = PaddingKt.padding-3ABfNKs(I.noRippleButtonSelectable-Vn3bF5k(f.clip(BackgroundKt.background-bw27NRU(w2, v5, k.RoundedCornerShape-0680j_4(100.0f)), k.RoundedCornerShape-0680j_4(100.0f)), z, l.box-impl(l.Companion.getTab-o7Vup1c()), a0), 10.0f);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-D5KLDUw(2.0f, g.Companion.getCenterHorizontally()), g.Companion.getCenterVertically(), s1, 54);
            int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s1, 0);
            F f0 = s1.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s1, w3);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(s1.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a1);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f1, s1, n00, s1, f0);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v6)) {
                z.w(v6, s1, v6, p0);
            }
            Updater.set-impl(s1, w4, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            Z0 z00 = Z.getLocalContentColor();
            if(z) {
                s1.startReplaceGroup(0x79F028BB);
                v7 = c.INSTANCE.getColors(s1, 6).getTab40TextActive(s1, 0);
            }
            else {
                s1.startReplaceGroup(0x79F02D7D);
                v7 = c.INSTANCE.getColors(s1, 6).getTab40TextInactive(s1, 0);
            }
            s1.endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider(z00.provides(b0.box-impl(v7)), b.rememberComposableLambda(1202461228, true, new u(y00, s, z1, ((Context)object0), v, v1, 4), s1, 54), s1, a1.$stable | 0x30);
            s1.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(w1, s, v, v1, z, z1, a0, v2, v3));
        }
    }

    public static final void CafeTab2DepthLayout(w w0, List list0, int v, U7.l l0, o o0, int v1, int v2) {
        U7.l l2;
        int v5;
        w w1;
        U7.l l1;
        int v4;
        int v3;
        A.checkNotNullParameter(list0, "items");
        o o1 = ((s)o0).startRestartGroup(0x967290F3);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            v4 = v;
        }
        else if((v1 & 0x180) == 0) {
            v4 = v;
            v3 |= (((s)o1).changed(v4) ? 0x100 : 0x80);
        }
        else {
            v4 = v;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            l1 = l0;
        }
        else if((v1 & 0xC00) == 0) {
            l1 = l0;
            v3 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        else {
            l1 = l0;
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            if((v2 & 4) != 0) {
                v4 = 0;
            }
            if((v2 & 8) != 0) {
                l1 = null;
            }
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((v3 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                object0 = D1.mutableIntStateOf(v4);
                s0.updateRememberedValue(object0);
            }
            Integer integer0 = ((A0)object0).getIntValue();
            boolean z = s0.changed(((A0)object0));
            Object object1 = s0.rememberedValue();
            if(((v3 & 0x1C00) == 0x800 | z) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new p(l1, ((A0)object0), null) {
                    final U7.l $onSelectedTabChange;
                    final A0 $selectedIndex$delegate;
                    int label;

                    {
                        this.$onSelectedTabChange = l0;
                        this.$selectedIndex$delegate = a00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTabLayoutKt.CafeTab2DepthLayout.1.1(this.$onSelectedTabChange, this.$selectedIndex$delegate, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTabLayoutKt.CafeTab2DepthLayout.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        U7.l l0 = this.$onSelectedTabChange;
                        if(l0 != null) {
                            l0.invoke(O7.a.boxInt(CafeTabLayoutKt.access$CafeTab2DepthLayout$lambda$1(this.$selectedIndex$delegate)));
                        }
                        return L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(integer0, ((p)object1), s0, 0);
            w w3 = SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null);
            c c0 = c.INSTANCE;
            w w4 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU(w3, c0.getColors(s0, 6).getTab40BgInactive(s0, 0), k.RoundedCornerShape-0680j_4(100.0f)), 2.0f);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), s0, 0);
            int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p0);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            TextKt.ProvideTextStyle(c0.getTypography(s0, 6).getBody4(), b.rememberComposableLambda(0x7E139108, true, new A9.c(list0, 8, Y0.INSTANCE, ((A0)object0)), s0, 54), s0, 0x30);
            s0.endNode();
            w1 = w2;
            l2 = l1;
            v5 = v4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v5 = v4;
            l2 = l1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new J(w1, list0, v5, l2, v1, v2, 2));
        }
    }

    public static final int access$CafeTab2DepthLayout$lambda$1(A0 a00) {
        return a00.getIntValue();
    }
}

