package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import Fa.X;
import U7.a;
import U7.l;
import U7.p;
import Vc.Z;
import Wc.m;
import android.content.res.Configuration;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.r;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import androidx.room.S;
import com.google.common.base.z;
import g0.j;
import g0.q;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Cafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.CafeArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.u;
import ud.c;

public abstract class c0 {
    public static final float a;
    public static final float b;

    static {
        c0.a = 18.0f;
        c0.b = 12.0f;
    }

    public static final void HomeRecommendCafeListItem(HomeRecommendCafeItem homeRecommendCafeItem0, l l0, l l1, a a0, o o0, int v) {
        A.checkNotNullParameter(homeRecommendCafeItem0, "item");
        A.checkNotNullParameter(l0, "onClickCafe");
        A.checkNotNullParameter(l1, "onClickArticle");
        A.checkNotNullParameter(a0, "onPageChanged");
        o o1 = ((s)o0).startRestartGroup(1477804763);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(homeRecommendCafeItem0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            Wc.o.HomeLayout-X-z6DiA(null, Wc.l.INSTANCE.contentPadding-ixp7dh8(0.0f, 0.0f, o1, 390, 2), null, 0L, 0L, h.INSTANCE.getLambda$1414982256$app_prodRelease(), null, b.rememberComposableLambda(0x2043D62E, true, new m(homeRecommendCafeItem0, l0, l1, a0, 2), o1, 54), o1, 0xC30000, 93);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(homeRecommendCafeItem0, l0, l1, a0, v, 6));
        }
    }

    public static final void a(w w0, List list0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x15D7FC9A);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Configuration configuration0 = (Configuration)s0.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w.Companion);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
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
            Updater.set-impl(s0, w1, f1.getSetModifier());
            long v3 = g0.k.DpSize-YgX7TsA(configuration0.screenWidthDp, configuration0.screenHeightDp);
            Wc.l.INSTANCE.isLargeScreen-0680j_4(((float)configuration0.screenWidthDp));
            float f2 = j.constructor-impl(Math.min(j.constructor-impl(j.constructor-impl(j.constructor-impl(q.getWidth-D9Ej5fM(v3) - j.constructor-impl(j.constructor-impl(j.constructor-impl(Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM() + c0.a) * 2.0f) + c0.b)) / 2.0f) / 1.56f), 192.0f));
            w w2 = androidx.compose.animation.k.animateContentSize$default(w0, null, null, 3, null);
            n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(c0.b), d0.getTop(), s0, 6);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            s0.startReplaceGroup(-365707086);
            for(Object object0: list0) {
                CafeArticle homeRecommendCafeItem$CafeArticle0 = (CafeArticle)object0;
                t t0 = w.Companion;
                w w4 = X0.weight$default(y00, t0, 1.0f, false, 2, null);
                boolean z = s0.changed(homeRecommendCafeItem$CafeArticle0);
                Object object1 = s0.rememberedValue();
                if(((v1 & 0x380) == 0x100 | z) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(12, l0, homeRecommendCafeItem$CafeArticle0);
                    s0.updateRememberedValue(object1);
                }
                w w5 = I.buttonClickable-Vn3bF5k$default(w4, null, null, ((a)object1), 3, null);
                n0 n02 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(10.0f), g.Companion.getStart(), s0, 6);
                int v5 = k.getCurrentCompositeKeyHash(s0, 0);
                F f4 = s0.getCurrentCompositionLocalMap();
                w w6 = n.materializeModifier(s0, w5);
                f f5 = androidx.compose.ui.node.g.Companion;
                a a2 = f5.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a2);
                }
                else {
                    s0.useNode();
                }
                p p2 = z.e(f5, s0, n02, s0, f4);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                    z.w(v5, s0, v5, p2);
                }
                Updater.set-impl(s0, w6, f5.getSetModifier());
                w w7 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), f2);
                int v6 = S0.img_placeholder_cafe_320;
                B.j j0 = B.k.RoundedCornerShape-0680j_4(12.0f);
                e.CafeAsyncImage(w7, homeRecommendCafeItem$CafeArticle0.getRepresentationImage(), v6, "", false, null, e.getDefaultImageBorder(s0, 0), j0, null, s0, 0x6C00, 0x120);
                w w8 = SizeKt.heightIn-VpY3zN4$default(t0, 46.0f, 0.0f, 2, null);
                long v7 = c.INSTANCE.getColors(s0, 6).getType1(s0, 0);
                k0 k00 = c.INSTANCE.getTypography(s0, 6).getBody2();
                TextKt.Text--4IGK_g(homeRecommendCafeItem$CafeArticle0.getTitle(), w8, v7, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, null, k00, s0, 0x30, 0xC30, 0xD7F8);
                s0.endNode();
            }
            s0.endReplaceGroup();
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.home.composable.item.w(w0, list0, l0, v, 1));
        }
    }

    public static final void b(w w0, Cafe homeRecommendCafeItem$Cafe0, l l0, l l1, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x181E1F91);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(homeRecommendCafeItem$Cafe0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w1 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(w0, c.INSTANCE.getColors(o1, 6).getBg2(o1, 0), B.k.RoundedCornerShape-0680j_4(16.0f)), c0.a, 24.0f);
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(24.0f), g.Companion.getStart(), o1, 6);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            c0.d(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), homeRecommendCafeItem$Cafe0, l0, ((s)o1), v1 & 0x70 | 6 | v1 & 0x380);
            c0.a(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), homeRecommendCafeItem$Cafe0.getArticles(), l1, ((s)o1), v1 >> 3 & 0x380 | 6);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(w0, homeRecommendCafeItem$Cafe0, l0, l1, v, 5));
        }
    }

    public static final void c(w w0, HomeRecommendCafeItem homeRecommendCafeItem0, l l0, l l1, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-728926804);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(homeRecommendCafeItem0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 9363) != 9362 || !((s)o1).getSkipping()) {
            List list0 = homeRecommendCafeItem0.getRecommends();
            androidx.compose.ui.f f0 = g.Companion.getTop();
            O0 o00 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 16.0f, 0.0f, 0.0f, 13, null);
            Object object0 = ((s)o1).rememberedValue();
            if((0xE000 & v1) == 0x4000 || object0 == o.Companion.getEmpty()) {
                object0 = new S(a0, 4);
                ((s)o1).updateRememberedValue(object0);
            }
            CafeHorizontalPagerKt.CafeHorizontalPagerWithScrollableTabs-WSk2ftU(w0, list0, null, 14.0f, o00, null, 0, f0, ((l)object0), h.INSTANCE.getLambda$218494810$app_prodRelease(), b.rememberComposableLambda(0x654E54AA, true, new Z(3, l0, l1), ((s)o1), 54), ((s)o1), v1 & 14 | 0x30D86C00, 6, 36);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.Z(w0, homeRecommendCafeItem0, l0, l1, a0, v, 4));
        }
    }

    public static final void d(w w0, Cafe homeRecommendCafeItem$Cafe0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x14664A00);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(homeRecommendCafeItem$Cafe0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changedInstance(homeRecommendCafeItem$Cafe0);
            Object object0 = ((s)o1).rememberedValue();
            if(((v1 & 0x380) == 0x100 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(13, l0, homeRecommendCafeItem$Cafe0);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = I.buttonClickable-Vn3bF5k$default(w0, null, null, ((a)object0), 3, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.foundation.layout.t t0 = arrangement0.spacedBy-0680j_4(12.0f);
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(t0, d0.getTop(), ((s)o1), 6);
            int v2 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            t t1 = w.Companion;
            w w3 = SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(t1, 0.0f, 3.0f, 0.0f, 0.0f, 13, null), 64.0f);
            int v3 = S0.img_placeholder_cafe_oval_60_60;
            r r0 = e.getDefaultImageBorder(((s)o1), 0);
            s s0 = (s)o1;
            e.CafeCircleAsyncImage(w3, homeRecommendCafeItem$Cafe0.getIconImg(), v3, false, "", null, r0, s0, 0x6C06, 0x20);
            w w4 = X0.weight$default(Y0.INSTANCE, t1, 1.0f, false, 2, null);
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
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
            Updater.set-impl(s0, w5, f1.getSetModifier());
            i i0 = U.toAnnotatedString(U.fromHtml$default(homeRecommendCafeItem$Cafe0.getGrpName(), null, 1, null));
            k0 k00 = ud.k.bold$default(c.INSTANCE.getTypography(s0, 6).getTitle3(), false, 1, null);
            TextKt.Text-IbK3jfQ(i0, null, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, k00, s0, 0, 0xC30, 0x1D7FA);
            k0 k01 = c.INSTANCE.getTypography(s0, 6).getBody2();
            TextKt.Text--4IGK_g(homeRecommendCafeItem$Cafe0.getDescription(), null, c.INSTANCE.getColors(s0, 6).getType2(s0, 0), 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k01, s0, 0, 0xC30, 0xD7FA);
            u.OcafeProfileInfoItem-sW7UJKQ(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t1, 0.0f, 2.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null), 0L, null, h0.listOf(new String[]{Z.k.stringResource(Z0.cafe_member_count, new Object[]{homeRecommendCafeItem$Cafe0.getMemberCount()}, s0, 0), Z.k.stringResource(Z0.cafe_level_rank, new Object[]{homeRecommendCafeItem$Cafe0.getCafeLevel(), homeRecommendCafeItem$Cafe0.getCafeLevelRank()}, s0, 0)}), s0, 6, 6);
            boolean z1 = !j0.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(w0, homeRecommendCafeItem$Cafe0, l0, v, 14));
        }
    }
}

