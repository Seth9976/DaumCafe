package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import Fa.U;
import Fa.Z;
import U7.a;
import U7.l;
import U7.p;
import Vc.S;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.h;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.m;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.q;
import hd.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.i;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.u;
import net.daum.android.cafe.v5.presentation.screen.composable.util.r;
import ud.c;
import ud.k;

public abstract class f0 {
    public static final void HomeRecommendFanCafeListItem(HomeRecommendFanCafeItem homeRecommendFanCafeItem0, l l0, l l1, l l2, a a0, o o0, int v) {
        A.checkNotNullParameter(homeRecommendFanCafeItem0, "item");
        A.checkNotNullParameter(l0, "onClickRecommendCafe");
        A.checkNotNullParameter(l1, "onClickFandomCafe");
        A.checkNotNullParameter(l2, "onClickStarArticle");
        A.checkNotNullParameter(a0, "onClickMore");
        o o1 = ((s)o0).startRestartGroup(0x24390CEB);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(homeRecommendFanCafeItem0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(l2) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 9363) != 9362 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changedInstance(homeRecommendFanCafeItem0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.cafe.menu.view.a(homeRecommendFanCafeItem0, 26);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = RememberSaveableKt.rememberSaveable(new Object[0], null, null, ((a)object0), ((s)o1), 0, 6);
            SnapshotStateList snapshotStateList0 = r.rememberMutableStateListOf(B.randomIndexes(homeRecommendFanCafeItem0.getFandomCafes(), 3), ((s)o1), 0, 0);
            Wc.o.HomeLayout-X-z6DiA(null, Wc.l.INSTANCE.contentPadding-ixp7dh8(0.0f, 0.0f, ((s)o1), 390, 2), null, 0L, 0L, j.INSTANCE.getLambda$80350006$app_prodRelease(), null, b.rememberComposableLambda(0x73445AB8, true, new d0(homeRecommendFanCafeItem0, snapshotStateList0, l1, ((A0)object1), a0, l2, l0), ((s)o1), 54), ((s)o1), 0xC30000, 93);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Z(homeRecommendFanCafeItem0, l0, l1, l2, a0, v, 5));
        }
    }

    public static final void a(w w0, String s, O0 o00, k0 k00, long v, long v1, o o0, int v2, int v3) {
        int v5;
        k0 k01;
        o o1 = ((s)o0).startRestartGroup(0xDA0F1387);
        int v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            if((v3 & 8) == 0) {
                k01 = k00;
                v5 = ((s)o1).changed(k01) ? 0x800 : 0x400;
            }
            else {
                k01 = k00;
                v5 = 0x400;
            }
            v4 |= v5;
        }
        else {
            k01 = k00;
        }
        if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x20000 : 0x10000);
        }
        if((74899 & v4) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
            }
            else if((v3 & 8) != 0) {
                k01 = c.INSTANCE.getTypography(((s)o1), 6).getBody5();
                v4 &= 0xFFFFE3FF;
            }
            ((s)o1).endDefaults();
            i.CafeBadgeText-JIo3BtE(w0, s, o00, k.nonScaledSp(k01, false, ((s)o1), v4 >> 9 & 14, 1), v1, v, c.INSTANCE.getColors(((s)o1), 6).getTransparent(((s)o1), 0), null, ((s)o1), v4 & 0x3FE | v4 >> 3 & 0xE000 | v4 << 3 & 0x70000, 0x80);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new d(w0, s, o00, k01, v, v1, v2, v3));
        }
    }

    public static final void access$HomeFanCafeTitle(o o0, int v) {
        f0.f(o0, v);
    }

    public static final void b(w w0, RecommendFanCafe homeRecommendFanCafeItem$RecommendFanCafe0, l l0, o o0, int v) {
        s s3;
        o o1 = ((s)o0).startRestartGroup(2039236180);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(homeRecommendFanCafeItem$RecommendFanCafe0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            s s0 = (s)o1;
            Configuration configuration0 = (Configuration)s0.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            Updater.set-impl(s0, w1, f1.getSetModifier());
            long v3 = g0.k.DpSize-YgX7TsA(configuration0.screenWidthDp, configuration0.screenHeightDp);
            Wc.l.INSTANCE.isLargeScreen-0680j_4(((float)configuration0.screenWidthDp));
            float f2 = g0.j.constructor-impl(Math.min(g0.j.constructor-impl(g0.j.constructor-impl(q.getWidth-D9Ej5fM(v3) - g0.j.constructor-impl(Wc.l.INSTANCE.getHorizontalPadding-D9Ej5fM() * 2.0f)) / 2.18f), 320.0f));
            w w2 = androidx.compose.ui.draw.f.clip(w0, B.k.RoundedCornerShape-0680j_4(12.0f));
            c c0 = c.INSTANCE;
            w w3 = BackgroundKt.background-bw27NRU$default(w2, c0.getColors(s0, 6).getBg2(s0, 0), null, 2, null);
            Object object0 = s0.rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | ((v1 & 0x380) == 0x100 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(15, l0, homeRecommendFanCafeItem$RecommendFanCafe0);
                s0.updateRememberedValue(object0);
            }
            w w4 = I.buttonClickable-Vn3bF5k$default(w3, null, null, ((a)object0), 3, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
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
            p p1 = z.e(f1, s0, n01, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getBottomStart(), false);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f4 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, t0);
            a a2 = f1.getConstructor();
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
            p p2 = z.e(f1, s0, n02, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p2);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            w w7 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), f2);
            String s1 = homeRecommendFanCafeItem$RecommendFanCafe0.getFanCafe().getStarImage();
            B.j j0 = B.k.RoundedCornerShape-a9UjIt4$default(12.0f, 12.0f, 0.0f, 0.0f, 12, null);
            int v6 = S0.img_placeholder_cafe_160;
            androidx.compose.foundation.r r0 = e.getDefaultImageBorder(s0, 0);
            e.CafeAsyncImage(w7, s1, v6, "", false, androidx.compose.ui.layout.B.Companion.getFillWidth(), r0, j0, null, s0, 0x36C00, 0x100);
            w w8 = PaddingKt.padding-qDBjuR0$default(t0, 16.0f, 0.0f, 0.0f, 12.0f, 6, null);
            n0 n03 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getTop(), s0, 6);
            int v7 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f5 = s0.getCurrentCompositionLocalMap();
            w w9 = n.materializeModifier(s0, w8);
            a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p3 = z.e(f1, s0, n03, s0, f5);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p3);
            }
            Updater.set-impl(s0, w9, f1.getSetModifier());
            if(homeRecommendFanCafeItem$RecommendFanCafe0.getFanCafe().isStarJoin()) {
                s0.startReplaceGroup(0x5A2CCBFB);
                w w10 = SizeKt.heightIn-VpY3zN4$default(t0, 26.0f, 0.0f, 2, null);
                O0 o00 = PaddingKt.PaddingValues-YgX7TsA$default(12.0f, 0.0f, 2, null);
                String s2 = Z.k.stringResource(Z0.star_joined, s0, 0);
                long v8 = c0.getColors(s0, 6).getBadgePink(s0, 0);
                s3 = s0;
                f0.a(w10, s2, o00, null, c0.getColors(s0, 6).getTypeOnlyWhite(s0, 0), v8, s3, 390, 8);
            }
            else {
                s3 = s0;
                s3.startReplaceGroup(1506040784);
            }
            s3.endReplaceGroup();
            if(homeRecommendFanCafeItem$RecommendFanCafe0.getFanCafe().isManage()) {
                s3.startReplaceGroup(0x5A349FD7);
                w w11 = SizeKt.heightIn-VpY3zN4$default(t0, 26.0f, 0.0f, 2, null);
                O0 o01 = PaddingKt.PaddingValues-YgX7TsA$default(14.0f, 0.0f, 2, null);
                String s4 = Z.k.stringResource(Z0.manage_company, s3, 0);
                long v9 = c0.getColors(s3, 6).getBadgeBlack(s3, 0);
                f0.a(w11, s4, o01, null, c0.getColors(s3, 6).getTypeOnlyWhite(s3, 0), v9, s3, 390, 8);
            }
            else {
                s3.startReplaceGroup(1506040784);
            }
            s3.endReplaceGroup();
            s3.endNode();
            s3.endNode();
            w w12 = PaddingKt.padding-VpY3zN4(t0, 18.0f, 16.0f);
            n0 n04 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(2.0f), d0.getStart(), s3, 6);
            int v10 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s3, 0);
            F f6 = s3.getCurrentCompositionLocalMap();
            w w13 = n.materializeModifier(s3, w12);
            a a4 = f1.getConstructor();
            if(s3.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s3.startReusableNode();
            if(s3.getInserting()) {
                s3.createNode(a4);
            }
            else {
                s3.useNode();
            }
            p p4 = z.e(f1, s3, n04, s3, f6);
            if(s3.getInserting() || !A.areEqual(s3.rememberedValue(), v10)) {
                z.w(v10, s3, v10, p4);
            }
            Updater.set-impl(s3, w13, f1.getSetModifier());
            k0 k00 = k.bold$default(c0.getTypography(s3, 6).getTitle3(), false, 1, null);
            TextKt.Text--4IGK_g(homeRecommendFanCafeItem$RecommendFanCafe0.getFanCafe().getGrpName(), null, c0.getColors(s3, 6).getType1(s3, 0), 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k00, s3, 0, 0xC30, 0xD7FA);
            k0 k01 = c0.getTypography(s3, 6).getBody3();
            TextKt.Text--4IGK_g(homeRecommendFanCafeItem$RecommendFanCafe0.getSubject(), null, c0.getColors(s3, 6).getType2(s3, 0), 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k01, s3, 0, 0xC30, 0xD7FA);
            s3.endNode();
            s3.endNode();
            s3.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(w0, homeRecommendFanCafeItem$RecommendFanCafe0, l0, v, 17));
        }
    }

    public static final void c(w w0, ArrayList arrayList0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(656043404);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(arrayList0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(18.5f), g.Companion.getStart(), o1, 6);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            B.e.B(f1, ((s)o2), w1, ((s)o1), 0xA31EFE1D);
            for(Object object0: arrayList0) {
                f0.d(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), ((FandomCafe)object0), l0, ((s)o1), v1 & 0x380 | 6);
            }
            boolean z = !z.B(((s)o1));
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(w0, arrayList0, l0, v, 16));
        }
    }

    public static final void d(w w0, FandomCafe homeRecommendFanCafeItem$FandomCafe0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-108678602);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(homeRecommendFanCafeItem$FandomCafe0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((((v1 & 0x380) == 0x100 ? 1 : 0) | ((v1 & 0x70) == 0x20 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(14, l0, homeRecommendFanCafeItem$FandomCafe0);
                s0.updateRememberedValue(object0);
            }
            w w1 = I.buttonClickable-Vn3bF5k$default(w0, null, null, ((a)object0), 3, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.foundation.layout.t t0 = arrangement0.spacedBy-0680j_4(12.0f);
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(t0, d0.getTop(), s0, 6);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            t t1 = w.Companion;
            e.CafeCircleAsyncImage(SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(t1, 0.0f, 3.0f, 0.0f, 0.0f, 13, null), 64.0f), homeRecommendFanCafeItem$FandomCafe0.getProfileImage(), S0.img_placeholder_cafe_oval_60_60, false, "", null, e.getDefaultImageBorder(s0, 0), s0, 0x6C06, 0x20);
            w w3 = X0.weight$default(Y0.INSTANCE, t1, 1.0f, false, 2, null);
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p1);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            c c0 = c.INSTANCE;
            k0 k00 = c0.getTypography(s0, 6).getBody1();
            TextKt.Text--4IGK_g(homeRecommendFanCafeItem$FandomCafe0.getGrpName(), null, c0.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k00, s0, 0, 0xC30, 0xD7FA);
            i1.Spacer(SizeKt.height-3ABfNKs(t1, 2.0f), s0, 6);
            u.OcafeProfileInfoItem-sW7UJKQ(SizeKt.fillMaxWidth$default(t1, 0.0f, 1, null), 0L, c0.getTypography(s0, 6).getBody4(), h0.listOf(new String[]{Z.k.stringResource(Z0.cafe_member_count, new Object[]{homeRecommendFanCafeItem$FandomCafe0.getMemberCount()}, s0, 0), Z.k.stringResource(Z0.fancafe_rank, new Object[]{homeRecommendFanCafeItem$FandomCafe0.getFandomCurrRank()}, s0, 0)}), s0, 6, 2);
            i1.Spacer(SizeKt.height-3ABfNKs(t1, 6.0f), s0, 6);
            n0 n02 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getTop(), s0, 6);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, t1);
            a a2 = f1.getConstructor();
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
            p p2 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p2);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            if(homeRecommendFanCafeItem$FandomCafe0.getStarJoin()) {
                s0.startReplaceGroup(0x46447FD7);
                w w6 = SizeKt.heightIn-VpY3zN4$default(t1, 20.0f, 0.0f, 2, null);
                O0 o00 = PaddingKt.PaddingValues-YgX7TsA$default(8.0f, 0.0f, 2, null);
                String s1 = Z.k.stringResource(Z0.star_joined, s0, 0);
                k0 k01 = k.bold$default(c0.getTypography(s0, 6).getCaption(), false, 1, null);
                long v5 = c0.getColors(s0, 6).getBadgePink100(s0, 0);
                f0.a(w6, s1, o00, k01, c0.getColors(s0, 6).getTextPink(s0, 0), v5, s0, 390, 0);
            }
            else {
                s0.startReplaceGroup(1168009358);
            }
            s0.endReplaceGroup();
            if(homeRecommendFanCafeItem$FandomCafe0.getManage()) {
                s0.startReplaceGroup(1179426503);
                w w7 = SizeKt.heightIn-VpY3zN4$default(t1, 20.0f, 0.0f, 2, null);
                O0 o01 = PaddingKt.PaddingValues-YgX7TsA$default(8.0f, 0.0f, 2, null);
                String s2 = Z.k.stringResource(Z0.manage_company, s0, 0);
                k0 k02 = c0.getTypography(s0, 6).getCaption();
                long v6 = c0.getColors(s0, 6).getBg3(s0, 0);
                f0.a(w7, s2, o01, k02, c0.getColors(s0, 6).getType2(s0, 0), v6, s0, 390, 0);
            }
            else {
                s0.startReplaceGroup(1168009358);
            }
            s0.endReplaceGroup();
            s0.endNode();
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(w0, homeRecommendFanCafeItem$FandomCafe0, l0, v, 15));
        }
    }

    public static final void e(w w0, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x7BE51CFD);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            Wc.g.HomeButton(w0, true, a0, j.INSTANCE.getLambda$-994616716$app_prodRelease(), o1, v1 & 14 | 0xC30 | v1 << 3 & 0x380, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new e0(w0, a0, v, 0));
        }
    }

    public static final void f(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x9B92A64F);
        if(v != 0 || !((s)o1).getSkipping()) {
            Wc.t.HomeTitle(null, j.INSTANCE.getLambda$-1105128708$app_prodRelease(), null, j.INSTANCE.getLambda$-2087565934$app_prodRelease(), o1, 0xC30, 5);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.f(v, 14));
        }
    }

    public static final void g(StarArticle homeRecommendFanCafeItem$StarArticle0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1040041022);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(homeRecommendFanCafeItem$StarArticle0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Context context0 = (Context)s0.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            t t0 = w.Companion;
            w w0 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 16.0f, 0.0f, 16.0f, 14.0f, 2, null);
            boolean z = s0.changedInstance(homeRecommendFanCafeItem$StarArticle0);
            Object object0 = s0.rememberedValue();
            if(((v1 & 0x70) == 0x20 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(16, l0, homeRecommendFanCafeItem$StarArticle0);
                s0.updateRememberedValue(object0);
            }
            w w1 = PaddingKt.padding-VpY3zN4(I.buttonClickable-Vn3bF5k$default(w0, null, null, ((a)object0), 3, null), 2.0f, 2.0f);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getTop(), s0, 0);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            Y0 y00 = Y0.INSTANCE;
            e.CafeCircleAsyncImage(SizeKt.size-3ABfNKs(t0, 48.0f), homeRecommendFanCafeItem$StarArticle0.getImage(), S0.img_placeholder_cafe_oval_60_60, false, "", null, e.getDefaultImageBorder(s0, 0), s0, 0x6C06, 0x20);
            w w3 = PaddingKt.padding-qDBjuR0$default(m.paint$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 66.0f), Z.g.painterResource(S0.bg_speech_balloons, s0, 0), false, null, androidx.compose.ui.layout.B.Companion.getFillWidth(), 0.0f, null, 54, null), 28.0f, 0.0f, 8.0f, 0.0f, 10, null);
            n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getCenterVertically(), s0, 54);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p1);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            w w5 = X0.weight$default(y00, t0, 1.0f, false, 2, null);
            n0 n02 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(2.0f), d0.getStart(), s0, 6);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            a a2 = f1.getConstructor();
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
            p p2 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p2);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            n0 n03 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getCenterVertically(), s0, 54);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f4 = s0.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s0, t0);
            a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p3 = z.e(f1, s0, n03, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p3);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            w w8 = y00.alignByBaseline(y00.weight(t0, 1.0f, false));
            k0 k00 = k.nonScaledSp(k.bold$default(c.INSTANCE.getTypography(s0, 6).getBody2(), false, 1, null), false, s0, 0, 1);
            TextKt.Text--4IGK_g(homeRecommendFanCafeItem$StarArticle0.getKeyword(), w8, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k00, s0, 0, 0xC30, 0xD7F8);
            w w9 = y00.alignByBaseline(t0);
            String s1 = K.formatTimeline(context0, homeRecommendFanCafeItem$StarArticle0.getCreatedDate());
            A.checkNotNullExpressionValue(s1, "formatTimeline(...)");
            k0 k01 = k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getBody4(), false, s0, 0, 1);
            TextKt.Text--4IGK_g(s1, w9, c.INSTANCE.getColors(s0, 6).getType3(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k01, s0, 0, 0, 0xFFF8);
            s0.endNode();
            k0 k02 = k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getBody1(), false, s0, 0, 1);
            TextKt.Text--4IGK_g(homeRecommendFanCafeItem$StarArticle0.getTitle(), null, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k02, s0, 0, 0xC30, 0xD7FA);
            s0.endNode();
            ImageKt.Image(Z.g.painterResource(S0.ic_24_arrow_right, s0, 0), "", null, null, null, 0.0f, null, s0, 0x30, 0x7C);
            boolean z1 = !j0.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(homeRecommendFanCafeItem$StarArticle0, l0, v, 12));
        }
    }

    public static final void h(List list0, androidx.compose.runtime.internal.a a0, o o0, int v) {
        s s0;
        o o1 = ((s)o0).startRestartGroup(0xD27BBCD5);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(list0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            PagerState pagerState0 = CafePagerStateKt.rememberInfiniteLoopPagerState(list0.size(), 0L, androidx.compose.animation.core.f.tween$default(500, 0, null, 6, null), o1, 0x180, 2);
            t t0 = w.Companion;
            Configuration configuration0 = (Configuration)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(((s)o1), t0);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w0, f1.getSetModifier());
            if(Wc.l.INSTANCE.isLargeScreen-0680j_4(((float)configuration0.screenWidthDp))) {
                ((s)o1).startReplaceGroup(901974052);
                w w1 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
                androidx.compose.foundation.pager.i i0 = new androidx.compose.foundation.pager.i(339.0f, null);
                O0 o00 = PaddingKt.PaddingValues-0680j_4(0.0f);
                s0 = (s)o1;
                CafeHorizontalPagerKt.CafeInfiniteLoopHorizontalPager-zadm560(w1, list0, pagerState0, o00, i0, 0.0f, 0, false, null, a0, ((s)o1), v1 << 3 & 0x70 | 0xD80C06 | v1 << 24 & 0x70000000, 0x120);
            }
            else {
                s0 = (s)o1;
                ((s)o1).startReplaceGroup(902404983);
                net.daum.android.cafe.v5.presentation.screen.composable.common.pager.o.CafeInfiniteLoopVerticalPager-zadm560(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 86.0f), list0, pagerState0, PaddingKt.PaddingValues-0680j_4(0.0f), h.INSTANCE, 0.0f, 0, null, false, a0, ((s)o1), v1 << 3 & 0x70 | 0x6186C06 | v1 << 24 & 0x70000000, 0xA0);
            }
            s0.endReplaceGroup();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(list0, a0, v, 13));
        }
    }

    public static final void i(w w0, List list0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1094301295);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            c c0 = c.INSTANCE;
            w w1 = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background-bw27NRU(w0, c0.getColors(o1, 6).getBgViolet1(o1, 0), B.k.RoundedCornerShape-0680j_4(16.0f)), 0.0f, 16.0f, 0.0f, 0.0f, 13, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.foundation.layout.t t0 = arrangement0.spacedBy-0680j_4(10.0f);
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(t0, d0.getStart(), o1, 6);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            t t1 = w.Companion;
            w w3 = PaddingKt.padding-VpY3zN4$default(t1, 18.0f, 0.0f, 2, null);
            n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getCenterVertically(), s0, 54);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p1);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            String s1 = Z.k.stringResource(Z0.star_message, s0, 0);
            k0 k00 = k.bold$default(c0.getTypography(s0, 6).getBody1(), false, 1, null);
            TextKt.Text--4IGK_g(s1, null, c0.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s0, 0, 0, 0xFFFA);
            Wc.t.HomeTitleEmoji(SizeKt.size-3ABfNKs(t1, 24.0f), net.daum.android.cafe.Y0.ic_emoji_love_letter, s0, 6, 0);
            s0.endNode();
            f0.h(list0, b.rememberComposableLambda(1487603780, true, new S(l0, 5), s0, 54), s0, v1 >> 3 & 14 | 0x30);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.home.composable.item.w(w0, list0, l0, v, 2));
        }
    }
}

