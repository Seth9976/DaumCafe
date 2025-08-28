package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import Fa.U;
import Fa.f;
import U7.a;
import U7.l;
import U7.p;
import Vc.W;
import Wc.t;
import Z.h;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.j;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyListStateKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.q;

public abstract class n0 {
    public static final float a;
    public static final float b;

    static {
        n0.a = 48.0f;
        n0.b = 160.0f;
    }

    public static final void HomeTrendKeywordListItem(HomeTrendKeywordItem homeTrendKeywordItem0, a a0, l l0, o o0, int v) {
        A.checkNotNullParameter(homeTrendKeywordItem0, "item");
        A.checkNotNullParameter(a0, "onClickMore");
        A.checkNotNullParameter(l0, "onClickKeyword");
        o o1 = ((s)o0).startRestartGroup(0xF52E0939);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(homeTrendKeywordItem0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Object[] arr_object = {homeTrendKeywordItem0.getTime()};
            boolean z = ((s)o1).changedInstance(homeTrendKeywordItem0);
            boolean z1 = ((s)o1).changedInstance(context0);
            Object object0 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(19, homeTrendKeywordItem0, context0);
                ((s)o1).updateRememberedValue(object0);
            }
            D0 d00 = (D0)RememberSaveableKt.rememberSaveable(arr_object, null, null, ((a)object0), ((s)o1), 0, 6);
            Wc.o.HomeLayout-X-z6DiA(null, Wc.l.INSTANCE.contentPadding-ixp7dh8(0.0f, 0.0f, ((s)o1), 390, 2), null, 0L, 0L, b.rememberComposableLambda(-709692540, true, new H(a0, d00), ((s)o1), 54), null, b.rememberComposableLambda(0x4DBBCB06, true, new W(6, homeTrendKeywordItem0, l0), ((s)o1), 54), ((s)o1), 0xC30000, 93);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(homeTrendKeywordItem0, a0, l0, v, 19));
        }
    }

    public static final void HomeTrendKeywordPlaceholderListItem(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xB78E5121);
        if(v != 0 || !((s)o1).getSkipping()) {
            Wc.o.HomeLayout-X-z6DiA(null, null, null, 0L, 0L, m.INSTANCE.getLambda$483382006$app_prodRelease(), null, m.INSTANCE.getLambda$992160820$app_prodRelease(), o1, 0xC30000, 0x5F);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new f(v, 15));
        }
    }

    public static final void a(List list0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x731CD5B5);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(list0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            n0.c(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 8.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null), list0, b.rememberComposableLambda(0x93DC628A, true, new androidx.sqlite.db.framework.a(l0, 2), o1, 54), o1, v1 << 3 & 0x70 | 390);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(list0, l0, v, 14));
        }
    }

    public static final void b(a a0, String s, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x4DA02C6A);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            t.HomeTitle(a0, m.INSTANCE.getLambda$986517341$app_prodRelease(), b.rememberComposableLambda(-1156271034, true, new q(s, 2), o1, 54), m.INSTANCE.getLambda$-1860134009$app_prodRelease(), o1, v1 >> 3 & 14 | 0xDB0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(v, s, a0, 2));
        }
    }

    public static final void c(w w0, List list0, androidx.compose.runtime.internal.a a0, o o0, int v) {
        int v3;
        o o1 = ((s)o0).startRestartGroup(152640420);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
            float f = n0.a;
            float f1 = e0.toPx-0680j_4(f);
            float f2 = e0.toPx-0680j_4(n0.b);
            s0.startReplaceGroup(0x2740FCBE);
            float f3 = e0.toPx-0680j_4(Qc.a.INSTANCE.getStatusBarHeight-DwT6o7Y(false, s0, 0x30, 1));
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x2741076D);
            float f4 = e0.toPx-0680j_4(h.dimensionResource(R0.navigation_bar_height, s0, 0));
            s0.endReplaceGroup();
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object0);
            }
            LazyListState lazyListState0 = CafeLazyListStateKt.rememberCafeAutoScrollLazyListState(list0.size(), 3, ((Boolean)((D0)object0).getValue()).booleanValue(), 0L, f1, 0, s0, 0x30, 40);
            androidx.compose.ui.t t0 = w.Companion;
            Configuration configuration0 = (Configuration)s0.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            d d0 = g.Companion;
            androidx.compose.ui.layout.n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            F f5 = s0.getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(s0, t0);
            androidx.compose.ui.node.f f6 = androidx.compose.ui.node.g.Companion;
            a a1 = f6.getConstructor();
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
            p p0 = z.e(f6, s0, n00, s0, f5);
            if(s0.getInserting()) {
                v3 = v1;
                z.w(v2, s0, v2, p0);
            }
            else {
                v3 = v1;
                if(!A.areEqual(s0.rememberedValue(), v2)) {
                    z.w(v2, s0, v2, p0);
                }
            }
            Updater.set-impl(s0, w1, f6.getSetModifier());
            long v4 = g0.k.DpSize-YgX7TsA(configuration0.screenWidthDp, configuration0.screenHeightDp);
            Wc.l.INSTANCE.isLargeScreen-0680j_4(((float)configuration0.screenWidthDp));
            float f7 = f3 + f4;
            float f8 = e0.toPx-0680j_4(g0.q.getHeight-D9Ej5fM(v4));
            boolean z = s0.changed(lazyListState0);
            boolean z1 = s0.changed(f8);
            boolean z2 = s0.changed(f2);
            boolean z3 = s0.changed(f7);
            Object object1 = s0.rememberedValue();
            if((z | z1 | z2 | z3) != 0 || object1 == n0.getEmpty()) {
                object1 = new m0(lazyListState0, f8, f2, f7, ((D0)object0));
                s0.updateRememberedValue(object1);
            }
            w w2 = B0.onGloballyPositioned(w0, ((l)object1));
            androidx.compose.ui.layout.n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            F f9 = s0.getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(s0, w2);
            a a2 = f6.getConstructor();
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
            p p1 = z.e(f6, s0, n01, s0, f9);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p1);
            }
            Updater.set-impl(s0, w3, f6.getSetModifier());
            w w4 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), f * 3.0f);
            boolean z4 = s0.changedInstance(list0);
            Object object2 = s0.rememberedValue();
            if((z4 | (v3 & 0x380) == 0x100) != 0 || object2 == n0.getEmpty()) {
                object2 = new net.daum.android.cafe.activity.setting.keyword.j(8, list0, a0);
                s0.updateRememberedValue(object2);
            }
            LazyDslKt.LazyColumn(w4, lazyListState0, null, false, null, null, null, false, ((l)object2), s0, 0xC00006, 0x7C);
            boolean z5 = !j0.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(w0, list0, a0, v, 20));
        }
    }
}

