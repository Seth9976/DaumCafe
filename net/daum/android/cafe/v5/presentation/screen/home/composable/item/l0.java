package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import B.e;
import B.j;
import B.k;
import Fa.G;
import Fa.Z;
import U7.a;
import U7.l;
import U7.p;
import Va.i;
import Wc.m;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.P;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTable;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTableItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTablePost;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.u;
import net.daum.android.cafe.v5.presentation.screen.composable.util.r;
import ud.c;

public abstract class l0 {
    public static final void HomeRecommendTableListItem(HomeRecommendTableItem homeRecommendTableItem0, l l0, l l1, a a0, a a1, o o0, int v) {
        A.checkNotNullParameter(homeRecommendTableItem0, "item");
        A.checkNotNullParameter(l0, "onClickTable");
        A.checkNotNullParameter(l1, "onClickPost");
        A.checkNotNullParameter(a0, "onClickMore");
        A.checkNotNullParameter(a1, "onClickTableExplore");
        o o1 = ((s)o0).startRestartGroup(0x4F67712C);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(homeRecommendTableItem0) ? 4 : 2) | v : v;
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
            v1 |= (((s)o1).changedInstance(a1) ? 0x4000 : 0x2000);
        }
        if((v1 & 9363) != 9362 || !((s)o1).getSkipping()) {
            Wc.o.HomeLayout-X-z6DiA(null, Wc.l.INSTANCE.contentPadding-ixp7dh8(0.0f, 0.0f, o1, 390, 2), null, 0L, 0L, b.rememberComposableLambda(0xB6FBC3B7, true, new i(a1, 3), o1, 54), null, b.rememberComposableLambda(0xE5405CB9, true, new m(homeRecommendTableItem0, l0, l1, a0, 3), o1, 54), o1, 0xC30000, 93);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Z(homeRecommendTableItem0, l0, l1, a0, a1, v, 6));
        }
    }

    public static final void HomeRecommendTablePageItem-vc5YOHI(long v, long v1, HomeRecommendTable homeRecommendTable0, l l0, l l1, a a0, o o0, int v2) {
        A.checkNotNullParameter(homeRecommendTable0, "table");
        A.checkNotNullParameter(l0, "onClickTable");
        A.checkNotNullParameter(l1, "onClickPost");
        A.checkNotNullParameter(a0, "onClickMore");
        o o1 = ((s)o0).startRestartGroup(0xF204242E);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(homeRecommendTable0) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(l1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            SnapshotStateList snapshotStateList0 = r.rememberMutableStateListOf(B.randomIndexes(homeRecommendTable0.getPosts(), 3), o1, 0, 0);
            j j0 = k.RoundedCornerShape-0680j_4(16.0f);
            w w0 = f.clip(w.Companion, j0);
            t t0 = w.Companion;
            w w1 = BackgroundKt.background-bw27NRU$default(w0, v1, null, 2, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), o1, 0);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p0);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            int v5 = 1;
            l0.HomeRecommendTablePageTitle-sW7UJKQ(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), v, homeRecommendTable0, l0, s0, v3 << 3 & 0x70 | 6 | v3 & 0x380 | v3 & 0x1C00, 0);
            w w3 = PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 18.0f, 24.0f, 18.0f, 16.0f);
            n0 n01 = F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(12.0f), d0.getStart(), s0, 6);
            int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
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
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p1);
            }
            e.B(f1, s0, w4, s0, -63601211);
            for(Object object0: snapshotStateList0) {
                l0.b(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), ((HomeRecommendTablePost)homeRecommendTable0.getPosts().get(((Number)object0).intValue())), l1, s0, v3 >> 6 & 0x380 | 6);
            }
            s0.endReplaceGroup();
            s0.endNode();
            K.CafeSimpleLineDivider-aM-cp0Q(PaddingKt.padding-VpY3zN4$default(w.Companion, 18.0f, 0.0f, 2, null), c.INSTANCE.getColors(s0, 6).getLineThum(s0, 0), 0.0f, s0, 6, 4);
            boolean z = s0.changed(snapshotStateList0);
            boolean z1 = s0.changedInstance(homeRecommendTable0);
            if((v3 & 0x70000) != 0x20000) {
                v5 = 0;
            }
            Object object1 = s0.rememberedValue();
            if((z | z1 | v5) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new h0(snapshotStateList0, homeRecommendTable0, a0);
                s0.updateRememberedValue(object1);
            }
            Wc.g.HomeRefreshButton(((a)object1), s0, 0);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new i0(v, v1, homeRecommendTable0, l0, l1, a0, v2));
        }
    }

    public static final void HomeRecommendTablePageTitle-sW7UJKQ(w w0, long v, HomeRecommendTable homeRecommendTable0, l l0, o o0, int v1, int v2) {
        w w1;
        int v3;
        A.checkNotNullParameter(homeRecommendTable0, "table");
        A.checkNotNullParameter(l0, "onClickTable");
        o o1 = ((s)o0).startRestartGroup(0x6EF9B9DC);
        if((v2 & 1) != 0) {
            v3 = v1 | 6;
            w1 = w0;
        }
        else if((v1 & 6) == 0) {
            w1 = w0;
            v3 = (((s)o1).changed(w1) ? 4 : 2) | v1;
        }
        else {
            w1 = w0;
            v3 = v1;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(homeRecommendTable0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v2 & 1) != 0) {
                w1 = w.Companion;
            }
            w w2 = BackgroundKt.background-bw27NRU$default(w1, v, null, 2, null);
            s s0 = (s)o1;
            boolean z = s0.changedInstance(homeRecommendTable0);
            Object object0 = s0.rememberedValue();
            if(((v3 & 0x1C00) == 0x800 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(17, l0, homeRecommendTable0);
                s0.updateRememberedValue(object0);
            }
            w w3 = PaddingKt.padding-qDBjuR0(I.buttonClickable-Vn3bF5k$default(w2, null, null, ((a)object0), 3, null), 24.0f, 24.0f, 18.0f, 22.0f);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.foundation.layout.t t0 = arrangement0.spacedBy-0680j_4(12.0f);
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(t0, d0.getTop(), s0, 6);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            t t1 = w.Companion;
            w w5 = X0.weight$default(y00, t1, 1.0f, false, 2, null);
            n0 n01 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p1);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            c c0 = c.INSTANCE;
            k0 k00 = ud.k.bold$default(c0.getTypography(s0, 6).getBody1(), false, 1, null);
            long v6 = c0.getColors(s0, 6).getType1(s0, 0);
            P p2 = Q.Companion;
            TextKt.Text--4IGK_g(homeRecommendTable0.getIntroduction(), null, v6, 0L, null, null, null, 0L, null, null, 0L, p2.getEllipsis-gIe3tQ8(), false, 1, 0, null, k00, s0, 0, 0xC30, 0xD7FA);
            n0 n02 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getTop(), s0, 6);
            int v7 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s0, t1);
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
            p p3 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p3);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            w w8 = y00.weight(t1, 1.0f, false);
            k0 k01 = c0.getTypography(s0, 6).getBody2();
            TextKt.Text--4IGK_g(homeRecommendTable0.getName(), w8, c0.getColors(s0, 6).getTypeViolet(s0, 0), 0L, null, null, null, 0L, null, null, 0L, p2.getEllipsis-gIe3tQ8(), false, 1, 0, null, k01, s0, 0, 0xC30, 0xD7F8);
            String s1 = Z.k.stringResource(Z0.table, s0, 0);
            k0 k02 = c0.getTypography(s0, 6).getBody2();
            TextKt.Text--4IGK_g(s1, null, c0.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k02, s0, 0, 0, 0xFFFA);
            s0.endNode();
            u.OcafeProfileInfoItem-sW7UJKQ(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t1, 0.0f, 2.5f, 0.0f, 0.0f, 13, null), 0.0f, 1, null), 0L, null, kotlin.collections.h0.listOf(new String[]{Z.k.stringResource(Z0.table_guest_count, new Object[]{homeRecommendTable0.getGuestCount()}, s0, 0), Z.k.stringResource(Z0.table_favorite_user_count, new Object[]{homeRecommendTable0.getFavoriteCount()}, s0, 0), Z.k.stringResource(Z0.table_post_count, new Object[]{homeRecommendTable0.getPostCount()}, s0, 0)}), s0, 6, 6);
            s0.endNode();
            net.daum.android.cafe.v5.presentation.screen.composable.common.e.CafeCircleAsyncImage(SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(t1, 0.0f, 3.0f, 0.0f, 0.0f, 13, null), 64.0f), homeRecommendTable0.getImage(), S0.img_placeholder_table_oval_60_60, false, "", null, net.daum.android.cafe.v5.presentation.screen.composable.common.e.getDefaultImageBorder(s0, 0), s0, 0x6C06, 0x20);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.p(w1, v, homeRecommendTable0, l0, v1, v2));
        }
    }

    public static final void a(w w0, List list0, l l0, l l1, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(689206756);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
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
            List list1 = kotlin.collections.h0.listOf(new g0[]{new g0(c.INSTANCE.getColors(o1, 6).getBgViolet2(o1, 0), c.INSTANCE.getColors(o1, 6).getBgViolet1(o1, 0), null), new g0(c.INSTANCE.getColors(o1, 6).getBgYellow2(o1, 0), c.INSTANCE.getColors(o1, 6).getBgYellow1(o1, 0), null), new g0(c.INSTANCE.getColors(o1, 6).getBgBlue2(o1, 0), c.INSTANCE.getColors(o1, 6).getBgBlue1(o1, 0), null), new g0(c.INSTANCE.getColors(o1, 6).getBgGreen2(o1, 0), c.INSTANCE.getColors(o1, 6).getBgGreen1(o1, 0), null), new g0(c.INSTANCE.getColors(o1, 6).getBgPink2(o1, 0), c.INSTANCE.getColors(o1, 6).getBgPink1(o1, 0), null)});
            boolean z = ((s)o1).changedInstance(list0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.e(list0, 6);
                ((s)o1).updateRememberedValue(object0);
            }
            Wc.i.HomeCafeCenterHorizontalPager-_X57SAw(w0, PagerStateKt.rememberPagerState(0, 0.0f, ((a)object0), ((s)o1), 0, 3), 0.0f, null, 0.0f, 0, b.rememberComposableLambda(0x1EE0BA2F, true, new j0(list1, list0, l0, l1, a0), ((s)o1), 54), ((s)o1), v1 & 14 | 0x180000, 60);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Z(w0, list0, l0, l1, a0, v, 7));
        }
    }

    public static final void b(w w0, HomeRecommendTablePost homeRecommendTablePost0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xADE4F7F9);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(homeRecommendTablePost0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            int v2 = 1;
            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0xEEB92B7D, true, new net.daum.android.cafe.v5.presentation.screen.home.composable.item.k0(homeRecommendTablePost0, 0), o1, 54);
            androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0xF60C88FE, true, new net.daum.android.cafe.v5.presentation.screen.home.composable.item.k0(homeRecommendTablePost0, 1), o1, 54);
            androidx.compose.runtime.internal.a a2 = b.rememberComposableLambda(0xFD5FE67F, true, new net.daum.android.cafe.v5.presentation.screen.home.composable.item.k0(homeRecommendTablePost0, 2), o1, 54);
            if((v1 & 0x70) != 0x20) {
                v2 = 0;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 0x380) == 0x100 ? 1 : 0) | v2) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(18, l0, homeRecommendTablePost0);
                ((s)o1).updateRememberedValue(object0);
            }
            Wc.e.HomeArticleListItem(w0, a0, a1, a2, null, true, ((a)object0), ((s)o1), v1 & 14 | 0x30DB0, 16);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(w0, homeRecommendTablePost0, l0, v, 18));
        }
    }

    public static final void c(a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x4053EA27);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            Wc.t.HomeTitle(null, net.daum.android.cafe.v5.presentation.screen.home.composable.item.l.INSTANCE.getLambda$477897748$app_prodRelease(), b.rememberComposableLambda(0xBCE3CFCB, true, new i(a0, 4), o1, 54), net.daum.android.cafe.v5.presentation.screen.home.composable.item.l.INSTANCE.getLambda$-1988224982$app_prodRelease(), o1, 0xDB0, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new G(a0, v, 4));
        }
    }
}

