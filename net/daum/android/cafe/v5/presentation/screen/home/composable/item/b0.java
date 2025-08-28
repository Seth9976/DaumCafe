package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import B.j;
import B.k;
import Fa.F;
import Fa.U;
import Fa.f;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import U7.r;
import Vc.O;
import Vc.W;
import Vc.l0;
import Vc.r0;
import Vc.u0;
import android.content.res.Configuration;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Y0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTooltipPopupKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.e;
import ud.c;

public abstract class b0 {
    public static final float a;
    public static final j b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;

    static {
        b0.a = 16.0f;
        b0.b = k.RoundedCornerShape-0680j_4(22.0f);
        b0.c = 44.0f;
        b0.d = 69.0f;
        b0.e = 108.0f;
        b0.f = 7.0f;
        b0.g = 232.0f;
        b0.h = 108.0f;
        b0.i = 18.0f;
    }

    public static final void HomeHomeQuickIconsPlaceholderListItem(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x8BE78740);
        if(v != 0 || !((s)o1).getSkipping()) {
            b0.m(1, g.INSTANCE.getLambda$256889338$app_prodRelease(), o1, 54);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new f(v, 13));
        }
    }

    public static final void HomeQuickIconsListItem(HomeQuickIconsItem homeQuickIconsItem0, l l0, l l1, a a0, l l2, l l3, o o0, int v) {
        A.checkNotNullParameter(homeQuickIconsItem0, "item");
        A.checkNotNullParameter(l0, "onTabChanged");
        A.checkNotNullParameter(l1, "onItemClick");
        A.checkNotNullParameter(a0, "onTooltipClick");
        A.checkNotNullParameter(l2, "onExploreClick");
        A.checkNotNullParameter(l3, "onEditOrderClick");
        o o1 = ((s)o0).startRestartGroup(0x2885647F);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(homeQuickIconsItem0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(l2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(l3) ? 0x20000 : 0x10000);
        }
        if((74899 & v1) != 74898 || !((s)o1).getSkipping()) {
            b0.m(homeQuickIconsItem0.getMapItems().size(), b.rememberComposableLambda(0xE0B15A05, true, new Z(homeQuickIconsItem0, l0, l1, a0, l2, l3), o1, 54), o1, 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.home.k(homeQuickIconsItem0, l0, l1, a0, l2, l3, v));
        }
    }

    public static final void a(w w0, String s, int v, a a0, o o0, int v1) {
        w w1;
        o o1 = ((s)o0).startRestartGroup(0x4D0786A6);
        int v2 = (v1 & 0x30) == 0 ? v1 | 6 | (((s)o1).changed(s) ? 0x20 : 16) : v1 | 6;
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            Object object0 = ((s)o1).rememberedValue();
            if((v2 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                object0 = new F(a0, 17);
                ((s)o1).updateRememberedValue(object0);
            }
            w w2 = I.buttonClickable-Vn3bF5k$default(t0, null, null, ((a)object0), 3, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(4.0f), androidx.compose.ui.g.Companion.getCenterVertically(), ((s)o1), 54);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w3, f1.getSetModifier());
            k0 k00 = ud.k.nonScaledSp(c.INSTANCE.getTypography(((s)o1), 6).getBody5(), false, ((s)o1), 0, 1);
            TextKt.Text--4IGK_g(s, null, c.INSTANCE.getColors(((s)o1), 6).getType3(((s)o1), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), v2 >> 3 & 14, 0, 0xFFFA);
            w w4 = SizeKt.size-3ABfNKs(t0, 18.0f);
            ImageKt.Image(Z.g.painterResource(v, ((s)o1), v2 >> 6 & 14), "", w4, null, null, 0.0f, null, ((s)o1), 0x1B0, 120);
            ((s)o1).endNode();
            w1 = t0;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(w1, s, v, a0, v1));
        }
    }

    public static final void access$HomeQuickIconGridItem(QuickIcon homeQuickIconsItem$QuickIcon0, l l0, o o0, int v) {
        b0.c(homeQuickIconsItem$QuickIcon0, l0, o0, v);
    }

    public static final void access$HomeQuickIconGridItemLayout(w w0, q q0, q q1, o o0, int v, int v1) {
        b0.d(w0, q0, q1, o0, v, v1);
    }

    public static final void access$HomeQuickIconVerticalGrid(w w0, int v, l l0, o o0, int v1, int v2) {
        b0.k(w0, v, l0, o0, v1, v2);
    }

    public static final float access$getDefaultVerticalSpace$p() {
        return b0.a;
    }

    public static final float access$getTabItemHeight$p() {
        return b0.c;
    }

    public static final j access$getTabShape$p() {
        return b0.b;
    }

    public static final float access$tabPageHeight(int v, int v1) {
        return v <= v1 ? b0.h + b0.a + b0.i : b0.g + b0.a + b0.i;
    }

    public static final void b(w w0, l l0, List list0, o o0, int v, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xD99E4B12);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(list0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changedInstance(list0);
            Object object0 = ((s)o1).rememberedValue();
            if((z | (v2 & 0x1C00) == 0x800) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new O(list0, l0, 1);
                ((s)o1).updateRememberedValue(object0);
            }
            b0.k(w0, v, ((l)object0), ((s)o1), v2 & 0x7E, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new bd.j(w0, v, list0, l0, v1));
        }
    }

    public static final void c(QuickIcon homeQuickIconsItem$QuickIcon0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x74169660);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(homeQuickIconsItem$QuickIcon0) : ((s)o1).changedInstance(homeQuickIconsItem$QuickIcon0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                ((s)o1).updateRememberedValue(object0);
            }
            t t0 = w.Companion;
            int v2 = (v1 & 14) != 4 && ((v1 & 8) == 0 || !((s)o1).changedInstance(homeQuickIconsItem$QuickIcon0)) ? 0 : 1;
            Object object1 = ((s)o1).rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | v2) != 0 || object1 == n0.getEmpty()) {
                object1 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(11, l0, homeQuickIconsItem$QuickIcon0);
                ((s)o1).updateRememberedValue(object1);
            }
            b0.d(I.noRippleClickable-XHw0xAI$default(t0, ((androidx.compose.foundation.interaction.o)object0), null, null, ((a)object1), 6, null), b.rememberComposableLambda(0xC4DD6FA7, true, new W(5, ((androidx.compose.foundation.interaction.o)object0), homeQuickIconsItem$QuickIcon0), ((s)o1), 54), b.rememberComposableLambda(562796205, true, new u0(homeQuickIconsItem$QuickIcon0, 12), ((s)o1), 54), ((s)o1), 0x1B0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(homeQuickIconsItem$QuickIcon0, l0, v, 11));
        }
    }

    public static final void d(w w0, q q0, q q1, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(717824710);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q1) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            t t0 = w.Companion;
            w w3 = SizeKt.size-VpY3zN4(t0, b0.d, b0.e).then(w2);
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(8.0f), d0.getCenterHorizontally(), o1, 54);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            H h0 = H.INSTANCE;
            w w5 = SizeKt.size-3ABfNKs(t0, 60.0f);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            q0.invoke(BoxScopeInstance.INSTANCE, s0, ((int)((v2 << 6 & 0x1C00 | 6) >> 6 & 0x70 | 6)));
            s0.endNode();
            q1.invoke(h0, s0, ((int)(v2 >> 3 & 0x70 | 6)));
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.l(w1, q0, q1, v, v1, 1));
        }
    }

    public static final void e(HomeQuickIconType homeQuickIconType0, List list0, int v, l l0, a a0, l l1, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x95573B6E);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(homeQuickIconType0.ordinal()) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changedInstance(list0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new e(list0, 5);
                ((s)o1).updateRememberedValue(object0);
            }
            PagerState pagerState0 = PagerStateKt.rememberPagerState(0, 0.0f, ((a)object0), ((s)o1), 0, 3);
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(b0.a), androidx.compose.ui.g.Companion.getStart(), ((s)o1), 6);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            CafeHorizontalPagerKt.CafeHorizontalPager-6qCrX9Q(G.weight$default(H.INSTANCE, t0, 1.0f, false, 2, null), list0, pagerState0, PaddingKt.PaddingValues-YgX7TsA$default(Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM(), 0.0f, 2, null), null, 18.0f, 0, null, false, null, b.rememberComposableLambda(-2004494858, true, new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable.c(v, l0), ((s)o1), 54), ((s)o1), v2 & 0x70 | 0x30C00, 6, 0x3D0);
            b0.f(homeQuickIconType0, pagerState0, list0.size(), a0, l1, ((s)o1), v2 & 14 | v2 >> 3 & 0x1C00 | v2 >> 3 & 0xE000);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(homeQuickIconType0, list0, v, l0, a0, l1, v1));
        }
    }

    public static final void f(HomeQuickIconType homeQuickIconType0, PagerState pagerState0, int v, a a0, l l0, o o0, int v1) {
        androidx.compose.ui.node.f f2;
        s s0;
        BoxScopeInstance boxScopeInstance1;
        t t1;
        int v7;
        int v6;
        o o1 = ((s)o0).startRestartGroup(0xEBD7ADFB);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(homeQuickIconType0.ordinal()) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(pagerState0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), b0.i), Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM(), 0.0f, 2, null);
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            if(v > 1) {
                ((s)o1).startReplaceGroup(1006840523);
                long v4 = c.INSTANCE.getColors(((s)o1), 6).getIc1(((s)o1), 0);
                long v5 = c.INSTANCE.getColors(((s)o1), 6).getIcDisable(((s)o1), 0);
                v6 = 1;
                v7 = v2;
                t1 = t0;
                boxScopeInstance1 = boxScopeInstance0;
                s0 = (s)o1;
                f2 = f1;
                CafeHorizontalPagerKt.CafeHorizontalPagerIndicator-l69fT-s(null, v, pagerState0, v4, v5, 0.0f, 0.0f, 0.0f, 0.0f, s0, v2 >> 3 & 0x70 | v2 << 3 & 0x380, 481);
                ((s)o1).endReplaceGroup();
            }
            else {
                v6 = 1;
                v7 = v2;
                t1 = t0;
                boxScopeInstance1 = boxScopeInstance0;
                f2 = f1;
                s0 = (s)o1;
                s0.startReplaceGroup(0x3B51BBCD);
                s0.endReplaceGroup();
            }
            w w2 = boxScopeInstance1.align(t1, d0.getCenterEnd());
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v8 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
            a a2 = f2.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f2, s0, n01, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v8)) {
                z.w(v8, s0, v8, p1);
            }
            Updater.set-impl(s0, w3, f2.getSetModifier());
            if(homeQuickIconType0 == HomeQuickIconType.CAFE || homeQuickIconType0 == HomeQuickIconType.CAFE_BOARD) {
                s0.startReplaceGroup(0xE5920BEF);
                String s1 = Z.k.stringResource(Z0.HomeFragment_edit_order, s0, 0);
                int v9 = S0.ic_18_list;
                if((v7 & 14) != 4) {
                    v6 = 0;
                }
                Object object0 = s0.rememberedValue();
                if((((0xE000 & v7) == 0x4000 ? 1 : 0) | v6) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new Y(l0, homeQuickIconType0, 1);
                    s0.updateRememberedValue(object0);
                }
                b0.a(null, s1, v9, ((a)object0), s0, 0);
            }
            else {
                s0.startReplaceGroup(0xE59611F5);
                b0.a(null, Z.k.stringResource(Z0.HomeFragment_display_criteria, s0, 0), S0.ic_18_info, a0, s0, v7 & 0x1C00);
            }
            s0.endReplaceGroup();
            boolean z = !j0.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.q(homeQuickIconType0, pagerState0, v, a0, l0, v1));
        }
    }

    public static final void g(w w0, HomeQuickIconType homeQuickIconType0, boolean z, o o0, int v) {
        long v6;
        int v5;
        long v3;
        long v2;
        o o1 = ((s)o0).startRestartGroup(880657559);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(homeQuickIconType0.ordinal()) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if(z) {
                ((s)o1).startReplaceGroup(0x9E42E560);
                v2 = c.INSTANCE.getColors(((s)o1), 6).getTabFavoriteBgActive(((s)o1), 0);
            }
            else {
                ((s)o1).startReplaceGroup(0x9E42EA98);
                v2 = c.INSTANCE.getColors(((s)o1), 6).getTransparent(((s)o1), 0);
            }
            ((s)o1).endReplaceGroup();
            if(z) {
                ((s)o1).startReplaceGroup(0xC1F16FC);
                v3 = c.INSTANCE.getColors(((s)o1), 6).getLine3(((s)o1), 0);
                ((s)o1).endReplaceGroup();
            }
            else {
                ((s)o1).startReplaceGroup(0xC1F185C);
                ((s)o1).endReplaceGroup();
                v3 = v2;
            }
            w w1 = androidx.compose.foundation.p.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.f.clip(w0, b0.b), v2, null, 2, null), 0.6f, v3, b0.b);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getCenter(), false);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            switch(a0.$EnumSwitchMapping$0[homeQuickIconType0.ordinal()]) {
                case 1: {
                    v5 = Z0.all;
                    break;
                }
                case 2: {
                    v5 = Z0.cafe;
                    break;
                }
                case 3: {
                    v5 = Z0.board;
                    break;
                }
                case 4: {
                    v5 = Z0.table;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            String s = Z.k.stringResource(v5, ((s)o1), 0);
            c c0 = c.INSTANCE;
            k0 k00 = ud.k.bold(ud.k.nonScaledSp(c0.getTypography(((s)o1), 6).getBody2(), false, ((s)o1), 0, 1), z);
            if(z) {
                ((s)o1).startReplaceGroup(0x51F25112);
                v6 = c0.getColors(((s)o1), 6).getTabFavoriteTextActive(((s)o1), 0);
            }
            else {
                ((s)o1).startReplaceGroup(0x51F25694);
                v6 = c0.getColors(((s)o1), 6).getTabFavoriteTextInactive(((s)o1), 0);
            }
            ((s)o1).endReplaceGroup();
            TextKt.Text--4IGK_g(s, null, v6, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), 0, 0, 0xFFFA);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Vc.g(w0, homeQuickIconType0, z, v));
        }
    }

    public static final void h(w w0, PagerState pagerState0, List list0, int v, float f, int v1, l l0, androidx.compose.runtime.internal.a a0, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(-1053948905);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(pagerState0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(list0) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v3) != 4793490 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v4 = ((androidx.compose.runtime.I)object0).getCoroutineScope();
            float f1 = (v <= v1 ? b0.h : b0.g) + b0.a + b0.i;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(b0.a), androidx.compose.ui.g.Companion.getCenterHorizontally(), ((s)o1), 54);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            androidx.compose.runtime.F f2 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f3 = androidx.compose.ui.node.g.Companion;
            a a1 = f3.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f3, o2, n00, o2, f2);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v5)) {
                z.w(v5, ((s)o2), v5, p0);
            }
            Updater.set-impl(((s)o2), w1, f3.getSetModifier());
            t t0 = w.Companion;
            w w2 = androidx.compose.ui.draw.f.clip(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(t0, Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM(), 0.0f, 2, null), 0.0f, 1, null), b0.b);
            int v6 = pagerState0.getCurrentPage();
            long v7 = c.INSTANCE.getColors(((s)o1), 6).getTabFavoriteBgInactive(((s)o1), 0);
            boolean z = ((s)o1).changedInstance(v4);
            Object object1 = ((s)o1).rememberedValue();
            if((((v3 & 0x70) == 0x20 ? 1 : 0) | ((0x380000 & v3) == 0x100000 | z)) != 0 || object1 == n0.getEmpty()) {
                object1 = new net.daum.android.cafe.v5.presentation.screen.home.composable.item.V(l0, v4, pagerState0);
                ((s)o1).updateRememberedValue(object1);
            }
            int v8 = v3 >> 3 & 0x70;
            CafeHorizontalPagerKt.CafeTabRow-vRFhKjU(w2, list0, v6, v7, 0L, ((p)object1), b.rememberComposableLambda(843023780, true, new net.daum.android.cafe.v5.presentation.screen.home.composable.item.W(f), ((s)o1), 54), ((s)o1), v8 | 0x180006, 16);
            CafeHorizontalPagerKt.CafeHorizontalPager-6qCrX9Q(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), f1), list0, pagerState0, null, null, 0.0f, 0, null, false, null, a0, ((s)o1), v8 | 0x6180000 | v3 << 3 & 0x380, v3 >> 21 & 14, 696);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(w0, pagerState0, list0, v, f, v1, l0, a0, v2));
        }
    }

    public static final void i(HomeQuickIconsItem homeQuickIconsItem0, float f, int v, l l0, l l1, a a0, l l2, l l3, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xE8159F19);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changedInstance(homeQuickIconsItem0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(l3) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            List list0 = s0.toList(homeQuickIconsItem0.getMapItems().keySet());
            int v3 = homeQuickIconsItem0.getLastSelectedType().ordinal();
            boolean z = ((s)o1).changedInstance(list0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new e(list0, 4);
                ((s)o1).updateRememberedValue(object0);
            }
            PagerState pagerState0 = PagerStateKt.rememberPagerState(v3, 0.0f, ((a)object0), ((s)o1), 0, 2);
            Object object1 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object1 == n0.getEmpty()) {
                object1 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                ((s)o1).updateRememberedValue(object1);
            }
            t t0 = w.Companion;
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            androidx.compose.runtime.F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(((s)o1), t0);
            androidx.compose.ui.node.f f2 = androidx.compose.ui.node.g.Companion;
            a a1 = f2.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f2, o2, n00, o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p0);
            }
            Updater.set-impl(((s)o2), w0, f2.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            w w1 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            int v5 = homeQuickIconsItem0.getMaxItemCount();
            Object object2 = ((s)o1).rememberedValue();
            if((v2 & 0x1C00) == 0x800 || object2 == n0.getEmpty()) {
                object2 = new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.e(l0, ((D0)object1), 1);
                ((s)o1).updateRememberedValue(object2);
            }
            b0.h(w1, pagerState0, list0, v5, f, v, ((l)object2), b.rememberComposableLambda(2077201838, true, new net.daum.android.cafe.v5.presentation.screen.home.composable.item.U(homeQuickIconsItem0, v * 2, v, l1, a0, l3, l2, ((D0)object1)), ((s)o1), 54), ((s)o1), 0xE000 & v2 << 9 | 0xC00006 | v2 << 9 & 0x70000);
            if(((Boolean)((D0)object1).getValue()).booleanValue()) {
                ((s)o1).startReplaceGroup(-131378019);
                w w2 = PaddingKt.padding-qDBjuR0$default(boxScopeInstance0.align(t0, d0.getBottomEnd()), 18.0f, 0.0f, 18.0f, b0.i + b0.a, 2, null);
                HomeQuickIconType homeQuickIconType0 = (HomeQuickIconType)list0.get(pagerState0.getCurrentPage());
                Object object3 = ((s)o1).rememberedValue();
                if(object3 == n0.getEmpty()) {
                    object3 = new l0(((D0)object1), 4);
                    ((s)o1).updateRememberedValue(object3);
                }
                b0.j(w2, homeQuickIconType0, ((a)object3), ((s)o1), 0x180);
            }
            else {
                ((s)o1).startReplaceGroup(0xF7C2974F);
            }
            ((s)o1).endReplaceGroup();
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.l(homeQuickIconsItem0, f, v, l0, l1, a0, l2, l3, v1));
        }
    }

    public static final void j(w w0, HomeQuickIconType homeQuickIconType0, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1014585881);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(homeQuickIconType0.ordinal()) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            CafeTooltipPopupKt.CafeTooltipInfoBox(SizeKt.widthIn-VpY3zN4$default(w0, 0.0f, 324.0f, 1, null), a0, g.INSTANCE.getLambda$1307063903$app_prodRelease(), null, b.rememberComposableLambda(0xD1E50661, true, new Fa.W(homeQuickIconType0, 11), o1, 54), o1, v1 >> 3 & 0x70 | 0x6180, 8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(w0, homeQuickIconType0, a0, v, 13));
        }
    }

    public static final void k(w w0, int v, l l0, o o0, int v1, int v2) {
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-1550088067);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            LazyGridDslKt.LazyVerticalGrid(new androidx.compose.foundation.lazy.grid.c(v), w2, null, null, false, Arrangement.INSTANCE.spacedBy-0680j_4(b0.a), Arrangement.INSTANCE.spacedBy-0680j_4(b0.f), null, false, l0, o1, v3 << 3 & 0x70 | 0x61B0000 | v3 << 21 & 0x70000000, 0x9C);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U9.b(w1, v, l0, v1, v2));
        }
    }

    public static final void l(HomeQuickIconType homeQuickIconType0, l l0, o o0, int v) {
        String s2;
        o o1 = ((s)o0).startRestartGroup(0xD07C682F);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(homeQuickIconType0.ordinal()) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            w w0 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM(), 0.0f, 2, null);
            c c0 = c.INSTANCE;
            w w1 = BackgroundKt.background-bw27NRU(w0, c0.getColors(o1, 6).getBg2(o1, 0), k.RoundedCornerShape-0680j_4(16.0f));
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-D5KLDUw(12.0f, androidx.compose.ui.g.Companion.getCenterVertically()), androidx.compose.ui.g.Companion.getCenterHorizontally(), o1, 54);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            String s1 = Z.k.stringResource(Z0.HomeFragment_add_quick_icon, s0, 0);
            k0 k00 = ud.k.nonScaledSp(c0.getTypography(s0, 6).getBody3(), false, s0, 0, 1);
            TextKt.Text--4IGK_g(s1, null, c0.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s0, 0, 0, 0xFFFA);
            if(homeQuickIconType0 == HomeQuickIconType.TABLE) {
                s0.startReplaceGroup(0x277E5EF6);
                s2 = Z.k.stringResource(Z0.HomeFragment_explore_table, s0, 0);
            }
            else {
                s0.startReplaceGroup(0x277FB7B7);
                s2 = Z.k.stringResource(Z0.HomeFragment_explore_cafe, s0, 0);
            }
            s0.endReplaceGroup();
            j j0 = k.RoundedCornerShape(50);
            long v3 = c0.getColors(s0, 6).getBtnRed(s0, 0);
            long v4 = c0.getColors(s0, 6).getTypeOnlyWhite(s0, 0);
            O0 o00 = PaddingKt.PaddingValues-YgX7TsA(24.0f, 13.0f);
            k0 k01 = ud.k.bold$default(ud.k.nonScaledSp(c0.getTypography(s0, 6).getBody3(), false, s0, 0, 1), false, 1, null);
            Object object0 = s0.rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | ((v1 & 14) == 4 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new Y(l0, homeQuickIconType0, 0);
                s0.updateRememberedValue(object0);
            }
            D.CafeTextButton-QPuc2h0(null, s2, null, false, j0, null, v3, v4, o00, k01, ((a)object0), s0, 0x6000000, 0, 45);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(homeQuickIconType0, l0, v, 10));
        }
    }

    public static final void m(int v, r r0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x12251DC0);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(r0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            s s0 = (s)o1;
            Configuration configuration0 = (Configuration)s0.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s0, t0);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w0, f1.getSetModifier());
            long v4 = g0.k.DpSize-YgX7TsA(configuration0.screenWidthDp, configuration0.screenHeightDp);
            Wc.l.INSTANCE.isLargeScreen-0680j_4(((float)configuration0.screenWidthDp));
            float f2 = g0.j.constructor-impl(g0.q.getWidth-D9Ej5fM(v4) - g0.j.constructor-impl(Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM() * 2.0f));
            float f3 = g0.j.constructor-impl(f2 / ((float)v));
            int v5 = Math.min(((int)(f2 / (b0.d + b0.f))), 6);
            w w1 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f4 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p1);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            r0.invoke(g0.j.box-impl(f3), v5, s0, ((int)(v2 << 3 & 0x380)));
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.d(v, r0, v1));
        }
    }

    public static final void n(HomeQuickIconsItem homeQuickIconsItem0, int v, l l0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(324886109);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changedInstance(homeQuickIconsItem0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            List list0 = homeQuickIconsItem0.recommendItems(v);
            t t0 = w.Companion;
            w w0 = PaddingKt.padding-VpY3zN4$default(t0, Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM(), 0.0f, 2, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.foundation.layout.t t1 = arrangement0.spacedBy-0680j_4(b0.a);
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(t1, d0.getStart(), o1, 6);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w0);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getCenterVertically(), s0, 54);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, t0);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            Wc.t.HomeTitleEmoji(SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 0.0f, 0.0f, 3.0f, 7, null), 28.0f), Y0.ic_emoji_thumb, s0, 6, 0);
            String s1 = Z.k.stringResource(Z0.home_quick_icons_recommend_title, s0, 0);
            k0 k00 = ud.k.bold$default(c.INSTANCE.getTypography(s0, 6).getTitle2(), false, 1, null);
            TextKt.Text--4IGK_g(s1, null, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s0, 0, 0, 0xFFFA);
            s0.endNode();
            b0.b(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), b0.g), l0, list0, s0, v, v2 & 0x70 | 6 | v2 << 3 & 0x1C00);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.k(homeQuickIconsItem0, v, l0, v1, 14));
        }
    }
}

