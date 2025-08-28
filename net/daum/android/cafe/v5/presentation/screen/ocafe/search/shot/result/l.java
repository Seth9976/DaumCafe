package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import Fa.Y;
import U7.a;
import U7.p;
import android.content.Context;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.e;
import net.daum.android.cafe.v5.presentation.screen.composable.util.m;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.I;
import ud.c;
import xd.q;

public abstract class l {
    public static final void OcafeSearchShotResultScreen(v v0, a a0, a a1, a a2, U7.l l0, U7.l l1, U7.l l2, a a3, a a4, o o0, int v1) {
        s s1;
        A.checkNotNullParameter(v0, "uiState");
        A.checkNotNullParameter(a0, "onLoadMore");
        A.checkNotNullParameter(a1, "onRetry");
        A.checkNotNullParameter(a2, "onRefresh");
        A.checkNotNullParameter(l0, "onPostRecommendClick");
        A.checkNotNullParameter(l1, "onShotClick");
        A.checkNotNullParameter(l2, "onSortOrderChanged");
        A.checkNotNullParameter(a3, "onRequestLogin");
        A.checkNotNullParameter(a4, "onRequestVerification");
        o o1 = ((s)o0).startRestartGroup(0xFD8E0CDD);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changedInstance(v0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a2) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(a3) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(a4) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Object object0 = s0.consume(m.getLocalNavigator());
            n n0 = (n)s0.consume(TiaraSectionKt.getLocalTiaraSection());
            t t0 = w.Companion;
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), s0, 0);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w0 = androidx.compose.ui.n.materializeModifier(s0, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a5 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a5);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w0, f1.getSetModifier());
            int v4 = 1;
            if(v0.getSearchedRelateShots().isEmpty()) {
                s0.startReplaceGroup(0xD4F4A0BB);
            }
            else {
                s0.startReplaceGroup(0xD527122B);
                w w1 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
                List list0 = v0.getSearchedRelateShots();
                boolean z = s0.changed(n0);
                Object object1 = s0.rememberedValue();
                if((z | (v2 & 0x70000) == 0x20000) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new i(n0, l1);
                    s0.updateRememberedValue(object1);
                }
                l.a(w1, list0, ((U7.l)object1), s0, 6);
            }
            s0.endReplaceGroup();
            l.b(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), v0.getSearchedCount(), v0.getSearchSortOrder(), l2, s0, v2 >> 9 & 0x1C00 | 6);
            w w2 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
            Tc.n n1 = v0.getSearchedItems();
            androidx.compose.runtime.internal.a a6 = b.rememberComposableLambda(0x2308BC9A, true, new I(v0, ((net.daum.android.cafe.v5.presentation.screen.composable.util.l)object0), a1, a4, a3, 2), s0, 54);
            boolean z1 = s0.changedInstance(v0);
            boolean z2 = s0.changedInstance(((net.daum.android.cafe.v5.presentation.screen.composable.util.l)object0));
            if((0x70000 & v2) != 0x20000) {
                v4 = 0;
            }
            Object object2 = s0.rememberedValue();
            if((z1 | z2 | ((0xE000 & v2) == 0x4000 ? 1 : 0) | ((v2 & 0x1C00) == 0x800 ? 1 : 0) | v4) != 0 || object2 == o.Companion.getEmpty()) {
                s1 = s0;
                Y y0 = new Y(v0, ((net.daum.android.cafe.v5.presentation.screen.composable.util.l)object0), l0, a2, l1, 5);
                s1.updateRememberedValue(y0);
                object2 = y0;
            }
            else {
                s1 = s0;
            }
            e.CafePagingLazyColumn(w2, null, null, n1, null, false, a0, null, null, null, a6, ((p)object2), s1, v2 << 15 & 0x380000 | 6, 6, 950);
            s1.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new cd.o(v0, a0, a1, a2, l0, l1, l2, a3, a4, v1));
        }
    }

    public static final void a(w w0, List list0, U7.l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1789080098);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(0, 0, o1, 0, 3);
            boolean z = ((s)o1).changed(lazyListState0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new OcafeSearchShotResultScreenKt.RelateShotsItem.1.1(lazyListState0, null);
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(list0, ((p)object0), ((s)o1), v1 >> 3 & 14);
            CafeLazyRowKt.CafeLazyRow(BackgroundKt.background-bw27NRU$default(w0, c.INSTANCE.getColors(((s)o1), 6).getBtnGrey(((s)o1), 0), null, 2, null), lazyListState0, PaddingKt.PaddingValues-YgX7TsA(18.0f, 12.0f), Arrangement.INSTANCE.spacedBy-0680j_4(6.0f), null, null, null, list0, net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.b.INSTANCE.getLambda$-357608565$app_prodRelease(), b.rememberComposableLambda(143023205, true, new d(l0), ((s)o1), 54), ((s)o1), v1 << 18 & 0x1C00000 | 0x36000D80, 0x70);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.home.composable.item.w(w0, list0, l0, v, 3));
        }
    }

    public static final void access$ShotSearchResultItem$lambda$23(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final q access$showChangeSortOrderDialog(Context context0, int v, U7.l l0, a a0) {
        kotlin.enums.a a1 = OcafeSearchShotResultOrder.getEntries();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(a1, 10));
        for(Object object0: a1) {
            arrayList0.add(context0.getString(l.c(((OcafeSearchShotResultOrder)object0))));
        }
        String[] arr_s = (String[])arrayList0.toArray(new String[0]);
        return new xd.m(context0, 0, 2, null).setTitle(Z0.Search_option).setAdapter(db.m.Companion.create(context0, arr_s, v), new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.g(l0)).setOnCancelListener(new h(a0)).show();
    }

    public static final void b(w w0, int v, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0, U7.l l0, o o0, int v1) {
        String s2;
        L l2;
        o o1 = ((s)o0).startRestartGroup(-1926334011);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(ocafeSearchShotResultOrder0.ordinal()) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Context context0 = (Context)s0.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Object object0 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object0);
            }
            String s1 = net.daum.android.cafe.util.z.getDecimalFormatString(v);
            if(((Boolean)((D0)object0).getValue()).booleanValue()) {
                s0.startReplaceGroup(1936945509);
                L l1 = L.INSTANCE;
                boolean z = s0.changedInstance(context0);
                Object object1 = s0.rememberedValue();
                if((((v2 & 0x1C00) == 0x800 ? 1 : 0) | (z | (v2 & 0x380) == 0x100)) != 0 || object1 == n0.getEmpty()) {
                    l2 = l1;
                    s2 = s1;
                    object1 = new OcafeSearchShotResultScreenKt.ShotSearchResultItem.1.1(context0, ocafeSearchShotResultOrder0, l0, ((D0)object0), null);
                    s0.updateRememberedValue(object1);
                }
                else {
                    l2 = l1;
                    s2 = s1;
                }
                EffectsKt.LaunchedEffect(l2, ((p)object1), s0, 6);
            }
            else {
                s2 = s1;
                s0.startReplaceGroup(0x72FC2B5D);
            }
            s0.endReplaceGroup();
            w w1 = PaddingKt.padding-qDBjuR0(w0, 18.0f, 14.0f, 18.0f, 13.0f);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(arrangement0.getSpaceBetween(), d0.getCenterVertically(), s0, 54);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(s0, w1);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            t t0 = w.Companion;
            w w3 = SizeKt.wrapContentSize$default(t0, null, false, 3, null);
            long v4 = c.INSTANCE.getColors(s0, 6).getType1(s0, 0);
            int v5 = Z0.SearchContent_text_result_count;
            A.checkNotNull(s2);
            androidx.compose.ui.text.i i0 = U.toAnnotatedString(U.fromHtml$default(U.setFontColor(Z.k.stringResource(v5, new Object[]{s2}, s0, 0), s2, u0.h.getColor(context0, Q0.type_red)), null, 1, null));
            c c0 = c.INSTANCE;
            TextKt.Text-IbK3jfQ(i0, w3, v4, g0.F.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, s0, 0xC30, 0, 0x3FFF0);
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new j(((D0)object0), 1);
                s0.updateRememberedValue(object2);
            }
            w w4 = ClickableKt.clickable-XHw0xAI$default(t0, false, null, null, ((a)object2), 7, null);
            n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(1.0f), d0.getCenterVertically(), s0, 54);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s0, w4);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p1);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            w w6 = SizeKt.wrapContentSize$default(t0, null, false, 3, null);
            long v7 = c0.getColors(s0, 6).getType1(s0, 0);
            TextKt.Text--4IGK_g(Z.k.stringResource(l.c(ocafeSearchShotResultOrder0), s0, 0), w6, v7, g0.F.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0xC30, 0, 0x1FFF0);
            ImageKt.Image(Z.g.painterResource(S0.ico_36_allow_b, s0, 0), null, null, null, null, 0.0f, null, s0, 0x30, 0x7C);
            boolean z1 = !j0.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(w0, v, ocafeSearchShotResultOrder0, l0, v1));
        }
    }

    public static final int c(OcafeSearchShotResultOrder ocafeSearchShotResultOrder0) {
        switch(net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.k.$EnumSwitchMapping$0[ocafeSearchShotResultOrder0.ordinal()]) {
            case 1: {
                return Z0.OcafeSearchShotFragment_order_recency;
            }
            case 2: {
                return Z0.OcafeSearchShotFragment_order_comment;
            }
            case 3: {
                return Z0.OcafeSearchShotFragment_order_recommend;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

