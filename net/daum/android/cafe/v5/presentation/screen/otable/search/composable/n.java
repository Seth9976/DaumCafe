package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import U7.a;
import U7.l;
import U7.p;
import Vc.W;
import Vc.r0;
import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.input.nestedscroll.b;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.presentation.screen.composable.common.H;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.e;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.composable.util.q;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.y;
import net.daum.android.cafe.v5.presentation.screen.otable.search.j;
import u0.h;

public abstract class n {
    public static final void OtableSearchCommentResultScreen(w w0, j j0, CafeScrollableState cafeScrollableState0, a a0, l l0, o o0, int v, int v1) {
        s s1;
        CafeScrollableState cafeScrollableState2;
        w w2;
        int v3;
        CafeScrollableState cafeScrollableState1;
        w w1;
        int v2;
        A.checkNotNullParameter(j0, "uiState");
        A.checkNotNullParameter(a0, "onLoadMore");
        A.checkNotNullParameter(l0, "onAction");
        o o1 = ((s)o0).startRestartGroup(1428745101);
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
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(j0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                cafeScrollableState1 = cafeScrollableState0;
                v3 = ((s)o1).changedInstance(cafeScrollableState1) ? 0x100 : 0x80;
            }
            else {
                cafeScrollableState1 = cafeScrollableState0;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            cafeScrollableState1 = cafeScrollableState0;
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w1 : w.Companion;
                if((v1 & 4) == 0) {
                    w2 = w3;
                    cafeScrollableState2 = cafeScrollableState1;
                }
                else {
                    v2 &= -897;
                    w2 = w3;
                    cafeScrollableState2 = q.rememberCafeScrollableState(null, null, null, s0, 0, 7);
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                w2 = w1;
                cafeScrollableState2 = cafeScrollableState1;
            }
            s0.endDefaults();
            Object object0 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = N1.derivedStateOf(new i(cafeScrollableState2, 0));
                s0.updateRememberedValue(object0);
            }
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, w.Companion);
            f f1 = androidx.compose.ui.node.g.Companion;
            t t0 = w.Companion;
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d0.getStart(), s0, 0);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s0, w2);
            a a2 = f1.getConstructor();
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
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p1);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            n.b(j0.getTotalCount(), j0.getFilter(), l0, s0, v2 >> 6 & 0x380);
            n.a(null, j0.getKeyword(), j0.getComments(), j0.getErrorType(), cafeScrollableState2, a0, l0, s0, v2 << 6 & 0x3FE000);
            s0.endNode();
            if(((Boolean)((a2)object0).getValue()).booleanValue()) {
                s1 = s0;
                s1.startReplaceGroup(-1155702246);
                w w6 = SizeKt.size-3ABfNKs(t0, 48.0f);
                cafeScrollableState1 = cafeScrollableState2;
                boolean z = s1.changedInstance(cafeScrollableState1);
                Object object1 = s1.rememberedValue();
                if(z || object1 == n0.getEmpty()) {
                    object1 = new i(cafeScrollableState1, 1);
                    s1.updateRememberedValue(object1);
                }
                w1 = w2;
                H.CafeScrollTopButton-942rkJo(boxScopeInstance0, w6, 0.0f, ((a)object1), s1, 54, 2);
            }
            else {
                s1 = s0;
                w1 = w2;
                cafeScrollableState1 = cafeScrollableState2;
                s1.startReplaceGroup(0xBAEF00FB);
            }
            s1.endReplaceGroup();
            s1.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(w1, j0, cafeScrollableState1, a0, l0, v, v1, 9));
        }
    }

    public static final void a(w w0, String s, Tc.n n0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0, CafeScrollableState cafeScrollableState0, a a0, l l0, o o0, int v) {
        w w1;
        o o1 = ((s)o0).startRestartGroup(0x5CA3B896);
        int v1 = (v & 0x30) == 0 ? v | 6 | (((s)o1).changed(s) ? 0x20 : 16) : v | 6;
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(n0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed((searchResultErrorAcceptor$ErrorType0 == null ? -1 : searchResultErrorAcceptor$ErrorType0.ordinal())) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(cafeScrollableState0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v1) != 0x92492 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            boolean z = true;
            w w2 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
            boolean z1 = ((s)o1).changedInstance(cafeScrollableState0);
            Object object0 = ((s)o1).rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = new i(cafeScrollableState0, 2);
                ((s)o1).updateRememberedValue(object0);
            }
            w w3 = b.nestedScroll$default(w2, net.daum.android.cafe.v5.presentation.screen.composable.util.o.rememberCafeNestedScrollInteropConnection(null, ((a)object0), ((s)o1), 0, 1), null, 2, null);
            LazyListState lazyListState0 = cafeScrollableState0.getLazyListState();
            androidx.compose.runtime.internal.a a1 = androidx.compose.runtime.internal.b.rememberComposableLambda(-824796029, true, new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.k(s, searchResultErrorAcceptor$ErrorType0, l0, 0), ((s)o1), 54);
            if((0x380000 & v1) != 0x100000) {
                z = false;
            }
            Object object1 = ((s)o1).rememberedValue();
            if(z || object1 == o.Companion.getEmpty()) {
                object1 = new y(l0, 6);
                ((s)o1).updateRememberedValue(object1);
            }
            e.CafePagingLazyColumn(w3, null, lazyListState0, n0, null, false, a0, null, null, null, a1, ((p)object1), ((s)o1), v1 << 3 & 0x381C00, 6, 946);
            w1 = t0;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.l(w1, s, n0, searchResultErrorAcceptor$ErrorType0, cafeScrollableState0, a0, l0, v, 0));
        }
    }

    public static final void b(int v, net.daum.android.cafe.v5.presentation.screen.otable.search.f f0, l l0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x39D084BC);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(f0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            String s = x.getFormattedCount(v);
            net.daum.android.cafe.v5.presentation.screen.composable.ocafe.w.OcafeResultFilterItem(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), null, U.toAnnotatedString(U.fromHtml$default(U.setFontColor(Z.k.stringResource(Z0.Search_result_cnt, new Object[]{s}, ((s)o1), 0), s, h.getColor(context0, Q0.type_red)), null, 1, null)), androidx.compose.runtime.internal.b.rememberComposableLambda(1688108378, true, new W(9, f0, l0), ((s)o1), 54), ((s)o1), 0xC06, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.k(v, f0, l0, v1, 19));
        }
    }
}

